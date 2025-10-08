package com.tencent.mm.plugin.appbrand.v8_snapshot;

import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;

/* loaded from: classes8.dex */
public final class k2 {

    /* renamed from: a */
    public static final k2 f85501a;

    /* renamed from: b */
    public static final /* synthetic */ ki5.v[] f85502b = {kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(k2.class, "APP_DEBUG_ENABLE", "getAPP_DEBUG_ENABLE()Z", 0)), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(k2.class, "GAME_DEBUG_ENABLE", "getGAME_DEBUG_ENABLE()Z", 0)), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(k2.class, "DISABLE_PRE_CONDITIONS_BLOCK", "getDISABLE_PRE_CONDITIONS_BLOCK()Z", 0)), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(k2.class, "ENABLE_NOT_COMPRESS_LIB_SNAPSHOT", "getENABLE_NOT_COMPRESS_LIB_SNAPSHOT()Z", 0)), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(k2.class, "KEEP_COMPILED_DATA_IN_SNAPSHOT", "getKEEP_COMPILED_DATA_IN_SNAPSHOT()Z", 0)), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(k2.class, "NODE_DEBUG_ENABLE", "getNODE_DEBUG_ENABLE()Z", 0)), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(k2.class, "NODE_APP_DEBUG_ENABLE", "getNODE_APP_DEBUG_ENABLE()Z", 0)), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(k2.class, "NODE_GAME_DEBUG_ENABLE", "getNODE_GAME_DEBUG_ENABLE()Z", 0))};

    /* renamed from: c */
    public static final boolean f85503c;

    /* renamed from: d */
    public static final ue.s f85504d;

    /* renamed from: e */
    public static final ue.s f85505e;

    /* renamed from: f */
    public static final ue.s f85506f;

    /* renamed from: g */
    public static final ue.s f85507g;

    /* renamed from: h */
    public static final ue.s f85508h;

    /* renamed from: i */
    public static final ue.s f85509i;

    /* renamed from: j */
    public static final ue.s f85510j;

    /* renamed from: k */
    public static final ue.s f85511k;

    /* renamed from: l */
    public static final boolean f85512l;

    /* renamed from: m */
    public static final boolean f85513m;

    /* renamed from: n */
    public static final int f85514n;

    /* renamed from: o */
    public static final long f85515o;

    /* renamed from: p */
    public static final int f85516p;

    /* renamed from: q */
    public static final int f85517q;

    /* renamed from: r */
    public static final int f85518r;

    static {
        k2 k2Var = new k2();
        f85501a = k2Var;
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        f85503c = vs4.c.a();
        Boolean bool = Boolean.FALSE;
        f85504d = new ue.s(bool);
        f85505e = new ue.s(bool);
        f85506f = new ue.s(bool);
        f85507g = new ue.s(bool);
        f85508h = new ue.s(bool);
        f85509i = new ue.s(bool);
        f85510j = new ue.s(bool);
        f85511k = new ue.s(bool);
        iw1.e0 e0Var = (iw1.e0) bv4.n0.c(iw1.e0.class);
        f85512l = com.tencent.mm.sdk.platformtools.a0.c() ? false : e0Var != null ? ((oy1.e) e0Var).Na(iw1.d0.clicfg_wxa_enable_comm_lib_v8_snapshot_app, k2Var.a()) : k2Var.a();
        f85513m = com.tencent.mm.sdk.platformtools.a0.c() ? false : e0Var != null ? ((oy1.e) e0Var).Na(iw1.d0.clicfg_wxa_enable_comm_lib_v8_snapshot_node_game, k2Var.d()) : k2Var.d();
        f85514n = 3;
        f85515o = 259200000L;
        f85516p = 3;
        f85517q = 6;
        f85518r = 10;
    }

    public final boolean a() {
        return ((Boolean) f85504d.b(this, f85502b[0])).booleanValue();
    }

    public final boolean b() {
        return ((Boolean) f85506f.b(this, f85502b[2])).booleanValue();
    }

    public final boolean c() {
        return ((Boolean) f85507g.b(this, f85502b[3])).booleanValue();
    }

    public final boolean d() {
        return ((Boolean) f85511k.b(this, f85502b[7])).booleanValue();
    }

    public final boolean e(ICommLibReader commLibReader, l3 category) {
        kotlin.jvm.internal.o.g(commLibReader, "commLibReader");
        kotlin.jvm.internal.o.g(category, "category");
        if (l3.f85523g != category) {
            if (l3.f85524h == category) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotConfig", "isEnable, ban by category", null);
            }
            return false;
        }
        if (!f85512l) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotConfig", "isEnable, ban by category", null);
            return false;
        }
        String strZ0 = commLibReader.Z0();
        kotlin.jvm.internal.o.f(strZ0, "versionName(...)");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotConfig", "isEnable, libVersionName: ".concat(strZ0), null);
        return strZ0.compareTo("2.28.1") >= 0;
    }

    public final boolean f(ICommLibReader commLibReader, l3 category) {
        kotlin.jvm.internal.o.g(commLibReader, "commLibReader");
        kotlin.jvm.internal.o.g(category, "category");
        int iOrdinal = category.ordinal();
        if (iOrdinal == 0) {
            return false;
        }
        if (iOrdinal == 1) {
            return f85513m;
        }
        if (iOrdinal == 2) {
            return false;
        }
        throw new oh5.j();
    }
}
