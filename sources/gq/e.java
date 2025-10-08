package gq;

import android.view.View;

/* loaded from: classes10.dex */
public final class e implements View.OnAttachStateChangeListener {

    /* renamed from: d */
    public final /* synthetic */ g f255189d;

    public e(g gVar) {
        this.f255189d = gVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        g gVar = this.f255189d;
        g.i(gVar).f(gVar.f255200f);
        if (g.i(gVar).e()) {
            g.i(gVar).c();
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        g gVar = this.f255189d;
        g.i(gVar).d(gVar.f255200f);
    }
}
