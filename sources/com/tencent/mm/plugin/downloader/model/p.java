package com.tencent.mm.plugin.downloader.model;

/* loaded from: classes9.dex */
public class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f91741d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f91742e;

    public p(long j16, int i16) {
        this.f91741d = j16;
        this.f91742e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        long j16 = this.f91741d;
        os1.a aVarC = m0.c(j16);
        if (aVarC == null) {
            return;
        }
        if (aVarC.field_status == 4) {
            r0.i().x(aVarC);
        }
        aVarC.field_downloadType = 3;
        m0.k(aVarC);
        ns1.c cVar = new ns1.c();
        cVar.a(aVarC);
        ns1.b.c(24, cVar);
        q.f91753a.put(Long.valueOf(j16), Integer.valueOf(this.f91742e + 1));
    }
}
