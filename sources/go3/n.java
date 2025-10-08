package go3;

/* loaded from: classes7.dex */
public final class n implements Runnable {

    /* renamed from: d */
    public static final n f254951d = new n();

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineScanManager", "OfflineScan onNetworkChange netWorkStatus: %d, current: %d", Integer.valueOf(rg0.j1.d().o()), Integer.valueOf(o.f254969b));
        if (rg0.j1.d().o() != 6 && rg0.j1.d().o() != 4) {
            o.f254969b = rg0.j1.d().o();
            return;
        }
        if (o.f254969b == rg0.j1.d().o()) {
            return;
        }
        o.f254969b = rg0.j1.d().o();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineScanManager", "notifyMessage", null);
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineScanManager", "notifyMessage account not ready and ignore", null);
            return;
        }
        Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_OFFLINE_SCAN_LOCAL_STORAGE_STRING_SYNC, null);
        if (objM == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineScanManager", "notifyOfflineScanMessage no message, ignore", null);
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).g(new m(objM));
    }
}
