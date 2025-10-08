package go3;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public final class v2 {

    /* renamed from: a, reason: collision with root package name */
    public View f255059a;

    /* renamed from: b, reason: collision with root package name */
    public long f255060b;

    /* renamed from: c, reason: collision with root package name */
    public s2 f255061c;

    /* renamed from: d, reason: collision with root package name */
    public de5.c f255062d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f255063e;

    public final void a() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator listener;
        ViewPropertyAnimator updateListener;
        this.f255063e = true;
        de5.c cVar = this.f255062d;
        if (cVar != null) {
            cVar.cancel(false);
        }
        View view = this.f255059a;
        if (view == null || (viewPropertyAnimatorAnimate = view.animate()) == null || (listener = viewPropertyAnimatorAnimate.setListener(null)) == null || (updateListener = listener.setUpdateListener(null)) == null) {
            return;
        }
        updateListener.cancel();
    }

    public final void b(boolean z16) {
        s2 s2Var = this.f255061c;
        if (s2Var != null) {
            s2Var.c(z16);
        }
        if (z16) {
            c(true);
            return;
        }
        View view = this.f255059a;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/scanner/util/ScanViewShowAnimationTask", "startAnimationTask", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/scanner/util/ScanViewShowAnimationTask", "startAnimationTask", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/scanner/util/ScanViewShowAnimationTask", "startAnimationTask", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/scanner/util/ScanViewShowAnimationTask", "startAnimationTask", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        this.f255063e = true;
        de5.c cVar = this.f255062d;
        if (cVar != null) {
            cVar.cancel(false);
        }
        rd5.u0 u0Var = rd5.t0.f344539d;
        u2 u2Var = new u2(this);
        long j16 = this.f255060b;
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        this.f255062d = t0Var.z(u2Var, j16, false);
        this.f255063e = false;
    }

    public final void c(boolean z16) {
        View view = this.f255059a;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/scanner/util/ScanViewShowAnimationTask", "startShowAnimation", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/scanner/util/ScanViewShowAnimationTask", "startShowAnimation", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        s2 s2Var = this.f255061c;
        if (s2Var != null) {
            s2Var.b(z16);
        }
        z2.a(this.f255059a, z16 ? 0.0f : 1.0f, z16 ? 1.0f : 0.0f, 200L, new t2(z16, this));
    }
}
