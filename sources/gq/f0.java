package gq;

import android.view.View;

/* loaded from: classes10.dex */
public final class f0 implements View.OnAttachStateChangeListener {

    /* renamed from: d */
    public final /* synthetic */ i0 f255198d;

    public f0(i0 i0Var) {
        this.f255198d = i0Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        uo4.a aVarAa = ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa();
        h0 h0Var = this.f255198d.f255211i;
        ((cu1.h) aVarAa).getClass();
        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).da().a(h0Var);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        uo4.a aVarAa = ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa();
        h0 h0Var = this.f255198d.f255211i;
        ((cu1.h) aVarAa).getClass();
        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).da().c(h0Var);
    }
}
