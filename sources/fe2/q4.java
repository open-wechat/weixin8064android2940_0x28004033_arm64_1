package fe2;

import qb2.dd;

/* loaded from: classes3.dex */
public final class q4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228292d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.live.plugin.i f228293e;

    public q4(l5 l5Var, com.tencent.mm.plugin.finder.live.plugin.i iVar) {
        this.f228292d = l5Var;
        this.f228293e = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        dd ddVarH = this.f228292d.h();
        if (ddVarH != null) {
            ((qb2.e4) ddVarH).A(2, new p4(this.f228293e));
        }
    }
}
