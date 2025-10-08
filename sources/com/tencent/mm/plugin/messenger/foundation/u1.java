package com.tencent.mm.plugin.messenger.foundation;

import android.content.Context;
import com.tencent.mm.storage.a7;
import com.tencent.mm.storage.b4;
import com.tencent.mm.storage.d7;
import com.tencent.mm.storage.h9;
import com.tencent.mm.storage.k8;
import com.tencent.mm.storage.n9;
import com.tencent.mm.storage.o3;
import com.tencent.mm.storage.q3;
import com.tencent.mm.storage.s6;
import com.tencent.mm.storage.u6;
import com.tencent.mm.storage.x7;
import com.tencent.mm.storage.x9;
import r53.i3;

@cv4.b
/* loaded from: classes7.dex */
public class u1 extends bv4.w implements i3 {

    /* renamed from: d */
    public volatile o3 f139934d;

    /* renamed from: e */
    public volatile x9 f139935e;

    /* renamed from: f */
    public volatile a7 f139936f;

    /* renamed from: g */
    public volatile k8 f139937g;

    /* renamed from: h */
    public volatile q3 f139938h;

    /* renamed from: i */
    public volatile lv0.f f139939i;

    /* renamed from: m */
    public volatile h9 f139940m;

    /* renamed from: n */
    public volatile b4 f139941n;

    /* renamed from: o */
    public volatile u6 f139942o;

    /* renamed from: p */
    public volatile s6 f139943p;

    /* renamed from: q */
    public volatile x7 f139944q;

    /* renamed from: r */
    public volatile n9 f139945r;

    /* renamed from: s */
    public volatile com.tencent.mm.storage.h2 f139946s;

    /* renamed from: t */
    public volatile d7 f139947t;

    public s53.t Ba() {
        if (this.f139936f == null && rg0.j1.a()) {
            synchronized (a7.class) {
                if (this.f139936f == null) {
                    this.f139936f = new a7(rg0.j1.u().f345459f);
                }
            }
        }
        return this.f139936f;
    }

    public s53.u Ca() {
        if (this.f139944q == null && rg0.j1.a()) {
            synchronized (x7.class) {
                if (this.f139944q == null) {
                    this.f139944q = new x7(rg0.j1.u().f345459f);
                }
            }
        }
        return this.f139944q;
    }

    public s53.x Fa() {
        if (this.f139939i == null && rg0.j1.a()) {
            synchronized (s53.x.class) {
                if (this.f139939i == null) {
                    this.f139939i = new lv0.f();
                }
            }
        }
        return this.f139939i;
    }

    /* renamed from: Ia */
    public k8 Ka() {
        boolean z16;
        if (this.f139937g == null && rg0.j1.a()) {
            o3 o3VarFa = fa();
            q3 q3VarGa = ga();
            synchronized (k8.class) {
                if (this.f139937g == null) {
                    this.f139937g = new k8(rg0.j1.u().f345459f, o3VarFa, q3VarGa);
                    z16 = true;
                } else {
                    z16 = false;
                }
            }
            if (z16) {
                zq.g.b(xz.e.class, new zq.o() { // from class: com.tencent.mm.plugin.messenger.foundation.u1$$a
                    @Override // zq.o
                    public final boolean a(zq.n nVar) {
                        u1 u1Var = this.f139948a;
                        xz.e eVar = (xz.e) nVar;
                        u1Var.getClass();
                        com.tencent.mm.sdk.platformtools.m2.j("MessengerStorageService", "add AbstractMessageStorage %s", eVar);
                        try {
                            u1Var.f139937g.q0(eVar.q3(u1Var.f139937g));
                        } catch (Exception e16) {
                            com.tencent.mm.sdk.platformtools.m2.n("MessengerStorageService", e16, null, new Object[0]);
                        }
                        return false;
                    }
                });
            }
        }
        return this.f139937g;
    }

    public s53.g0 Ma() {
        if (rg0.j1.a()) {
            return lv0.a0.f300810a;
        }
        return null;
    }

    public s53.j0 Na() {
        if (this.f139940m == null && rg0.j1.a()) {
            synchronized (h9.class) {
                if (this.f139940m == null) {
                    this.f139940m = new h9(rg0.j1.u().f345459f);
                }
            }
        }
        return this.f139940m;
    }

    public s53.k0 Pa() {
        if (this.f139945r == null && rg0.j1.a()) {
            synchronized (n9.class) {
                if (this.f139945r == null) {
                    this.f139945r = new n9(rg0.j1.u().f345459f);
                }
            }
        }
        return this.f139945r;
    }

    public s53.n0 Ra() {
        if (this.f139935e == null && rg0.j1.a()) {
            synchronized (x9.class) {
                if (this.f139935e == null) {
                    this.f139935e = new x9(rg0.j1.u().f345459f);
                }
            }
        }
        return this.f139935e;
    }

    public s53.o aa() {
        if (this.f139946s == null && rg0.j1.a()) {
            synchronized (s53.o.class) {
                if (this.f139946s == null) {
                    this.f139946s = new com.tencent.mm.storage.h2(rg0.j1.u().f345459f);
                }
            }
        }
        return this.f139946s;
    }

    /* renamed from: da */
    public o3 fa() {
        if (this.f139934d == null && rg0.j1.a()) {
            synchronized (o3.class) {
                if (this.f139934d == null) {
                    this.f139934d = new o3(rg0.j1.u().f345459f);
                }
            }
        }
        return this.f139934d;
    }

    public q3 ga() {
        if (this.f139938h == null && rg0.j1.a()) {
            synchronized (q3.class) {
                if (this.f139938h == null) {
                    this.f139938h = new q3(rg0.j1.u().f345459f);
                }
            }
        }
        return this.f139938h;
    }

    public s53.p ma() {
        if (this.f139941n == null && rg0.j1.a()) {
            synchronized (b4.class) {
                if (this.f139941n == null) {
                    this.f139941n = new b4(rg0.j1.u().f345459f);
                }
            }
        }
        return this.f139941n;
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        if (this.f139934d != null) {
            o3 o3Var = this.f139934d;
            ((on0.f) o3Var.f183665g).clear();
            ((on0.f) o3Var.f183666h).clear();
        }
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        super.onCreate(context);
        rg0.j1.q(i3.class, this);
    }

    public s53.q sa() {
        if (this.f139943p == null && rg0.j1.a()) {
            synchronized (s6.class) {
                if (this.f139943p == null) {
                    this.f139943p = new s6(rg0.j1.u().f345459f);
                }
            }
        }
        return this.f139943p;
    }

    public s53.r ya() {
        if (this.f139942o == null && rg0.j1.a()) {
            synchronized (u6.class) {
                if (this.f139942o == null) {
                    this.f139942o = new u6(rg0.j1.u().f345459f);
                }
            }
        }
        return this.f139942o;
    }
}
