package tb4;

import android.view.animation.Animation;

/* loaded from: classes10.dex */
public final class s implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ androidx.recyclerview.widget.h3 f363304a;

    /* renamed from: b */
    public final /* synthetic */ int f363305b;

    /* renamed from: c */
    public final /* synthetic */ t f363306c;

    public s(androidx.recyclerview.widget.h3 h3Var, int i16, t tVar) {
        this.f363304a = h3Var;
        this.f363305b = i16;
        this.f363306c = tVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f363304a.itemView.setTag(null);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        androidx.recyclerview.widget.h3 h3Var = this.f363304a;
        h3Var.itemView.setTag(new Object());
        if (this.f363305b == 2) {
            int adapterPosition = h3Var.getAdapterPosition();
            t tVar = this.f363306c;
            tVar.f363317e = adapterPosition;
            tVar.f363316d = tVar.f363317e;
            tVar.getClass();
            tVar.getClass();
        }
    }
}
