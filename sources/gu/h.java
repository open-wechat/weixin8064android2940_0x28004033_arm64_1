package gu;

/* loaded from: classes7.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f255933d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f255934e;

    public h(String str, boolean z16) {
        this.f255933d = str;
        this.f255934e = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.storage.o3 o3VarFa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa();
        String str = this.f255933d;
        com.tencent.mm.storage.d3 d3VarN = o3VarFa.n(str, true);
        if (d3VarN == null || !d3VarN.u2() || !d3VarN.p2()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BrandServiceEntryStrategy", "hy: contact not biz service contact!", null);
            return;
        }
        com.tencent.mm.storage.q3 q3VarGa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga();
        if (this.f255934e) {
            q3VarGa.S((String[]) ph5.b0.c(str).toArray(new String[0]), "service_officialaccounts", true, true);
        }
    }
}
