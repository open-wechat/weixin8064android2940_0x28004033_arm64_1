package com.tencent.mm.plugin.finder.view;

/* loaded from: classes9.dex */
public final class bk implements d74.v {

    /* renamed from: a */
    public long f123884a;

    /* renamed from: b */
    public final /* synthetic */ dk f123885b;

    public bk(dk dkVar) {
        this.f123885b = dkVar;
    }

    @Override // d74.v
    public void a(r64.a aVar, long j16) {
        p pVar;
        if (this.f123884a > j16 && (pVar = this.f123885b.f124970n) != null) {
            pVar.f124778b++;
        }
        this.f123884a = j16;
    }
}
