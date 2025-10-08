package od2;

import android.view.ViewTreeObserver;

/* loaded from: classes3.dex */
public final class p4 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g4 f318460d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s4 f318461e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z52.h f318462f;

    public p4(g4 g4Var, s4 s4Var, z52.h hVar) {
        this.f318460d = g4Var;
        this.f318461e = s4Var;
        this.f318462f = hVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        g4 g4Var = this.f318460d;
        g4Var.f318265d.getViewTreeObserver().removeOnPreDrawListener(this);
        ah0.v.T(300L, new o4(this.f318461e, g4Var, this.f318462f));
        return true;
    }
}
