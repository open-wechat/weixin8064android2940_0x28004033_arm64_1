package com.tencent.mm.plugin.textstatus.ui;

/* loaded from: classes10.dex */
public final class h1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t1 f164014d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f164015e;

    public h1(t1 t1Var, di5.a aVar) {
        this.f164014d = t1Var;
        this.f164015e = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x54.i iVar = this.f164014d.f164336p;
        if (iVar != null) {
            iVar.n();
        }
        di5.a aVar = this.f164015e;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
