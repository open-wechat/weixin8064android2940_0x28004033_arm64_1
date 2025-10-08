package com.tencent.mm.plugin.performance.watchdogs;

/* loaded from: classes10.dex */
public final class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i f144246d;

    public h(i iVar) {
        this.f144246d = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i iVar = this.f144246d;
        b bVar = iVar.f144255h;
        if (bVar != null) {
            bVar.a(new g(iVar));
        }
    }
}
