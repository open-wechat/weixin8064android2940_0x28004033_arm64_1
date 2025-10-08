package dz0;

/* loaded from: classes9.dex */
public final class t7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.y f217397d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.k0 f217398e;

    public t7(androidx.lifecycle.y yVar, androidx.lifecycle.k0 k0Var) {
        this.f217397d = yVar;
        this.f217398e = k0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.plugin.finder.extension.reddot.k9 k9Var = com.tencent.mm.plugin.finder.extension.reddot.k9.f99846a;
        com.tencent.mm.plugin.finder.extension.reddot.j9 j9Var = (com.tencent.mm.plugin.finder.extension.reddot.j9) com.tencent.mm.plugin.finder.extension.reddot.k9.N0.getValue();
        if (j9Var == null || !this.f217397d.getLifecycle().b().a(androidx.lifecycle.n.STARTED)) {
            return;
        }
        this.f217398e.onChanged(j9Var);
    }
}
