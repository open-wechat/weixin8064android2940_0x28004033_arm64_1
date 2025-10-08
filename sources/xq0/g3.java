package xq0;

import android.os.Looper;
import android.view.View;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.RecordButton;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class g3 implements ki3.r2 {

    /* renamed from: d, reason: collision with root package name */
    public final RelativeLayout f426370d;

    /* renamed from: e, reason: collision with root package name */
    public final z f426371e;

    /* renamed from: f, reason: collision with root package name */
    public final di5.a f426372f;

    /* renamed from: g, reason: collision with root package name */
    public final RecordButton f426373g;

    /* renamed from: h, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f426374h;

    /* renamed from: i, reason: collision with root package name */
    public int f426375i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f426376m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f426377n;

    /* renamed from: o, reason: collision with root package name */
    public final int f426378o;

    /* renamed from: p, reason: collision with root package name */
    public long f426379p;

    /* renamed from: q, reason: collision with root package name */
    public RecordConfigProvider f426380q;

    public g3(RelativeLayout layout, z controller, di5.a aVar) {
        kotlin.jvm.internal.o.g(layout, "layout");
        kotlin.jvm.internal.o.g(controller, "controller");
        this.f426370d = layout;
        this.f426371e = controller;
        this.f426372f = aVar;
        View viewFindViewById = layout.findViewById(R.id.lok);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f426373g = (RecordButton) viewFindViewById;
        this.f426374h = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        this.f426375i = 9999000;
        this.f426377n = true;
        this.f426378o = 1000;
        this.f426379p = -1L;
    }

    public final void a() {
        this.f426370d.setEnabled(false);
        RecordButton recordButton = this.f426373g;
        recordButton.setTouchEnable(false);
        recordButton.setAlpha(0.7f);
    }

    public final void b(boolean z16) {
        this.f426373g.setEnableCallback(z16);
    }

    public final void c(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveRecordButtonPlugin", "updateMaxRecordDuration >> " + i16, null);
        RecordConfigProvider recordConfigProvider = this.f426380q;
        kotlin.jvm.internal.o.d(recordConfigProvider);
        int i17 = recordConfigProvider.f146471w + 500;
        if (i16 <= i17) {
            i17 = i16;
        }
        this.f426375i = i17;
        this.f426373g.setRecordMaxDuration(i16);
    }

    @Override // ki3.r2
    public void onAttach() {
        this.f426370d.setVisibility(0);
    }

    @Override // ki3.r2
    public void onDetach() {
        this.f426370d.setVisibility(4);
    }

    @Override // ki3.r2
    public void reset() {
        RecordButton recordButton = this.f426373g;
        recordButton.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordButton", "hideLoadingProgressBar", null);
        View view = recordButton.f65418f;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/RecordButton", "hideLoadingProgressBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/mj_publisher/finder/shoot_composing/RecordButton", "hideLoadingProgressBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        recordButton.setTouchEnable(true);
        recordButton.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordButton", "reset", null);
        recordButton.c();
        recordButton.b();
        recordButton.e();
        int visibility = recordButton.getVisibility();
        recordButton.f();
        recordButton.setVisibility(visibility);
        this.f426374h.removeCallbacksAndMessages(null);
        if (this.f426376m) {
            ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
            pp4.u.h(recordButton.getContext(), "android.permission.RECORD_AUDIO");
        }
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        this.f426373g.setVisibility(i16);
        if (this.f426377n) {
            this.f426370d.bringToFront();
        }
    }
}
