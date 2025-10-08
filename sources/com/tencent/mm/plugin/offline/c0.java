package com.tencent.mm.plugin.offline;

import android.content.Context;
import android.os.Looper;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.storage.y2;
import rg0.j1;

@cv4.b
/* loaded from: classes10.dex */
public class c0 extends bv4.w {

    /* renamed from: m */
    public static boolean f143653m = false;

    /* renamed from: n */
    public static volatile int f143654n = 10;

    /* renamed from: o */
    public static boolean f143655o;

    /* renamed from: d */
    public nd3.c0 f143656d = null;

    /* renamed from: e */
    public n f143657e = null;

    /* renamed from: f */
    public a0 f143658f = null;

    /* renamed from: g */
    public od3.a f143659g = null;

    /* renamed from: h */
    public final q3 f143660h = new q3(Looper.getMainLooper());

    /* renamed from: i */
    public g0 f143661i;

    static {
        com.tencent.mm.wallet_core.a.h("OfflineBindCardRegProcess", l.class);
        com.tencent.mm.wallet_core.a.h("OfflineBindCardProcess", i.class);
        f143655o = false;
    }

    public static c0 da() {
        return (c0) n0.c(c0.class);
    }

    public static synchronized int fa() {
        if (!f143655o && a3.q() && j1.a()) {
            f143654n = j1.u().d().r(y2.BUSINESS_OFFLINE_REGET_TOKEN_NUM_SYNC_INT, 10);
            m2.j("MicroMsg.SubCoreOffline", "init get token count: %s", Integer.valueOf(f143654n));
            f143655o = true;
        }
        return f143654n;
    }

    public void Ba(int i16, String str) {
        if (str != null) {
            j1.i();
            j1.u().d().w(i16, str);
            j1.i();
            j1.u().d().i(true);
        }
    }

    public n aa() {
        j1.b().c();
        if (da().f143657e == null) {
            da().f143657e = new n();
        }
        return da().f143657e;
    }

    public od3.a ga() {
        if (!j1.a()) {
            throw new nt0.c();
        }
        if (da().f143659g == null) {
            c0 c0VarDa = da();
            j1.i();
            c0VarDa.f143659g = new od3.a(j1.u().f345459f);
        }
        return da().f143659g;
    }

    public String ma(int i16) {
        j1.i();
        return (String) j1.u().d().l(i16, null);
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        this.f143661i = new g0();
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        g0 g0Var = this.f143661i;
        if (g0Var != null) {
            g0Var.getClass();
            da().sa().k(g0Var);
            g0Var.f143669d.dead();
        }
        this.f143661i = null;
    }

    public nd3.c0 sa() {
        j1.b().c();
        if (da().f143656d == null) {
            da().f143656d = new nd3.c0();
        }
        return da().f143656d;
    }

    public a0 ya() {
        j1.b().c();
        if (da().f143658f == null) {
            da().f143658f = new a0();
        }
        return da().f143658f;
    }
}
