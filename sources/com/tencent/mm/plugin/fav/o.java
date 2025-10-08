package com.tencent.mm.plugin.fav;

import android.content.Context;
import androidx.lifecycle.c1;
import androidx.lifecycle.j1;
import bv4.n0;
import com.tencent.mm.app.b0;
import com.tencent.mm.app.k2;
import com.tencent.mm.autogen.events.StartFavServiceEvent;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.wxmm.v2helper;
import es2.z;
import g02.b1;
import g02.f0;
import g02.g0;
import g02.k0;
import g02.l0;
import g02.o0;
import g02.p0;
import g02.x0;
import g02.y;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import vz1.a4;
import vz1.f3;
import vz1.g4;
import vz1.h3;
import vz1.i3;
import vz1.j3;
import vz1.k3;
import vz1.k4;
import vz1.l3;
import vz1.m3;
import vz1.o1;
import vz1.r3;
import vz1.s2;
import vz1.w3;
import vz1.y3;
import vz1.z3;
import zz1.a0;

@cv4.b
/* loaded from: classes13.dex */
public class o extends ug0.o implements g4 {

    /* renamed from: m */
    public final r3[] f94705m = {null};

    /* renamed from: n */
    public final h3[] f94706n = {null};

    /* renamed from: o */
    public final w3[] f94707o = {null};

    /* renamed from: p */
    public final m3[] f94708p = {null};

    /* renamed from: q */
    public final j3[] f94709q = {null};

    /* renamed from: r */
    public final s2[] f94710r = {null};

    /* renamed from: s */
    public final k3[] f94711s = {null};

    /* renamed from: t */
    public final x0[] f94712t = {null};

    /* renamed from: u */
    public final p0[] f94713u = {null};

    /* renamed from: v */
    public final o0[] f94714v = {null};

    /* renamed from: w */
    public final IListener f94715w;

    /* renamed from: x */
    public final k2 f94716x;

    public o() {
        final b0 b0Var = b0.f50648d;
        this.f94715w = new IListener<StartFavServiceEvent>(b0Var) { // from class: com.tencent.mm.plugin.fav.PluginFav$4
            {
                this.__eventId = 290524430;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                m2.j("MicroMsg.Fav.PluginFav", "runService", null);
                o oVar = this.f94677d;
                oVar.Fa();
                ((g0) oVar.Fa()).I3();
                if (!ug0.g.class.isAssignableFrom(g02.q.class)) {
                    throw new IllegalArgumentException(oVar.getClass().getName().concat(" must extends FeatureServiceComponent"));
                }
                c1 c1VarA = new j1(oVar.getViewModel(), new ug0.e(oVar)).a(g02.q.class);
                kotlin.jvm.internal.o.f(c1VarA, "get(...)");
                ((g02.q) ((ug0.g) c1VarA)).K3();
                if (oVar.Mb() != null) {
                    ((x0) oVar.Mb()).c();
                }
                if (oVar.Jb() != null) {
                    oVar.Jb().c();
                }
                if (oVar.Ia() == null) {
                    return false;
                }
                o0 o0VarIa = oVar.Ia();
                o0VarIa.getClass();
                rg0.j1.e().j(new l0(o0VarIa));
                return false;
            }
        };
        this.f94716x = new n(this);
    }

    @Override // ug0.o
    public void Ba() {
        this.f94715w.dead();
        this.f94716x.dead();
        k4.f387368m.set(0);
        m2.k();
        ((d0) ((z) n0.c(z.class))).Db(256);
        ((d0) ((z) n0.c(z.class))).Hb(6);
        synchronized (this.f94712t) {
            x0 x0Var = this.f94712t[0];
            if (x0Var != null) {
                x0Var.getClass();
                m2.j("MicroMsg.Fav.FavSendService", "stop", null);
                x0Var.b();
                x0Var.f234708i.d();
                x0Var.f234704e = 0;
                rg0.j1.d().s(401, x0Var);
                this.f94712t[0] = null;
            }
        }
        synchronized (this.f94713u) {
            p0 p0Var = this.f94713u[0];
            if (p0Var != null) {
                p0Var.getClass();
                m2.j("MicroMsg.Fav.FavModService", "stop", null);
                p0Var.b();
                p0Var.f234659i.d();
                p0Var.f234655e = 0;
                rg0.j1.d().s(v2helper.EMethodSetAgcRxOn, p0Var);
                this.f94713u[0] = null;
            }
        }
        synchronized (this.f94714v) {
            o0 o0Var = this.f94714v[0];
            if (o0Var != null) {
                o0Var.getClass();
                m2.j("MicroMsg.Fav.FavEditService", "stop", null);
                rg0.j1.d().s(v2helper.EMethodSetAgcRxOn, o0Var);
                rg0.j1.d().s(401, o0Var);
                ((HashMap) o0Var.f234650d).clear();
                this.f94714v[0] = null;
            }
        }
        synchronized (this.f94705m) {
            r3[] r3VarArr = this.f94705m;
            if (r3VarArr[0] != null) {
                r3VarArr[0] = null;
            }
        }
        synchronized (this.f94706n) {
            h3[] h3VarArr = this.f94706n;
            if (h3VarArr[0] != null) {
                h3VarArr[0] = null;
            }
        }
        synchronized (this.f94707o) {
            w3[] w3VarArr = this.f94707o;
            if (w3VarArr[0] != null) {
                w3VarArr[0] = null;
            }
        }
        synchronized (this.f94708p) {
            m3[] m3VarArr = this.f94708p;
            if (m3VarArr[0] != null) {
                m3VarArr[0] = null;
            }
        }
        synchronized (this.f94709q) {
            j3[] j3VarArr = this.f94709q;
            if (j3VarArr[0] != null) {
                j3VarArr[0] = null;
            }
        }
        synchronized (this.f94710r) {
            s2[] s2VarArr = this.f94710r;
            if (s2VarArr[0] != null) {
                s2VarArr[0] = null;
            }
        }
        m2.j("MicroMsg.Fav.PluginFav", "release fav storage", null);
    }

    public void Ca(List list) {
        x3.h(new l(this, new e02.a(list)));
    }

    public int Db() {
        return (int) ((ho.c.g() / 1024) / 1024);
    }

    public i3 Fa() {
        if (!ug0.g.class.isAssignableFrom(g0.class)) {
            throw new IllegalArgumentException(getClass().getName().concat(" must extends FeatureServiceComponent"));
        }
        Object objA = new j1(getViewModel(), new ug0.e(this)).a(g0.class);
        kotlin.jvm.internal.o.f(objA, "get(...)");
        return (i3) ((ug0.g) objA);
    }

    public long Hb() {
        try {
            String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("InputLimitFavImageSize");
            if (x8.K0(strD)) {
                m2.j("MicroMsg.Fav.PluginFav", "getImageSizeLimit nullOrNil", null);
            } else {
                m2.j("MicroMsg.Fav.PluginFav", "getImageSizeLimit " + strD, null);
            }
            return x8.U(strD, 26214400L);
        } catch (Throwable th6) {
            m2.n("MicroMsg.Fav.PluginFav", th6, "getImageSizeLimit", new Object[0]);
            return 26214400L;
        }
    }

    public o0 Ia() {
        o0[] o0VarArr = this.f94714v;
        if (o0VarArr[0] == null) {
            synchronized (o0VarArr) {
                o0[] o0VarArr2 = this.f94714v;
                if (o0VarArr2[0] == null) {
                    o0VarArr2[0] = new o0();
                }
            }
        }
        return this.f94714v[0];
    }

    public p0 Jb() {
        p0[] p0VarArr = this.f94713u;
        if (p0VarArr[0] == null) {
            synchronized (p0VarArr) {
                p0[] p0VarArr2 = this.f94713u;
                if (p0VarArr2[0] == null) {
                    p0VarArr2[0] = new p0();
                }
            }
        }
        return this.f94713u[0];
    }

    public f3 Ka() {
        if (!ug0.g.class.isAssignableFrom(g02.q.class)) {
            throw new IllegalArgumentException(getClass().getName().concat(" must extends FeatureServiceComponent"));
        }
        Object objA = new j1(getViewModel(), new ug0.e(this)).a(g02.q.class);
        kotlin.jvm.internal.o.f(objA, "get(...)");
        return (f3) ((ug0.g) objA);
    }

    public h3 Ma() {
        h3[] h3VarArr = this.f94706n;
        if (h3VarArr[0] == null) {
            synchronized (h3VarArr) {
                if (this.f94706n[0] == null) {
                    if (i02.e.d()) {
                        this.f94706n[0] = new f02.a(i02.e.f265980a.b());
                    } else {
                        this.f94706n[0] = new h02.a(i02.e.f265980a.a());
                    }
                }
            }
        }
        return this.f94706n[0];
    }

    public y3 Mb() {
        x0[] x0VarArr = this.f94712t;
        if (x0VarArr[0] == null) {
            synchronized (x0VarArr) {
                x0[] x0VarArr2 = this.f94712t;
                if (x0VarArr2[0] == null) {
                    x0VarArr2[0] = new x0();
                }
            }
        }
        return this.f94712t[0];
    }

    public j3 Na() {
        j3[] j3VarArr = this.f94709q;
        if (j3VarArr[0] == null) {
            synchronized (j3VarArr) {
                if (this.f94709q[0] == null) {
                    if (i02.e.d()) {
                        this.f94709q[0] = new f02.b(i02.e.f265980a.b());
                    } else {
                        this.f94709q[0] = new h02.b(i02.e.f265980a.a());
                    }
                }
            }
        }
        return this.f94709q[0];
    }

    public k3 Pa() {
        k3[] k3VarArr = this.f94711s;
        if (k3VarArr[0] == null) {
            synchronized (k3VarArr) {
                if (this.f94711s[0] == null) {
                    if (i02.e.d()) {
                        this.f94711s[0] = new wz1.k();
                    } else {
                        this.f94711s[0] = new wz1.e();
                    }
                }
            }
        }
        return this.f94711s[0];
    }

    public long Qb() {
        try {
            String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("InputLimitFavVideoSize");
            if (x8.K0(strD)) {
                m2.j("MicroMsg.Fav.PluginFav", "getVideoSizeLimit nullOrNil", null);
            } else {
                m2.j("MicroMsg.Fav.PluginFav", "getVideoSizeLimit " + strD, null);
            }
            return x8.U(strD, 26214400L);
        } catch (Throwable th6) {
            m2.n("MicroMsg.Fav.PluginFav", th6, "getVideoSizeLimit", new Object[0]);
            return 26214400L;
        }
    }

    public l3 Ra() {
        if (!ug0.g.class.isAssignableFrom(k0.class)) {
            throw new IllegalArgumentException(getClass().getName().concat(" must extends FeatureServiceComponent"));
        }
        Object objA = new j1(getViewModel(), new ug0.e(this)).a(k0.class);
        kotlin.jvm.internal.o.f(objA, "get(...)");
        return (l3) ((ug0.g) objA);
    }

    public m3 Sa() {
        m3[] m3VarArr = this.f94708p;
        if (m3VarArr[0] == null) {
            synchronized (m3VarArr) {
                if (this.f94708p[0] == null) {
                    if (i02.e.d()) {
                        this.f94708p[0] = new f02.e(i02.e.f265980a.b());
                    } else {
                        this.f94708p[0] = new h02.c(i02.e.f265980a.a());
                    }
                }
            }
        }
        return this.f94708p[0];
    }

    public r3 Ta() {
        r3[] r3VarArr = this.f94705m;
        if (r3VarArr[0] == null) {
            synchronized (r3VarArr) {
                if (this.f94705m[0] == null) {
                    if (i02.e.d()) {
                        this.f94705m[0] = new f02.f(i02.e.f265980a.b());
                    } else {
                        this.f94705m[0] = new h02.d(i02.e.f265980a.a());
                    }
                }
            }
        }
        return this.f94705m[0];
    }

    public w3 cb() {
        w3[] w3VarArr = this.f94707o;
        if (w3VarArr[0] == null) {
            synchronized (w3VarArr) {
                if (this.f94707o[0] == null) {
                    if (i02.e.d()) {
                        this.f94707o[0] = new f02.h(i02.e.f265980a.b());
                    } else {
                        this.f94707o[0] = new h02.e(i02.e.f265980a.a());
                    }
                }
            }
        }
        return this.f94707o[0];
    }

    @Override // ug0.o
    public void ga(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        set.add(g02.q.class);
        set.add(g02.p.class);
        set.add(y.class);
        set.add(g0.class);
        set.add(f0.class);
        set.add(a02.l.class);
        set.add(a0.class);
        set.add(k0.class);
        set.add(b1.class);
    }

    public long hb(int i16) {
        return i16 == 2 ? Hb() : i16 == 4 ? Qb() : ho.c.g();
    }

    public int lb(int i16) {
        return i16 == 2 ? (int) ((Hb() / 1024) / 1024) : i16 == 4 ? (int) ((Qb() / 1024) / 1024) : Db();
    }

    @Override // ug0.o
    public void ma(Context context) {
        m2.j("MicroMsg.Fav.PluginFav", "init fav storage", null);
        ((d0) ((z) n0.c(z.class))).f129183d.b(-86016, new k(this));
        this.f94715w.alive();
        this.f94716x.alive();
        r4 r4Var = o1.f387406a;
        r6 r6Var = new r6(rg0.j1.u().e() + "favorite/");
        if (!r6Var.m() || !r6Var.w()) {
            m2.j("MicroMsg.Fav.PluginFav", "fav root dir not exists, try to make it", null);
            r6Var.H();
        }
        r6 r6Var2 = new r6(o1.F());
        if (!r6Var2.m() || !r6Var2.w()) {
            m2.j("MicroMsg.Fav.PluginFav", "fav web dir not exists, try to make it", null);
            r6Var2.H();
        }
        r6 r6Var3 = new r6(o1.B());
        if (!r6Var3.m() || !r6Var3.w()) {
            m2.j("MicroMsg.Fav.PluginFav", "fav attach dir not exists, try to make it", null);
            r6Var3.H();
        }
        r6 r6Var4 = new r6(rg0.j1.u().e() + "favorite/voice/");
        if (r6Var4.m() && r6Var4.w()) {
            return;
        }
        m2.j("MicroMsg.Fav.PluginFav", "fav voice dir not exists, try to make it", null);
        r6Var4.H();
    }

    public z3 ob() {
        if (!ug0.g.class.isAssignableFrom(a0.class)) {
            throw new IllegalArgumentException(getClass().getName().concat(" must extends FeatureServiceComponent"));
        }
        Object objA = new j1(getViewModel(), new ug0.e(this)).a(a0.class);
        kotlin.jvm.internal.o.f(objA, "get(...)");
        return (z3) ((ug0.g) objA);
    }

    public s2 sb() {
        s2[] s2VarArr = this.f94710r;
        if (s2VarArr[0] == null) {
            synchronized (s2VarArr) {
                s2[] s2VarArr2 = this.f94710r;
                if (s2VarArr2[0] == null) {
                    s2VarArr2[0] = new s2();
                }
            }
        }
        return this.f94710r[0];
    }

    public a4 vb() {
        if (!ug0.g.class.isAssignableFrom(a02.l.class)) {
            throw new IllegalArgumentException(getClass().getName().concat(" must extends FeatureServiceComponent"));
        }
        Object objA = new j1(getViewModel(), new ug0.e(this)).a(a02.l.class);
        kotlin.jvm.internal.o.f(objA, "get(...)");
        return (a4) ((ug0.g) objA);
    }
}
