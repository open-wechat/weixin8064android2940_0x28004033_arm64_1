package ux;

import nt0.g9;

/* loaded from: classes7.dex */
public final class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f376662d;

    public v(String str) {
        this.f376662d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            long jP = g9.p();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "clearEcsGiftRedLabel, currentTime:" + jP, null);
            zy.g gVarAa = ((zy.d) ((ox.p1) bv4.n0.c(ox.p1.class))).aa();
            String str = this.f376662d;
            int i16 = uy.b.f376843a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "clearEcsGiftRedLabel, ret:" + gVarAa.G0(str, 0, 0, jP), null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.EcsGiftMsgService", e16, "clearEcsGiftRedLabel db error", new Object[0]);
        }
    }
}
