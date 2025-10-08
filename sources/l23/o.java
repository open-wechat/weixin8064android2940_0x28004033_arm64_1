package l23;

import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.plugin.magicbrush.api.WxaMagicPkgInfo;
import com.tencent.mm.plugin.magicbrush.j4;
import com.tencent.mm.plugin.magicbrush.r3;
import com.tencent.mm.plugin.magicbrush.r4;
import com.tencent.mm.plugin.magicbrush.t6;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.udr.api.WxUdrResource;
import com.tencent.mm.udr.r0;
import com.tencent.mm.vfs.w6;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import rd5.t0;
import rd5.u0;

/* loaded from: classes8.dex */
public abstract class o extends f0 {

    /* renamed from: e */
    public f f295346e;

    /* renamed from: f */
    public final oh5.g f295347f;

    /* renamed from: g */
    public final oh5.g f295348g;

    /* renamed from: h */
    public final oh5.g f295349h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(String instanceName) {
        super(instanceName);
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        this.f295347f = oh5.h.a(new m(this));
        this.f295348g = oh5.h.a(new k(this));
        this.f295349h = oh5.h.a(new j(this));
    }

    public static final t1 h(o oVar, n0 n0Var) {
        String str;
        t1 t1Var;
        j23.f0 tVar;
        Collection collectionX = oVar.x();
        nh5.a.g("No biz permits current pkg manager to manage file!", !collectionX.isEmpty());
        String strP = oVar.p();
        if (n0Var instanceof m0) {
            str = ((m0) n0Var).f295343a;
            t1Var = null;
        } else if (n0Var instanceof l0) {
            t1Var = ((l0) n0Var).f295341a;
            str = null;
        } else {
            str = null;
            t1Var = null;
        }
        int size = collectionX.size();
        String instanceName = oVar.f295327d;
        if (size <= 1) {
            bv4.m mVarC = bv4.n0.c(r3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            kotlin.jvm.internal.o.g(instanceName, "instanceName");
            return com.tencent.mm.plugin.magicbrush.fs.k.f139248a.a(instanceName, str, strP, t1Var, null);
        }
        r3 r3Var = (r3) bv4.n0.c(r3.class);
        Collection collection = collectionX;
        List listQ0 = ph5.n0.Q0(collection);
        ((r4) r3Var).getClass();
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        com.tencent.mm.plugin.magicbrush.fs.k kVar = com.tencent.mm.plugin.magicbrush.fs.k.f139248a;
        String lowerCase = instanceName.toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
        HashMap map = com.tencent.mm.plugin.magicbrush.fs.k.f139250c;
        if (map.containsKey(lowerCase)) {
            tVar = (j23.f0) map.get(lowerCase);
            if (tVar == null) {
                synchronized (kVar) {
                    map.remove(lowerCase);
                }
                tVar = new com.tencent.mm.plugin.magicbrush.fs.t(lowerCase, str, t1Var, listQ0);
                synchronized (kVar) {
                    map.put(lowerCase, tVar);
                }
            } else {
                j23.f0.O6(tVar, lowerCase, str, null, t1Var, null, 16, null);
            }
        } else {
            tVar = new com.tencent.mm.plugin.magicbrush.fs.t(lowerCase, str, t1Var, listQ0);
            synchronized (kVar) {
                map.put(lowerCase, tVar);
            }
        }
        j23.f0 f0Var = tVar;
        r3 r3Var2 = (r3) bv4.n0.c(r3.class);
        String strL = oVar.l();
        List listQ02 = ph5.n0.Q0(collection);
        ((r4) r3Var2).getClass();
        z33.b.f441381b.put(strL, listQ02);
        return f0Var;
    }

    @Override // j23.t
    public String a(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        return "";
    }

    @Override // j23.t
    public final t1 b() {
        return (t1) ((oh5.n) this.f295348g).getValue();
    }

    @Override // j23.t
    public final String d() {
        String strD = t().d();
        kotlin.jvm.internal.o.d(strD);
        return strD;
    }

    @Override // j23.t
    public final String e() throws Throwable {
        String strA;
        x33.i iVar = (x33.i) bv4.n0.c(x33.i.class);
        int iA = t().a();
        w33.e eVar = (w33.e) iVar;
        eVar.getClass();
        String instanceName = this.f295327d;
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        String strGa = null;
        m2.j("MircoMsg.MagicPkgConfigFeature", "getPkgAppConfigWithInstanceName, instanceName:" + instanceName + ", version:" + iA, null);
        String strO0 = wk5.n0.o0(instanceName, "-", instanceName);
        if (eVar.fa(strO0) == iA) {
            m2.j("MircoMsg.MagicPkgConfigFeature", "use asset appConfig, ".concat(instanceName), null);
            v33.a aVarDa = eVar.da(strO0);
            if (aVarDa == null || (strA = aVarDa.a()) == null) {
                strA = "";
            }
            strGa = strA;
        } else if (eVar.Ka(strO0)) {
            if (eVar.Fa(strO0) == iA) {
                m2.j("MircoMsg.MagicPkgConfigFeature", "use udr appConfig, ".concat(instanceName), null);
                strGa = eVar.Ca(strO0);
            }
        } else if (eVar.ma(strO0) == iA) {
            m2.j("MircoMsg.MagicPkgConfigFeature", "use boot appConfig, ".concat(instanceName), null);
            strGa = eVar.ga(strO0);
        }
        return strGa == null ? (String) ((oh5.n) this.f295349h).getValue() : strGa;
    }

    @Override // j23.t
    public final void f(di5.l cb6) {
        kotlin.jvm.internal.o.g(cb6, "cb");
        u0 u0Var = t0.f344539d;
        ((t0) u0Var).h(new n(cb6, this), "MagicBrushFs_" + this.f295327d);
    }

    public boolean i() {
        return !(this instanceof u33.a);
    }

    public boolean j() {
        oh5.g gVar = j23.m0.f276238a;
        String bizName = w();
        kotlin.jvm.internal.o.g(bizName, "bizName");
        Boolean bool = (Boolean) ((HashMap) ((oh5.n) j23.m0.f276238a).getValue()).get(bizName);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public abstract a k();

    public final String l() {
        String instanceName = this.f295327d;
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        return wk5.n0.o0(instanceName, "-", instanceName);
    }

    public String m() {
        return l();
    }

    public abstract c n();

    public di5.a o() {
        return l.f295340d;
    }

    public String p() {
        return null;
    }

    public final String q(c cVar) {
        return ((t6) ((j4) bv4.n0.c(j4.class))).ga() + cVar.f295321a;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final l23.f r() {
        /*
            Method dump skipped, instructions count: 747
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: l23.o.r():l23.f");
    }

    @Override // j23.t
    public void release() {
        ((r4) ((r3) bv4.n0.c(r3.class))).getClass();
        String instanceName = this.f295327d;
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        com.tencent.mm.plugin.magicbrush.fs.k kVar = com.tencent.mm.plugin.magicbrush.fs.k.f139248a;
        String lowerCase = instanceName.toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
        HashMap map = com.tencent.mm.plugin.magicbrush.fs.k.f139249b;
        if (map.containsKey(lowerCase)) {
            j23.f0 f0Var = (j23.f0) map.get(lowerCase);
            if (f0Var != null) {
                f0Var.Q3(lowerCase);
                return;
            }
            return;
        }
        HashMap map2 = com.tencent.mm.plugin.magicbrush.fs.k.f139250c;
        if (map2.containsKey(lowerCase)) {
            j23.f0 f0Var2 = (j23.f0) map2.get(lowerCase);
            if (f0Var2 != null) {
                f0Var2.Q3(lowerCase);
            }
            synchronized (kVar) {
                map2.remove(lowerCase);
            }
        }
    }

    public abstract String s();

    public final f t() {
        return (f) ((oh5.n) this.f295347f).getValue();
    }

    public String u() {
        return "debug";
    }

    public String w() {
        return "debug";
    }

    public abstract Collection x();

    public final f y() {
        long j16;
        boolean zJ = j();
        String str = this.f295327d;
        if (zJ && !z()) {
            WxUdrResource wxUdrResourceMa = ((r0) ((com.tencent.mm.udr.e0) bv4.n0.c(com.tencent.mm.udr.e0.class))).ma(u(), w());
            if (wxUdrResourceMa != null) {
                int i16 = wxUdrResourceMa.version;
                a aVarK = k();
                j16 = aVarK != null ? aVarK.f295315d : -1L;
                if (v9.f182561c) {
                    com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H("MagicBootsPkgVersion");
                    String lowerCase = m().toLowerCase(Locale.ROOT);
                    kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
                    long jP = r4VarH.p(lowerCase, j16);
                    if (j16 != jP) {
                        m2.j("MircoMsg.MBBootsPkgManagementBase", "change asset version from " + j16 + " to settledVersion:" + jP, null);
                        j16 = jP;
                    }
                } else {
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
                if (i16 > j16) {
                    m2.j("MircoMsg.MBBootsPkgManagementBase", "use udr pkg,instance:" + str + ",udrPkgVersion:" + i16 + ",basePkgVersion:" + j16, null);
                    return new i(this, wxUdrResourceMa);
                }
            }
            m2.j("MircoMsg.MBBootsPkgManagementBase", "udr pkg not exist,instance:" + str, null);
        } else if (i() && !z()) {
            m2.j("MircoMsg.MBBootsPkgManagementBase", "try use boots pkg, instance:" + str, null);
            WxaMagicPkgInfo wxaMagicPkgInfoMa = ((t6) ((j4) bv4.n0.c(j4.class))).ma(m());
            if (wxaMagicPkgInfoMa == null) {
                return r();
            }
            long jU = x8.U(wxaMagicPkgInfoMa.f139153o, -1L);
            a aVarK2 = k();
            j16 = aVarK2 != null ? aVarK2.f295313b : -1L;
            if (v9.f182561c) {
                com.tencent.mm.sdk.platformtools.r4 r4VarH2 = com.tencent.mm.sdk.platformtools.r4.H("MagicBootsPkgVersion");
                String lowerCase2 = m().toLowerCase(Locale.ROOT);
                kotlin.jvm.internal.o.f(lowerCase2, "toLowerCase(...)");
                long jP2 = r4VarH2.p(lowerCase2, j16);
                if (j16 != jP2) {
                    m2.j("MircoMsg.MBBootsPkgManagementBase", "change asset version from " + j16 + " to settledVersion:" + jP2, null);
                    j16 = jP2;
                }
            } else {
                String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            }
            if (jU <= j16) {
                return r();
            }
            m2.j("MircoMsg.MBBootsPkgManagementBase", "use boots pkg,instance:" + str + ",bootsPkgVersion:" + jU + ",basePkgVersion:" + j16, null);
            return new h(this, wxaMagicPkgInfoMa);
        }
        return r();
    }

    public final boolean z() {
        c cVarN = n();
        if (cVarN == null) {
            return false;
        }
        b bVar = b.f295317e;
        b bVar2 = cVarN.f295322b;
        if (bVar2 != bVar) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (!vs4.c.a()) {
                return false;
            }
        }
        return bVar2 != b.f295318f && w6.k(q(cVarN));
    }
}
