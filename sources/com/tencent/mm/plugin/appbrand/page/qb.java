package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public class qb implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nb1.l f81940d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ wb f81941e;

    public qb(wb wbVar, nb1.l lVar) {
        this.f81941e = wbVar;
        this.f81940d = lVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f81941e.e(this.f81940d);
    }
}
