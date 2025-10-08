package bd4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewManager;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class g0 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f14561d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z0 f14562e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f14563f;

    public g0(View view, z0 z0Var, boolean z16) {
        this.f14561d = view;
        this.f14562e = z0Var;
        this.f14563f = z16;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        m2.j("VoipBaseFloatCardManager", "dismissAnimationEnd", null);
        super.onAnimationEnd(animation);
        View view = this.f14561d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/voip/floatcard/VoipBaseFloatCardManager$dismissCard$1$1$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/voip/floatcard/VoipBaseFloatCardManager$dismissCard$1$1$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        z0 z0Var = this.f14562e;
        if (z0Var.f14648d == null) {
            m2.j("VoipBaseFloatCardManager", "windowManager is null At Animation: ".concat(g0.class.getName()), null);
        }
        ViewManager viewManager = z0Var.f14648d;
        View view2 = this.f14561d;
        if (viewManager != null) {
            viewManager.removeView(view2);
        }
        jd4.s sVar = jd4.s.f279527a;
        jd4.r rVar = jd4.s.f279529c;
        if (rVar.f279525d == 1) {
            rVar.f279523b = 1;
        }
        if (this.f14563f) {
            z0Var.u(view2);
        }
        z0Var.f14648d = null;
        z0Var.f14654j = null;
        z0Var.f14646b = false;
        z0Var.f14663s = false;
    }
}
