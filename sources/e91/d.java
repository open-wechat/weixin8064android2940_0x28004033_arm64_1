package e91;

import android.text.TextUtils;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.autogen.mmdata.rpt.WeAppQualitySystemLaunchCGIStruct;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.appcache.p5;
import com.tencent.mm.plugin.appbrand.appcache.q5;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchFromNotifyReferrer;
import com.tencent.mm.plugin.appbrand.launching.g9;
import com.tencent.mm.plugin.appbrand.launching.x;
import com.tencent.mm.plugin.appbrand.launching.z6;
import com.tencent.mm.plugin.appbrand.report.n2;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySession;
import com.tencent.mm.plugin.appbrand.report.quality.s;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import fl.o0;
import h21.q3;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import rg0.j1;
import vn.v1;
import wq4.b17;
import wq4.c27;
import wq4.k27;
import wq4.kv3;
import wq4.lv3;
import wq4.q37;
import wq4.u20;
import wq4.wz6;
import wq4.y17;

/* loaded from: classes8.dex */
public class d extends com.tencent.mm.plugin.appbrand.networking.d {

    /* renamed from: z */
    public static final ConcurrentHashMap f219834z = new ConcurrentHashMap();

    /* renamed from: o */
    public final com.tencent.mm.modelbase.o f219835o;

    /* renamed from: p */
    public final String f219836p;

    /* renamed from: q */
    public volatile g9 f219837q;

    /* renamed from: s */
    public final String f219839s;

    /* renamed from: t */
    public z6 f219840t;

    /* renamed from: u */
    public final boolean f219841u;

    /* renamed from: w */
    public Runnable f219843w;

    /* renamed from: x */
    public final WeAppQualitySystemLaunchCGIStruct f219844x;

    /* renamed from: r */
    public volatile boolean f219838r = false;

    /* renamed from: v */
    public volatile boolean f219842v = false;

    /* renamed from: y */
    public int f219845y = -1;

    public d(String str, boolean z16, wz6 wz6Var, q37 q37Var, y17 y17Var, String str2, int i16, QualitySession qualitySession, String str3, AppBrandLaunchFromNotifyReferrer appBrandLaunchFromNotifyReferrer, String str4, u20 u20Var, int i17, boolean z17, String str5, boolean z18, boolean z19) {
        String str6 = str;
        String str7 = str3;
        this.f219841u = z18;
        this.f219836p = str2;
        WeAppQualitySystemLaunchCGIStruct weAppQualitySystemLaunchCGIStructB = s.b(qualitySession);
        this.f219844x = weAppQualitySystemLaunchCGIStructB;
        weAppQualitySystemLaunchCGIStructB.f59867n = z16 ? o0.sync : o0.async;
        weAppQualitySystemLaunchCGIStructB.f59868o = s.c();
        weAppQualitySystemLaunchCGIStructB.f59872s = weAppQualitySystemLaunchCGIStructB.b("NetworkTypeStr", n2.b(a3.f181960a), true);
        String str8 = qualitySession.f83042d;
        this.f219839s = str8;
        String str9 = z.f182616a;
        kv3 kv3Var = new kv3();
        kv3Var.f403481d = str6;
        kv3Var.f403482e = wz6Var;
        kv3Var.f403483f = z16 ? 1 : 2;
        kv3Var.f403486i = q37Var;
        kv3Var.f403487m = y17Var;
        kv3Var.f403491q = str7;
        kv3Var.f403490p = str8;
        kv3Var.f403499y = i17;
        kv3Var.f403500z = str5;
        kv3Var.B = z19;
        if (!x8.K0(str3)) {
            kv3Var.C = x.a(str3);
        } else if (!x8.K0(str)) {
            kv3Var.C = x.a(q3.e(str));
        }
        m2.j("MicroMsg.AppBrand.CgiLaunchWxaApp|func:1122", "appId:%s, userName:%s,is_first_launch:%b", str6, str7, Boolean.valueOf(kv3Var.C));
        b17 b17Var = new b17();
        b17Var.f395251d = i16;
        kv3Var.f403485h = b17Var;
        if (kv3Var.f403482e.f413872f == 1162 && appBrandLaunchFromNotifyReferrer != null) {
            k27 k27Var = new k27();
            k27Var.f402841d = appBrandLaunchFromNotifyReferrer.f72889g;
            kv3Var.f403494t = k27Var;
        }
        if (1173 == kv3Var.f403482e.f413872f) {
            if (x8.K0(str4)) {
                m2.s("MicroMsg.AppBrand.CgiLaunchWxaApp|func:1122", "<init>, openMaterialMimeType is empty", null);
            } else {
                c27 c27Var = new c27();
                c27Var.f396107d = str4;
                kv3Var.f403498x = c27Var;
            }
        }
        Objects.requireNonNull(u20Var);
        kv3Var.f403497w = u20Var;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 1122;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxaattr/launchwxaapp";
        lVar.f66574a = kv3Var;
        lVar.f66575b = new lv3();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f219835o = oVarA;
        k(oVarA);
        nh5.a.c(null, z19 && z19 == H());
        Object[] objArr = new Object[11];
        objArr[0] = Integer.valueOf(hashCode());
        objArr[1] = str7 == null ? "" : str7;
        objArr[2] = str6 == null ? "" : str6;
        objArr[3] = Boolean.valueOf(z16);
        objArr[4] = str2;
        objArr[5] = str8;
        objArr[6] = Integer.valueOf(i16);
        objArr[7] = ht0.a.a(u20Var);
        objArr[8] = Integer.valueOf(i17);
        objArr[9] = Boolean.valueOf(z17);
        objArr[10] = Boolean.valueOf(z19);
        m2.j("MicroMsg.AppBrand.CgiLaunchWxaApp|func:1122", "<init> cgiHash[%d], username[%s] appId[%s] sync[%b] sessionId[%s] instanceId[%s] libVersion[%d], source:%s, launchMode:%d, migrate:%b, fallback:%b", objArr);
    }

    public static void J(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        m2.j("MicroMsg.AppBrand.CgiLaunchWxaApp|func:1122", "saveMigrateAppId2SourceAppIdMapping, %s -> %s", str, str2);
        f219834z.put(str, str2);
    }

    public static void K(kv3 kv3Var) {
        b17 b17Var = kv3Var.f403485h;
        int i16 = b17Var.f395251d;
        if (i16 <= 0) {
            b17Var.f395251d = 0;
            return;
        }
        q5 q5Var = (q5) h9.Ma(q5.class);
        if (q5Var != null) {
            p5 p5Var = new p5();
            p5Var.field_key = "@LibraryAppId";
            p5Var.field_version = i16;
            if (q5Var.get(p5Var, "key", ProviderConstants.API_COLNAME_FEATURE_VERSION)) {
                b17 b17Var2 = kv3Var.f403485h;
                b17Var2.f395252e = (int) p5Var.field_updateTime;
                b17Var2.f395253f = p5Var.field_scene;
            }
        }
    }

    public static void L(kv3 kv3Var) {
        try {
            if (v1.f384943k.f384698a) {
                m2.j("MicroMsg.AppBrand.CgiLaunchWxaApp|func:1122", "SrvDeviceInfo isLimit benchmarkLevel", null);
                kv3Var.f403489o = -1;
            } else {
                int iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("ClientBenchmarkLevel", -1);
                kv3Var.f403489o = iB;
                if (iB == 0) {
                    m2.e("MicroMsg.AppBrand.CgiLaunchWxaApp|func:1122", "DynamicConfig performanceLevel 0 illegal", null);
                }
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.AppBrand.CgiLaunchWxaApp|func:1122", e16, "read performanceLevel", new Object[0]);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.networking.d
    public String A() {
        String str = E().f403490p;
        boolean z16 = x8.f182599a;
        return str == null ? "" : str;
    }

    @Override // com.tencent.mm.plugin.appbrand.networking.d
    public String B() {
        String str = E().f403491q;
        boolean z16 = x8.f182599a;
        return str == null ? "" : str;
    }

    public final String D() {
        return ((kv3) this.f219835o.f66620a.f66594a).f403481d;
    }

    public kv3 E() {
        return (kv3) this.f219835o.f66620a.f66594a;
    }

    public final lv3 F() {
        return (lv3) this.f219835o.f66621b.f66604a;
    }

    public final int G() {
        return ((kv3) this.f219835o.f66620a.f66594a).f403482e.f413870d;
    }

    public final boolean H() {
        return ((kv3) this.f219835o.f66620a.f66594a).f403482e.f413874h > 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:247:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0349  */
    @Override // com.tencent.mm.plugin.appbrand.networking.d
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void v(int r33, int r34, java.lang.String r35, wq4.lv3 r36, com.tencent.mm.modelbase.n1 r37) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 954
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e91.d.v(int, int, java.lang.String, wq4.lv3, com.tencent.mm.modelbase.n1):void");
    }

    @Override // com.tencent.mm.plugin.appbrand.networking.d, com.tencent.mm.modelbase.i
    public final synchronized ma5.g j() {
        ma5.g gVarA = new c().a((kv3) this.f219835o.f66620a.f66594a, this.f219838r, this);
        if (gVarA != null) {
            return gVarA;
        }
        he.c cVarB = he.d.f260741a.b(this.f219839s, false);
        if (cVarB != null) {
            he.b bVar = (he.b) cVarB.f260739a.get(0);
            i91.h hVar = null;
            if (bVar == null) {
                bVar = null;
            }
            if (bVar == null) {
                m2.s("MicroMsg.AppBrand.AppBrandParallelTaskCollection", "getLaunchTask: ret == null!", null);
            } else {
                hVar = (i91.h) bVar;
            }
            if (hVar != null) {
                com.tencent.mm.modelbase.f fVarA = hVar.a(100);
                if (fVarA != null && fVarA.f66523d != null && fVarA.f66520a == 0 && fVarA.f66521b == 0) {
                    hVar.f260737d = true;
                    m2.j("MicroMsg.AppBrand.CgiLaunchWxaApp|func:1122", "run() intercepted by preFetchLaunchTask, instanceId:%s", this.f219839s);
                    return ma5.h.b(new f(this, fVarA));
                }
                hVar.f260737d = false;
            }
        }
        K(E());
        L(E());
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f219845y = jc1.l.f(D(), "public:prepare", "\u5c0f\u7a0b\u5e8f\u76f8\u5173\u4fe1\u606f\u51c6\u5907");
        this.f219844x.f59864k = jCurrentTimeMillis;
        return super.j();
    }

    @Override // com.tencent.mm.plugin.appbrand.networking.d
    public final com.tencent.mm.modelbase.f q() {
        this.f219838r = true;
        return super.q();
    }

    @Override // com.tencent.mm.plugin.appbrand.networking.d
    public ma5.g r() {
        if (com.tencent.mm.plugin.appbrand.networking.a.a(D(), ((kv3) this.f219835o.f66620a.f66594a).f403491q)) {
            return null;
        }
        return ma5.h.b(new i(this));
    }

    @Override // com.tencent.mm.plugin.appbrand.networking.d
    public String w() {
        String str = E().f403481d;
        boolean z16 = x8.f182599a;
        return str == null ? "" : str;
    }

    @Override // com.tencent.mm.plugin.appbrand.networking.d
    public u20 z() {
        return E().f403497w;
    }
}
