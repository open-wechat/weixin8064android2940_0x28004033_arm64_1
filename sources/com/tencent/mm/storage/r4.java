package com.tencent.mm.storage;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import tq4.lf;

/* loaded from: classes10.dex */
public class r4 implements uu4.e {

    /* renamed from: u */
    public static final v55.d1 f183735u;

    /* renamed from: c */
    public uu4.l f183738c;

    /* renamed from: d */
    public uu4.d f183739d;

    /* renamed from: e */
    public uu4.k f183740e;

    /* renamed from: f */
    public uu4.x f183741f;

    /* renamed from: g */
    public uu4.z f183742g;

    /* renamed from: h */
    public uu4.t f183743h;

    /* renamed from: i */
    public uu4.v f183744i;

    /* renamed from: j */
    public uu4.r f183745j;

    /* renamed from: k */
    public uu4.b0 f183746k;

    /* renamed from: l */
    public uu4.d0 f183747l;

    /* renamed from: m */
    public uu4.p f183748m;

    /* renamed from: n */
    public uu4.f0 f183749n;

    /* renamed from: o */
    public uu4.b f183750o;

    /* renamed from: p */
    public uu4.n f183751p;

    /* renamed from: q */
    public uu4.h f183752q;

    /* renamed from: r */
    public bq.t f183753r;

    /* renamed from: a */
    public final boolean[] f183736a = {false};

    /* renamed from: b */
    public final boolean[] f183737b = {false};

    /* renamed from: s */
    public final ht4.o0 f183754s = new o4(this);

    /* renamed from: t */
    public final ht4.o0 f183755t = new p4(this);

    static {
        new ArrayList();
        new HashMap();
        f183735u = new q4();
    }

    public r4(o4 o4Var) {
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiStorageMgr", "EmojiStorageMgr: %s", new com.tencent.mm.sdk.platformtools.c4());
    }

    public static r4 f() {
        r4 r4Var = (r4) f183735u.b();
        boolean[] zArr = r4Var.f183736a;
        if (!zArr[0]) {
            synchronized (zArr) {
                if (!r4Var.f183736a[0]) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiStorageMgr", "initStorage: ", null);
                    boolean z16 = rg0.j1.u().f345459f != null && rg0.j1.u().f345459f.z();
                    if (!z16) {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.emoji.EmojiStorageMgr", "initStorage: db close %s", rg0.j1.u().f345459f);
                    }
                    r4Var.f183738c = new uu4.l(rg0.j1.u().f345459f);
                    uu4.d dVar = new uu4.d(rg0.j1.u().f345459f);
                    r4Var.f183739d = dVar;
                    dVar.f376118e = r4Var;
                    r4Var.f183740e = new uu4.k(rg0.j1.u().f345459f);
                    r4Var.f183743h = new uu4.t(rg0.j1.u().f345459f);
                    r4Var.f183744i = new uu4.v(rg0.j1.u().f345459f);
                    r4Var.f183745j = new uu4.r(rg0.j1.u().f345459f);
                    r4Var.f183741f = new uu4.x(rg0.j1.u().f345459f);
                    r4Var.f183742g = new uu4.z(rg0.j1.u().f345459f);
                    r4Var.f183746k = new uu4.b0(rg0.j1.u().f345459f);
                    r4Var.f183747l = new uu4.d0(rg0.j1.u().f345459f);
                    r4Var.f183748m = new uu4.p(rg0.j1.u().f345459f);
                    r4Var.f183749n = new uu4.f0();
                    r4Var.f183750o = new uu4.b(rg0.j1.u().f345459f);
                    r4Var.f183751p = new uu4.n(rg0.j1.u().f345459f);
                    r4Var.f183752q = new uu4.h(rg0.j1.u().f345459f);
                    r4Var.f183753r = bq.t.g();
                    if (z16) {
                        r4Var.f183736a[0] = true;
                    }
                }
            }
        }
        boolean[] zArr2 = r4Var.f183737b;
        if (!zArr2[0]) {
            synchronized (zArr2) {
                if (!r4Var.f183737b[0]) {
                    if (rg0.j1.a()) {
                        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                        if (context != null) {
                            boolean zBooleanValue = ((Boolean) rg0.j1.u().d().l(274480, Boolean.TRUE)).booleanValue();
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiStorageMgr", "[oneliang]initCore,need init emoji:%s", String.valueOf(zBooleanValue));
                            if (zBooleanValue) {
                                r4Var.c().J2(context);
                                r4Var.b().J1(context);
                            }
                            rg0.j1.u().d().w(274480, Boolean.FALSE);
                        }
                        r2 r2VarD = rg0.j1.u().d();
                        y2 y2Var = y2.USERINFO_EMOJI_CUREENT_VERSION_INT;
                        if (((Integer) r2VarD.m(y2Var, 0)).intValue() != lf.f366626g) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            r4Var.b().X1();
                            rg0.j1.u().d().x(y2Var, Integer.valueOf(lf.f366626g));
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiStorageMgr", "recoverCustomEmojiGroup use time:%d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                        }
                        r2 r2VarD2 = rg0.j1.u().d();
                        y2 y2Var2 = y2.USERINFO_EMOJI_UPDATE_EMOJI_GROUP_COUNT_BOOLEAN;
                        if (((Boolean) r2VarD2.m(y2Var2, Boolean.TRUE)).booleanValue()) {
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            rg0.j1.u().d().x(y2Var2, Boolean.valueOf(!r4Var.b().o2()));
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiStorageMgr", "updateEmojiGroupCount use time:%d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2));
                        }
                        r4Var.f183737b[0] = true;
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.emoji.EmojiStorageMgr", "Not login, skip rest logic this time.", null);
                    }
                }
            }
        }
        return r4Var;
    }

    public uu4.k a() {
        uu4.k kVar;
        synchronized (this.f183736a) {
            kVar = this.f183740e;
        }
        return kVar;
    }

    public uu4.d b() {
        uu4.d dVar;
        synchronized (this.f183736a) {
            dVar = this.f183739d;
        }
        return dVar;
    }

    public uu4.l c() {
        uu4.l lVar;
        synchronized (this.f183736a) {
            lVar = this.f183738c;
        }
        return lVar;
    }

    public uu4.t d() {
        uu4.t tVar;
        synchronized (this.f183736a) {
            tVar = this.f183743h;
        }
        return tVar;
    }

    public uu4.x e() {
        uu4.x xVar;
        synchronized (this.f183736a) {
            xVar = this.f183741f;
        }
        return xVar;
    }

    public void g(String str) {
        boolean z16 = false;
        boolean z17 = !com.tencent.mm.sdk.platformtools.x8.K0(str) && str.equals("event_update_group");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str) && str.equalsIgnoreCase("productID")) {
            z16 = true;
        }
        if (z17) {
            if (!rg0.j1.b().m()) {
                return;
            }
            ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).getClass();
            ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).fa().g();
        }
        if (z17 || z16) {
            this.f183753r.o(true);
        }
    }
}
