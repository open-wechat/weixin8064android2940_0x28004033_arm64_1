package ki3;

import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Looper;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.component.api.jumper.UICustomParam;
import com.tencent.mm.plugin.mmsight.ui.MMSightCircularProgressBar;
import com.tencent.mm.plugin.mmsight.ui.MMSightRecordButton;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Future;

/* loaded from: classes13.dex */
public final class r3 extends b {

    /* renamed from: d, reason: collision with root package name */
    public final RelativeLayout f290223d;

    /* renamed from: e, reason: collision with root package name */
    public final ui3.z f290224e;

    /* renamed from: f, reason: collision with root package name */
    public final MMSightRecordButton f290225f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f290226g;

    /* renamed from: h, reason: collision with root package name */
    public final View f290227h;

    /* renamed from: i, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f290228i;

    /* renamed from: m, reason: collision with root package name */
    public int f290229m;

    /* renamed from: n, reason: collision with root package name */
    public int f290230n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f290231o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f290232p;

    /* renamed from: q, reason: collision with root package name */
    public final int f290233q;

    /* renamed from: r, reason: collision with root package name */
    public long f290234r;

    /* renamed from: s, reason: collision with root package name */
    public int f290235s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f290236t;

    /* renamed from: u, reason: collision with root package name */
    public int f290237u;

    /* renamed from: v, reason: collision with root package name */
    public di5.l f290238v;

    /* renamed from: w, reason: collision with root package name */
    public final Runnable f290239w;

    /* renamed from: x, reason: collision with root package name */
    public Future f290240x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f290241y;

    /* renamed from: z, reason: collision with root package name */
    public String f290242z;

    public r3(RelativeLayout layout, ui3.z status) {
        kotlin.jvm.internal.o.g(layout, "layout");
        kotlin.jvm.internal.o.g(status, "status");
        this.f290223d = layout;
        this.f290224e = status;
        View viewFindViewById = layout.findViewById(R.id.lok);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        MMSightRecordButton mMSightRecordButton = (MMSightRecordButton) viewFindViewById;
        this.f290225f = mMSightRecordButton;
        View viewFindViewById2 = layout.findViewById(R.id.b6r);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f290226g = (TextView) viewFindViewById2;
        View viewFindViewById3 = layout.findViewById(R.id.b6t);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f290227h = viewFindViewById3;
        this.f290228i = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        this.f290229m = 10000;
        this.f290230n = 10000;
        this.f290233q = 500;
        this.f290234r = -1L;
        this.f290237u = R.string.f48366gw4;
        this.f290239w = new h3(this);
        this.f290241y = true;
        this.f290242z = is4.a.r(layout.getContext(), R.string.ht6);
        mMSightRecordButton.setSimpleTapCallback(new e3(this));
    }

    @Override // ki3.b
    public void a() {
        Future future = this.f290240x;
        if (future != null) {
            future.cancel(false);
        }
        View view = this.f290227h;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/RecordButtonPlugin", "dismissPermissionHint", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/recordvideo/plugin/RecordButtonPlugin", "dismissPermissionHint", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // ki3.b
    public void b(RecordConfigProvider config) {
        kotlin.jvm.internal.o.g(config, "config");
        int i16 = config.f146471w;
        this.f290230n = i16;
        this.f290229m = i16 + 250;
        UICustomParam uICustomParam = config.f146463o;
        this.f290235s = uICustomParam != null ? uICustomParam.f61700s : 0;
        Boolean enablePicture = config.f146467s;
        kotlin.jvm.internal.o.f(enablePicture, "enablePicture");
        this.f290231o = enablePicture.booleanValue();
        Boolean enableVideo = config.f146468t;
        kotlin.jvm.internal.o.f(enableVideo, "enableVideo");
        this.f290232p = enableVideo.booleanValue();
        Boolean enablePicture2 = config.f146467s;
        kotlin.jvm.internal.o.f(enablePicture2, "enablePicture");
        boolean zBooleanValue = enablePicture2.booleanValue();
        TextView textView = this.f290226g;
        MMSightRecordButton mMSightRecordButton = this.f290225f;
        if (zBooleanValue) {
            textView.setText(R.string.gw5);
            mMSightRecordButton.setSimpleTapCallback(new k3(this));
        }
        Boolean enableVideo2 = config.f146468t;
        kotlin.jvm.internal.o.f(enableVideo2, "enableVideo");
        if (enableVideo2.booleanValue()) {
            textView.setText(R.string.gw6);
            mMSightRecordButton.setLongPressCallback(new m3(this));
            mMSightRecordButton.setLongPressScrollCallback(new n3(this));
        }
        Boolean enablePicture3 = config.f146467s;
        kotlin.jvm.internal.o.f(enablePicture3, "enablePicture");
        if (enablePicture3.booleanValue()) {
            Boolean enableVideo3 = config.f146468t;
            kotlin.jvm.internal.o.f(enableVideo3, "enableVideo");
            if (enableVideo3.booleanValue()) {
                this.f290237u = R.string.f48366gw4;
                textView.setText(R.string.f48366gw4);
            }
        }
    }

    @Override // ki3.b
    public boolean c() {
        return this.f290225f.f140396i;
    }

    @Override // ki3.b
    public void d() {
        if (!this.f290231o) {
            q();
        } else {
            ui3.z.p(this.f290224e, ui3.y.f373241s, null, 2, null);
        }
    }

    @Override // ki3.b
    public void e(int i16) {
    }

    @Override // ki3.b
    public void f(boolean z16) {
    }

    @Override // ki3.b
    public void g(boolean z16) {
        this.f290241y = z16;
    }

    @Override // ki3.b
    public void h(int i16, int i17) {
    }

    @Override // ki3.b
    public void i(View.OnClickListener clickListener) {
        kotlin.jvm.internal.o.g(clickListener, "clickListener");
        if (this.f290226g.getVisibility() == 0) {
            Future future = this.f290240x;
            if (future != null) {
                future.cancel(false);
            }
            rd5.u0 u0Var = rd5.t0.f344539d;
            o3 o3Var = new o3(this);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            this.f290240x = t0Var.z(o3Var, 2000L, false);
        } else {
            View view = this.f290227h;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/RecordButtonPlugin", "showPermissionAfterHint", "(Landroid/view/View$OnClickListener;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/recordvideo/plugin/RecordButtonPlugin", "showPermissionAfterHint", "(Landroid/view/View$OnClickListener;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f290227h.setOnClickListener(clickListener);
    }

    @Override // ki3.b
    public void j() {
        this.f290225f.k();
    }

    public final void k(boolean z16) {
        this.f290231o = z16;
        MMSightRecordButton mMSightRecordButton = this.f290225f;
        TextView textView = this.f290226g;
        if (z16) {
            textView.setText(R.string.gw5);
            mMSightRecordButton.setSimpleTapCallback(new f3(this));
        } else {
            textView.setText(R.string.gw6);
            mMSightRecordButton.setSimpleTapCallback(null);
        }
    }

    public final void l(boolean z16) {
        MMSightRecordButton mMSightRecordButton = this.f290225f;
        mMSightRecordButton.setTouchEnable(false);
        this.f290228i.postDelayed(new i3(this), 1500L);
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_1_BOOLEAN", z16);
        this.f290224e.l(ui3.y.f373225m, bundle);
        mMSightRecordButton.announceForAccessibility(is4.a.r(mMSightRecordButton.getContext(), R.string.f45940h2));
    }

    public final void m(int i16) {
        MMSightRecordButton mMSightRecordButton = this.f290225f;
        int size = mMSightRecordButton.f140395h.getSubProgress().size();
        if (size <= 0 || i16 == size) {
            return;
        }
        MMSightCircularProgressBar mMSightCircularProgressBar = mMSightRecordButton.f140395h;
        ArrayList arrayList = mMSightCircularProgressBar.f140388y;
        if (arrayList.size() > 0) {
            arrayList.remove(arrayList.size() - 1);
            if (arrayList.size() > 0) {
                mMSightCircularProgressBar.f140380q = ((Float) arrayList.get(arrayList.size() - 1)).floatValue();
            } else {
                mMSightCircularProgressBar.f140380q = 0.0f;
            }
            mMSightCircularProgressBar.invalidate();
        }
    }

    public final void n(boolean z16, boolean z17) {
        MMSightRecordButton mMSightRecordButton = this.f290225f;
        mMSightRecordButton.I = z16;
        mMSightRecordButton.f140395h.setEnableSubProgress(z16);
        mMSightRecordButton.f140395h.setCircularColor(Color.parseColor("#00000000"));
        if (z16) {
            mMSightRecordButton.f140395h.setVisibility(4);
        } else {
            mMSightRecordButton.f140395h.a();
            mMSightRecordButton.f140395h.setVisibility(0);
        }
        TextView textView = this.f290226g;
        if (z16) {
            textView.setText(R.string.huh);
        } else {
            textView.setText(this.f290237u);
        }
        if (z16 && z17) {
            mMSightRecordButton.f140395h.setVisibility(0);
        }
    }

    @Override // ki3.r2
    public void onAttach() {
        this.f290223d.setVisibility(0);
    }

    @Override // ki3.r2
    public boolean onBackPress() {
        MMSightRecordButton mMSightRecordButton = this.f290225f;
        if (!mMSightRecordButton.f140396i) {
            return false;
        }
        mMSightRecordButton.k();
        return true;
    }

    @Override // ki3.r2
    public void onDetach() {
        this.f290223d.setVisibility(4);
    }

    @Override // ki3.r2
    public void onPause() {
        this.f290225f.k();
    }

    public final void p(String strWording, boolean z16) {
        kotlin.jvm.internal.o.g(strWording, "strWording");
        if (this.f290227h.getVisibility() == 0) {
            return;
        }
        Runnable runnable = this.f290239w;
        RelativeLayout relativeLayout = this.f290223d;
        relativeLayout.removeCallbacks(runnable);
        TextView textView = this.f290226g;
        textView.setText(strWording);
        textView.setVisibility(0);
        textView.animate().alpha(1.0f).start();
        if (z16) {
            relativeLayout.postDelayed(runnable, 3000L);
        }
    }

    public final void q() {
        String string = this.f290223d.getContext().getString(R.string.ht8);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        p(string, true);
    }

    public final void r(boolean z16) {
        String recordHintContent = this.f290242z;
        kotlin.jvm.internal.o.f(recordHintContent, "recordHintContent");
        p(recordHintContent, z16);
    }

    @Override // ki3.r2
    public void reset() {
        MMSightRecordButton mMSightRecordButton = this.f290225f;
        mMSightRecordButton.d();
        mMSightRecordButton.setTouchEnable(true);
        this.f290228i.removeCallbacksAndMessages(null);
        if (this.f290232p) {
            ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
            if (pp4.u.h(mMSightRecordButton.getContext(), "android.permission.RECORD_AUDIO")) {
                return;
            }
            i(new j3(this));
        }
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        this.f290225f.setVisibility(i16);
        if (this.f290241y) {
            this.f290223d.bringToFront();
        }
    }

    public final void t() throws Resources.NotFoundException {
        if (this.f290236t) {
            this.f290236t = false;
            ui3.z.p(this.f290224e, ui3.y.f373219i, null, 2, null);
            int color = this.f290235s;
            if (color == 0) {
                color = this.f290223d.getContext().getResources().getColor(R.color.aaq);
            }
            this.f290225f.i(0, 100, this.f290229m, color, new q3(this));
        }
    }

    public void v(int i16) {
        this.f290242z = is4.a.r(this.f290223d.getContext(), i16);
    }
}
