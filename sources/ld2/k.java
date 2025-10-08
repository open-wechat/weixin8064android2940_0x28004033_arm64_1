package ld2;

import com.tencent.mm.sdk.platformtools.e4;

/* loaded from: classes3.dex */
public final class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f297689d;

    public k(p pVar) {
        this.f297689d = pVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        j jVar = j.f297683g;
        p pVar = this.f297689d;
        pVar.e(jVar);
        if (pVar.f297756r.e()) {
            p.a(pVar);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.ContinuousClickManager", "long click start timer", null);
            e4 e4Var = pVar.f297756r;
            long j16 = pVar.f297740b;
            e4Var.c(j16, j16);
        }
        if (pVar.f297757s.e()) {
            p.a(pVar);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.ContinuousClickManager", "long click start longClickTimer", null);
            e4 e4Var2 = pVar.f297757s;
            long j17 = pVar.f297742d;
            e4Var2.c(j17, j17);
        }
    }
}
