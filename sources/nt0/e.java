package nt0;

import android.content.SharedPreferences;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public class e {

    /* renamed from: a */
    public volatile qa f314183a;

    /* renamed from: b */
    public volatile pa f314184b;

    /* renamed from: c */
    public volatile pt0.e f314185c;

    /* renamed from: d */
    public volatile pt0.f f314186d;

    /* renamed from: e */
    public volatile com.tencent.mm.storage.m f314187e;

    /* renamed from: f */
    public volatile com.tencent.mm.storage.q f314188f;

    /* renamed from: g */
    public volatile com.tencent.mm.storage.o f314189g;

    /* renamed from: h */
    public volatile pt0.d f314190h;

    public pa A() {
        if (this.f314184b == null && rg0.j1.a()) {
            synchronized (this) {
                if (this.f314184b == null) {
                    this.f314184b = new pa(rg0.j1.u().f345459f, ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa());
                }
            }
        }
        return this.f314184b;
    }

    public qa B() {
        if (this.f314183a == null && rg0.j1.a()) {
            synchronized (this) {
                if (this.f314183a == null) {
                    this.f314183a = new qa(rg0.j1.u().f345459f, ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga());
                }
            }
        }
        return this.f314183a;
    }

    public s53.n0 C() {
        return ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ra();
    }

    public int D() {
        rg0.j1.i();
        return rg0.j1.b().h();
    }

    public SharedPreferences E(String str) {
        rg0.j1.i();
        rg0.b0 b0VarU = rg0.j1.u();
        b0VarU.getClass();
        int iH = rg0.j1.b().h();
        if (iH == 0) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = b0VarU.f345465l;
        if (concurrentHashMap.containsKey(str)) {
            return (SharedPreferences) concurrentHashMap.get(str);
        }
        try {
            String str2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getFilesDir().getParent() + "/shared_prefs/";
            String str3 = com.tencent.mm.sdk.platformtools.a3.e() + str + iH + ".xml";
            String str4 = com.tencent.mm.sdk.platformtools.a3.e() + str + iH + ".xml.bak";
            com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(str2 + str3);
            if (r6Var.m()) {
                r6Var.l();
            }
            com.tencent.mm.vfs.r6 r6Var2 = new com.tencent.mm.vfs.r6(str2 + str4);
            if (r6Var2.m()) {
                r6Var2.l();
            }
        } catch (Exception unused) {
        }
        String strA = com.tencent.mm.sdk.platformtools.z2.a(String.valueOf(iH / 2));
        StringBuilder sb6 = new StringBuilder();
        sb6.append(com.tencent.mm.sdk.platformtools.a3.e());
        sb6.append(str);
        sb6.append(com.tencent.mm.sdk.platformtools.z2.a(iH + strA));
        SharedPreferences sharedPreferences = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences(sb6.toString(), 0);
        concurrentHashMap.put(str, sharedPreferences);
        return sharedPreferences;
    }

    public boolean F() {
        rg0.j1.i();
        return rg0.j1.u().l();
    }

    public boolean G() {
        rg0.j1.i();
        return rg0.j1.b().u();
    }

    public void H(i8 i8Var) {
        rg0.j1.i();
        rg0.j1.b().A(i8Var);
    }

    public void a(i8 i8Var) {
        rg0.j1.i();
        rg0.j1.b().a(i8Var);
    }

    public void b(int i16) {
        for (zq.q qVar : ((zq.c) zq.g.f(vr.e2.class)).all()) {
            if (zq.g.d(zq.g.f446839c, qVar)) {
                ((vr.e2) ((zq.n) qVar.get())).Qf(i16);
            }
        }
        if ((i16 & 16) != 0) {
            g9.h("medianote", null);
            ((com.tencent.mm.storage.q3) n8.b().s()).k("medianote");
            ((o90.e) ((p90.j) bv4.n0.c(p90.j.class))).getClass();
            com.tencent.mm.modelsimple.h1.L("medianote", 15);
        }
    }

    public void c() {
        String strH = rg0.j1.u().h();
        String strE = rg0.j1.u().e();
        String[] strArrD = new com.tencent.mm.vfs.r6(strH).D(new d(this));
        if (strArrD == null) {
            return;
        }
        for (String str : strArrD) {
            String str2 = strE + str + ".dump";
            com.tencent.mm.vfs.w6.h(str2);
            com.tencent.mm.vfs.w6.c(strH + str, str2);
            StringBuilder sb6 = new StringBuilder("Exported: ");
            sb6.append(str2);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AccountStorage", sb6.toString(), null);
        }
    }

    public String d() {
        StringBuilder sb6 = new StringBuilder();
        rg0.j1.i();
        sb6.append(rg0.j1.u().e());
        sb6.append("attachment/");
        return sb6.toString();
    }

    public String e() {
        StringBuilder sb6 = new StringBuilder();
        rg0.j1.i();
        sb6.append(rg0.j1.u().e());
        sb6.append("emoji/");
        return sb6.toString();
    }

    public String f() {
        StringBuilder sb6 = new StringBuilder();
        rg0.j1.i();
        sb6.append(rg0.j1.u().e());
        sb6.append("record/");
        return sb6.toString();
    }

    public String g() {
        StringBuilder sb6 = new StringBuilder();
        rg0.j1.i();
        sb6.append(rg0.j1.u().e());
        sb6.append("image/shakeTranImg/");
        return sb6.toString();
    }

    public com.tencent.mm.storage.m h() {
        rg0.j1.i();
        rg0.j1.b().c();
        if (this.f314187e == null) {
            synchronized (this) {
                if (this.f314187e == null) {
                    this.f314187e = new com.tencent.mm.storage.m(rg0.j1.u().f345459f);
                }
            }
        }
        return this.f314187e;
    }

    public com.tencent.mm.storage.o i() {
        rg0.j1.i();
        rg0.j1.b().c();
        if (this.f314189g == null) {
            synchronized (this) {
                if (this.f314189g == null) {
                    this.f314189g = new com.tencent.mm.storage.o(rg0.j1.u().f345459f);
                }
            }
        }
        return this.f314189g;
    }

    public com.tencent.mm.storage.q j() {
        rg0.j1.i();
        rg0.j1.b().c();
        if (this.f314188f == null) {
            synchronized (this) {
                if (this.f314188f == null) {
                    this.f314188f = new com.tencent.mm.storage.q(rg0.j1.u().f345459f);
                }
            }
        }
        return this.f314188f;
    }

    public com.tencent.mm.storage.v k() {
        return ((bu0.b1) ((bu0.e2) bv4.n0.c(bu0.e2.class))).fa(null);
    }

    public com.tencent.mm.storage.w l() {
        return ((bu0.b1) ((bu0.e2) bv4.n0.c(bu0.e2.class))).da();
    }

    public n7 m() {
        rg0.j1.i();
        rg0.j1.b().c();
        return ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a();
    }

    public pt0.d n() {
        rg0.j1.i();
        rg0.j1.b().c();
        if (this.f314190h == null) {
            synchronized (this) {
                if (this.f314190h == null) {
                    this.f314190h = new pt0.d();
                }
            }
        }
        return this.f314190h;
    }

    public pt0.e o() {
        rg0.j1.i();
        rg0.j1.b().c();
        if (this.f314185c == null) {
            synchronized (this) {
                if (this.f314185c == null) {
                    this.f314185c = new pt0.e();
                }
            }
        }
        return this.f314185c;
    }

    public pt0.f p() {
        rg0.j1.i();
        rg0.j1.b().c();
        if (this.f314186d == null) {
            synchronized (this) {
                if (this.f314186d == null) {
                    this.f314186d = new pt0.f();
                }
            }
        }
        return this.f314186d;
    }

    public com.tencent.mm.storage.r2 q() {
        rg0.j1.i();
        return rg0.j1.u().d();
    }

    public com.tencent.mm.storage.h7 r() {
        return ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa();
    }

    public com.tencent.mm.storage.o7 s() {
        return ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga();
    }

    public xu4.a0 t() {
        rg0.j1.i();
        return rg0.j1.u().f345459f;
    }

    public s53.t u() {
        return ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ba();
    }

    public s53.e0 v() {
        return ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka();
    }

    public un0.e w() {
        rg0.j1.i();
        rg0.j1.b().c();
        return ((jd3.e) ((un0.f) bv4.n0.c(un0.f.class))).aa();
    }

    public s53.g0 x() {
        return ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma();
    }

    public int y() {
        rg0.j1.i();
        return rg0.j1.b().f345553k;
    }

    public s53.j0 z() {
        return ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Na();
    }
}
