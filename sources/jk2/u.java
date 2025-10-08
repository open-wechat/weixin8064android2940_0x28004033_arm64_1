package jk2;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import pp2.v5;

/* loaded from: classes2.dex */
public final class u extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v5 f280613d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m0 f280614e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f280615f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f280616g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f280617h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(v5 v5Var, m0 m0Var, di5.l lVar, View view, View view2) {
        super(2);
        this.f280613d = v5Var;
        this.f280614e = m0Var;
        this.f280615f = lVar;
        this.f280616g = view;
        this.f280617h = view2;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        AnimatorSet animatorSetF;
        TextView textView = (TextView) obj;
        WeImageView floatIv = (WeImageView) obj2;
        kotlin.jvm.internal.o.g(floatIv, "floatIv");
        if (textView != null) {
            textView.setAlpha(0.0f);
        }
        v5 v5Var = this.f280613d;
        v5Var.getClass();
        m0 m0Var = this.f280614e;
        m0Var.ga(floatIv, v5Var);
        String str = v5Var.f329610k;
        boolean z16 = str == null || wk5.n0.K(str);
        pn2.f0 f0Var = pn2.f0.f329013a;
        if (z16) {
            animatorSetF = f0Var.f(floatIv, (48 & 2) != 0 ? 1.0f : 1.4f, (48 & 4) != 0 ? null : v5Var.f329608i, (48 & 8) != 0 ? false : true, (48 & 16) != 0 ? 0.0f : 0.0f, (48 & 32) != 0 ? 500L : 0L);
        } else {
            Animator animatorJ = f0Var.j(floatIv, 1.4f, null, 0.0f, 500L);
            Animator animatorK = f0Var.k(floatIv, false);
            AnimatorSet animatorSet = new AnimatorSet();
            t tVar = new t(textView, floatIv);
            animatorSet.addListener(new p(tVar, tVar, textView));
            animatorK.addListener(new q(textView));
            animatorSet.playSequentially(animatorJ, animatorK);
            animatorSetF = animatorSet;
        }
        animatorSetF.addListener(new r(m0Var, this.f280616g, this.f280617h));
        this.f280615f.invoke(animatorSetF);
        return oh5.f0.f319900a;
    }
}
