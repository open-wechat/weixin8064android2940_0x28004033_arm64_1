package vi3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;

/* loaded from: classes3.dex */
public final class r1 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ z1 f382684d;

    /* renamed from: e */
    public final /* synthetic */ int f382685e;

    public r1(z1 z1Var, int i16) {
        this.f382684d = z1Var;
        this.f382685e = i16;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation, boolean z16) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation, z16);
        StringBuilder sb6 = new StringBuilder("doFrameShaderAni finish >> ");
        z1 z1Var = this.f382684d;
        sb6.append(z1Var.c().getY());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordFrameShaderPlugin", sb6.toString(), null);
        oh5.g gVar = z1Var.f382805h;
        Object value = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ViewGroup.LayoutParams layoutParams = ((View) value).getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.topMargin = this.f382685e;
        Object value2 = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        ((View) value2).setLayoutParams(layoutParams2);
    }
}
