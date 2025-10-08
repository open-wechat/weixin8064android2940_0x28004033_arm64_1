package com.tencent.mm.plugin.vlog.model;

/* loaded from: classes13.dex */
public final class s implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ w f165646d;

    /* renamed from: e */
    public final /* synthetic */ um0.h f165647e;

    public s(w wVar, um0.h hVar) {
        this.f165646d = wVar;
        this.f165647e = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w wVar = this.f165646d;
        rm0.g gVar = wVar.f165694o;
        if (gVar != null) {
            gVar.n();
        }
        wVar.f165694o = null;
        um0.i.f374260a.s(this.f165647e);
    }
}
