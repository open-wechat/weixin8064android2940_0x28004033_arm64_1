package com.tencent.mm.plugin.multitalk.model;

import android.content.Context;
import com.tencent.mm.plugin.multitalk.ilinkservice.i4;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.HashMap;
import java.util.HashSet;
import k83.d4;
import k83.e4;
import nt0.lc;
import nt0.mc;

@cv4.b
/* loaded from: classes13.dex */
public class e3 extends bv4.w {

    /* renamed from: d */
    public volatile t0 f141133d;

    /* renamed from: e */
    public volatile v0 f141134e;

    /* renamed from: f */
    public volatile d4 f141135f;

    /* renamed from: g */
    public volatile s0 f141136g;

    /* renamed from: h */
    public volatile l2 f141137h;

    /* renamed from: i */
    public volatile h83.b f141138i;

    /* renamed from: m */
    public volatile h83.d f141139m;

    /* renamed from: n */
    public volatile t1 f141140n;

    /* renamed from: o */
    public volatile r73.f f141141o;

    /* renamed from: p */
    public final lc f141142p = new d3(this);

    public static d2 Ba() {
        return (d2) bv4.n0.c(y.class);
    }

    public static d4 Ca() {
        e3 e3VarDa = da();
        if (e3VarDa.f141135f == null && rg0.j1.a()) {
            synchronized (v0.class) {
                if (e3VarDa.f141135f == null) {
                    e3VarDa.f141135f = new d4();
                }
            }
        }
        return e3VarDa.f141135f;
    }

    public static l2 Fa() {
        e3 e3VarDa = da();
        if (e3VarDa.f141137h == null && rg0.j1.a()) {
            synchronized (v0.class) {
                if (e3VarDa.f141137h == null) {
                    e3VarDa.f141137h = new l2();
                }
            }
        }
        return e3VarDa.f141137h;
    }

    public static s0 aa() {
        e3 e3VarDa = da();
        if (e3VarDa.f141136g == null && rg0.j1.a()) {
            synchronized (v0.class) {
                if (e3VarDa.f141136g == null) {
                    e3VarDa.f141136g = new s0();
                }
            }
        }
        return e3VarDa.f141136g;
    }

    public static e3 da() {
        return (e3) bv4.n0.c(e3.class);
    }

    public static t0 fa() {
        e3 e3VarDa = da();
        if (e3VarDa.f141133d == null && rg0.j1.a()) {
            synchronized (v0.class) {
                if (e3VarDa.f141133d == null) {
                    e3VarDa.f141133d = new t0();
                }
            }
        }
        return e3VarDa.f141133d;
    }

    public static r73.f ga() {
        e3 e3VarDa = da();
        if (e3VarDa.f141141o == null && rg0.j1.a()) {
            synchronized (v0.class) {
                if (e3VarDa.f141141o == null) {
                    e3VarDa.f141141o = new r73.f();
                }
            }
        }
        return e3VarDa.f141141o;
    }

    public static h83.b ma() {
        e3 e3VarDa = da();
        if (e3VarDa.f141138i == null && rg0.j1.a()) {
            synchronized (v0.class) {
                if (e3VarDa.f141138i == null) {
                    e3VarDa.f141138i = new h83.b(rg0.j1.u().f345459f);
                }
            }
        }
        return e3VarDa.f141138i;
    }

    public static v0 sa() {
        e3 e3VarDa = da();
        if (e3VarDa.f141134e == null && rg0.j1.a()) {
            synchronized (v0.class) {
                if (e3VarDa.f141134e == null) {
                    e3VarDa.f141134e = new v0();
                }
            }
        }
        return e3VarDa.f141134e;
    }

    public static h83.d ya() {
        e3 e3VarDa = da();
        if (e3VarDa.f141139m == null && rg0.j1.a()) {
            synchronized (v0.class) {
                if (e3VarDa.f141139m == null) {
                    e3VarDa.f141139m = new h83.d(rg0.j1.u().f345459f);
                }
            }
        }
        return e3VarDa.f141139m;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        t2.f141333b += nt0.w1.g();
        ((rd5.t0) rd5.t0.f344539d).g(s2.f141328d);
        mc mcVarF = rg0.j1.f();
        lc lcVar = this.f141142p;
        if (mcVarF.f314334a) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UninitForUEH", "add , is running , forbid add", null);
        } else {
            ((HashSet) mcVarF.f314335b).add(lcVar);
        }
        Ba().Ka();
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        r4 r4VarH = r4.H(t2.f141333b);
        kotlin.jvm.internal.o.f(r4VarH, "getMMKV(...)");
        if (!kotlin.jvm.internal.o.b(r4VarH.getString("mmkv_multitalk_status", ""), "")) {
            r4 r4VarH2 = r4.H(t2.f141333b);
            kotlin.jvm.internal.o.f(r4VarH2, "getMMKV(...)");
            r4VarH2.putInt("mmkv_multitalk_status_notAllowRecovery", 1);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SubCoreMultiTalk", "onAccountReleased: ", null);
        if (this.f141133d != null) {
            this.f141133d.d();
            this.f141133d = null;
        }
        if (this.f141134e != null) {
            v0 v0Var = this.f141134e;
            v0Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "close: ", null);
            try {
                com.tencent.mm.sdk.platformtools.a3.f181960a.unregisterReceiver(v0Var.f141373u1);
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MT.MultiTalkManager", th6, "unregister phoneStatusReceiver failed.", new Object[0]);
            }
            v0Var.f141375v1.dead();
            v0Var.f141361p = false;
            if (v0Var.f141368s != e4.Init) {
                v0Var.f(false, false);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "steve: account release. uninit ilink so", null);
                i4 i4Var = i4.INSTANCE;
                i4Var.H(i4Var.f140829i2);
            }
            HashMap map = v0Var.W;
            if (map != null) {
                map.clear();
            }
            this.f141134e = null;
        }
        if (this.f141137h != null) {
            l2 l2Var = this.f141137h;
            l2Var.f141236b = false;
            l2Var.f141235a = false;
            this.f141137h = null;
        }
        mc mcVarF = rg0.j1.f();
        lc lcVar = this.f141142p;
        if (mcVarF.f314334a) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UninitForUEH", "remove , is running , forbid remove", null);
        } else {
            ((HashSet) mcVarF.f314335b).remove(lcVar);
        }
    }
}
