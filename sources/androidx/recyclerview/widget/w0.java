package androidx.recyclerview.widget;

import android.animation.Animator;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class w0 extends c1 {

    /* renamed from: t */
    public final /* synthetic */ int f7950t;

    /* renamed from: u */
    public final /* synthetic */ h3 f7951u;

    /* renamed from: v */
    public final /* synthetic */ f1 f7952v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(f1 f1Var, h3 h3Var, int i16, int i17, float f16, float f17, float f18, float f19, int i18, h3 h3Var2) {
        super(h3Var, i16, i17, f16, f17, f18, f19);
        this.f7952v = f1Var;
        this.f7950t = i18;
        this.f7951u = h3Var2;
    }

    @Override // androidx.recyclerview.widget.c1, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        if (this.f7678q) {
            return;
        }
        int i16 = this.f7950t;
        h3 h3Var = this.f7951u;
        f1 f1Var = this.f7952v;
        if (i16 <= 0) {
            f1Var.f7729s.a(f1Var.f7734x, h3Var);
        } else {
            ((ArrayList) f1Var.f7717d).add(h3Var.itemView);
            this.f7675n = true;
            if (i16 > 0) {
                f1Var.f7734x.post(new x0(f1Var, this, i16));
            }
        }
        View view = f1Var.C;
        View view2 = h3Var.itemView;
        if (view == view2) {
            f1Var.q(view2);
        }
    }
}
