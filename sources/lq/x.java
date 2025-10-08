package lq;

import android.view.View;

/* loaded from: classes9.dex */
public final class x implements View.OnAttachStateChangeListener {

    /* renamed from: d */
    public final /* synthetic */ z f299231d;

    /* renamed from: e */
    public final /* synthetic */ j60.n f299232e;

    public x(z zVar, j60.n nVar) {
        this.f299231d = zVar;
        this.f299232e = nVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        z zVar = this.f299231d;
        zVar.f299237h.removeOnAttachStateChangeListener(this);
        ((com.tencent.mm.plugin.newtips.model.p) this.f299232e).r(zVar);
    }
}
