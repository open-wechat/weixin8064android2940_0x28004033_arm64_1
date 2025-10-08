package wk0;

import android.os.Looper;
import android.view.View;
import android.widget.ImageView;
import bv4.n0;
import com.tencent.mm.magicbrush.plugin.scl.view.MagicSclViewContainer;
import com.tencent.mm.plugin.magicbrush.view.MBSurfaceStub;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import nk0.x;
import pk0.f0;
import tk0.d0;

/* loaded from: classes8.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final String f392740a;

    /* renamed from: b, reason: collision with root package name */
    public final MagicSclViewContainer f392741b;

    /* renamed from: c, reason: collision with root package name */
    public String f392742c;

    /* renamed from: d, reason: collision with root package name */
    public final q3 f392743d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f392744e;

    /* renamed from: f, reason: collision with root package name */
    public final View f392745f;

    /* renamed from: g, reason: collision with root package name */
    public long f392746g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f392747h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f392748i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f392749j;

    /* renamed from: k, reason: collision with root package name */
    public Runnable f392750k;

    /* renamed from: l, reason: collision with root package name */
    public Runnable f392751l;

    /* renamed from: m, reason: collision with root package name */
    public final List f392752m;

    /* renamed from: n, reason: collision with root package name */
    public MBSurfaceStub f392753n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f392754o;

    public u(String bizName, MagicSclViewContainer sclView) {
        kotlin.jvm.internal.o.g(bizName, "bizName");
        kotlin.jvm.internal.o.g(sclView, "sclView");
        this.f392740a = bizName;
        this.f392741b = sclView;
        this.f392742c = "";
        this.f392743d = new q3(Looper.getMainLooper());
        ImageView imageView = new ImageView(sclView.getContext());
        this.f392744e = imageView;
        this.f392752m = new ArrayList();
        this.f392754o = oh5.h.a(o.f392734d);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        View view = new View(sclView.getContext());
        this.f392745f = view;
        sclView.addView(imageView);
        imageView.setVisibility(8);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/magicbrush/plugin/scl/startup/cover/MagicSclViewCoverLogic", "<init>", "(Ljava/lang/String;Lcom/tencent/mm/magicbrush/plugin/scl/view/MagicSclViewContainer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/magicbrush/plugin/scl/startup/cover/MagicSclViewCoverLogic", "<init>", "(Ljava/lang/String;Lcom/tencent/mm/magicbrush/plugin/scl/view/MagicSclViewContainer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public static final void a(u uVar, String str) {
        String str2;
        f0 f0Var;
        if (uVar.f392746g > 0) {
            tk0.s sVar = (tk0.s) n0.c(tk0.s.class);
            MagicSclViewContainer magicSclViewContainer = uVar.f392741b;
            x frameSet = magicSclViewContainer.getFrameSet();
            String strValueOf = String.valueOf(frameSet != null ? frameSet.f312495b : null);
            String str3 = uVar.f392740a;
            x frameSet2 = magicSclViewContainer.getFrameSet();
            if (frameSet2 == null || (f0Var = frameSet2.f312496c) == null || (str2 = f0Var.f327874c) == null) {
                str2 = "";
            }
            ((d0) sVar).aa("tryShowCover", str, strValueOf, str3, str2, uVar.f392742c, String.valueOf(System.currentTimeMillis() - uVar.f392746g));
            uVar.f392746g = 0L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(boolean r26) {
        /*
            Method dump skipped, instructions count: 782
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wk0.u.b(boolean):void");
    }
}
