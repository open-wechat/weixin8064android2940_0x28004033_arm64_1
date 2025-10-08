package tb4;

import android.view.animation.Animation;

/* loaded from: classes10.dex */
public final class r implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ androidx.recyclerview.widget.h3 f363296a;

    /* renamed from: b */
    public final /* synthetic */ t f363297b;

    /* renamed from: c */
    public final /* synthetic */ x f363298c;

    public r(androidx.recyclerview.widget.h3 h3Var, t tVar, x xVar) {
        this.f363296a = h3Var;
        this.f363297b = tVar;
        this.f363298c = xVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f363296a.itemView.setTag(null);
        t tVar = this.f363297b;
        int i16 = tVar.f363316d;
        int i17 = tVar.f363317e;
        di5.p pVar = this.f363298c.f363348m;
        if (pVar != null) {
            pVar.invoke(Integer.valueOf(i16), Integer.valueOf(tVar.f363317e));
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f363296a.itemView.setTag(new Object());
    }
}
