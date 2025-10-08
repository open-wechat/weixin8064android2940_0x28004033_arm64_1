package com.tencent.mm.plugin.performance.watchdogs;

/* loaded from: classes10.dex */
public final class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i f144238d;

    public f(i iVar) {
        this.f144238d = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i iVar = this.f144238d;
        b bVar = iVar.f144253f;
        if (bVar != null) {
            bVar.a(new e(iVar));
        }
    }
}
