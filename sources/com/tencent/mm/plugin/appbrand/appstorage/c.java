package com.tencent.mm.plugin.appbrand.appstorage;

/* loaded from: classes7.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f71746a;

    /* renamed from: b, reason: collision with root package name */
    public static volatile boolean f71747b;

    /* renamed from: c, reason: collision with root package name */
    public static volatile int f71748c;

    static {
        c cVar = new c();
        f71746a = cVar;
        cVar.a();
    }

    public final synchronized void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandEncryptKVStorageTransferABTest", "[load]", null);
        f71748c = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_appbrand_storag_mmkv_transfer_to_encrypt_mmkv, 0);
        f71747b = f71748c != 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandEncryptKVStorageTransferABTest", "[load] isNeedTransfer=" + f71747b + "  phases=" + f71748c, null);
    }
}
