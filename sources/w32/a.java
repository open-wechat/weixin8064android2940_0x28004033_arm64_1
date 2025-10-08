package w32;

import android.view.ViewTreeObserver;
import c75.s0;
import di5.l;

/* loaded from: classes2.dex */
public final class a implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f388779d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f388780e;

    public a(s0 s0Var, l lVar) {
        this.f388779d = s0Var;
        this.f388780e = lVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        s0 s0Var = this.f388779d;
        s0Var.itemView.getViewTreeObserver().removeOnPreDrawListener(this);
        this.f388780e.invoke(Integer.valueOf(s0Var.itemView.getWidth()));
        return true;
    }
}
