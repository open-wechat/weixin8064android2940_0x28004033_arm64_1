package fl1;

import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.a2;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.webview.core.r1;
import com.tencent.mm.plugin.webview.core.s1;
import com.tencent.mm.sdk.platformtools.b4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.y3;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.xweb.y0;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ph5.b1;
import ph5.n0;
import sj1.c0;
import sj1.e0;
import wq4.kx6;
import yy0.j1;

/* loaded from: classes6.dex */
public final class o {

    /* renamed from: a */
    public final String f231277a;

    /* renamed from: b */
    public final String f231278b;

    /* renamed from: c */
    public final lh4.b f231279c;

    /* renamed from: d */
    public final y3 f231280d;

    /* renamed from: e */
    public final String f231281e;

    /* renamed from: f */
    public final String f231282f;

    /* renamed from: g */
    public final Boolean f231283g;

    /* renamed from: h */
    public final lh4.a f231284h;

    /* renamed from: i */
    public final boolean f231285i;

    /* renamed from: j */
    public final String f231286j;

    /* renamed from: k */
    public final String f231287k;

    /* renamed from: l */
    public final oh5.g f231288l;

    /* renamed from: m */
    public final oh5.g f231289m;

    /* renamed from: n */
    public final oh5.g f231290n;

    /* renamed from: o */
    public final oh5.g f231291o;

    /* renamed from: p */
    public final oh5.g f231292p;

    /* renamed from: q */
    public final oh5.g f231293q;

    /* renamed from: r */
    public final oh5.g f231294r;

    /* renamed from: s */
    public final oh5.g f231295s;

    /* renamed from: t */
    public final oh5.g f231296t;

    /* renamed from: u */
    public final oh5.g f231297u;

    /* renamed from: v */
    public final oh5.g f231298v;

    /* renamed from: w */
    public final oh5.g f231299w;

    /* renamed from: x */
    public final oh5.g f231300x;

    public o(String url, String webId, lh4.b bVar, y3 headerSlot, String str, String str2, Boolean bool, lh4.a aVar, boolean z16, String str3, String str4, int i16, kotlin.jvm.internal.i iVar) {
        str = (i16 & 16) != 0 ? null : str;
        str2 = (i16 & 32) != 0 ? null : str2;
        bool = (i16 & 64) != 0 ? Boolean.FALSE : bool;
        aVar = (i16 & 128) != 0 ? null : aVar;
        z16 = (i16 & 256) != 0 ? false : z16;
        str3 = (i16 & 512) != 0 ? null : str3;
        str4 = (i16 & 1024) != 0 ? null : str4;
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(webId, "webId");
        kotlin.jvm.internal.o.g(headerSlot, "headerSlot");
        this.f231277a = url;
        this.f231278b = webId;
        this.f231279c = bVar;
        this.f231280d = headerSlot;
        this.f231281e = str;
        this.f231282f = str2;
        this.f231283g = bool;
        this.f231284h = aVar;
        this.f231285i = z16;
        this.f231286j = str3;
        this.f231287k = str4;
        this.f231288l = oh5.h.a(new j(this));
        this.f231289m = oh5.h.a(new c(this));
        this.f231290n = oh5.h.a(new b(this));
        this.f231291o = oh5.h.a(new g(this));
        this.f231292p = oh5.h.a(new f(this));
        this.f231293q = oh5.h.a(new d(this));
        this.f231294r = oh5.h.a(new n(this));
        this.f231295s = oh5.h.a(new m(this));
        this.f231296t = oh5.h.a(new i(this));
        this.f231297u = oh5.h.a(new k(this));
        this.f231298v = oh5.h.a(new e(this));
        this.f231299w = oh5.h.a(new l(this));
        this.f231300x = oh5.h.a(new h(this));
    }

    public static final kx6 a(o oVar) {
        return (kx6) ((oh5.n) oVar.f231288l).getValue();
    }

    public final c0 b() {
        String string;
        String str;
        lh4.b bVar = this.f231279c;
        if (bVar == null) {
            return null;
        }
        int size = l().size();
        boolean zM = bVar.M(d());
        if (size == 0 || !zM) {
            m2.e("MicroMsg.PrefetchTarget", "createResponse fail headerSize:" + size + ", containsFile:" + zM, null);
            return null;
        }
        List list = (List) l().get("x-cos-meta-md5");
        String str2 = list != null ? (String) n0.X(list) : null;
        if (x8.K0(str2)) {
            m2.j("MicroMsg.PrefetchTarget", "md5 check header md5 null, not check", null);
        } else {
            String strA = rj.k.a(bVar.O(d()));
            d();
            if (!kotlin.jvm.internal.o.b(str2, strA)) {
                m2.j("MicroMsg.PrefetchTarget", "md5 check fail header md5:" + str2 + ", file md5:" + strA + ", url:" + this.f231277a + ", bizId:" + d(), null);
                oh5.g gVar = vj4.s.f383556a;
                g0.INSTANCE.B(1281L, 15L, 1L);
                bVar.O(d()).l();
                return null;
            }
        }
        c0 c0Var = new c0();
        c0Var.f356761a = (String) ((oh5.n) this.f231291o).getValue();
        c0Var.f356763c = this.f231278b;
        c0Var.f356762b = d();
        c0Var.f356766f = t().f88823d;
        c0Var.f356765e = u();
        c0Var.f356764d = e();
        c0Var.f356768h = s();
        c0Var.f356769i = j();
        c0Var.f356770j = (String) ((oh5.n) this.f231290n).getValue();
        c0Var.f356771k = (com.tencent.mm.protobuf.g) ((oh5.n) this.f231296t).getValue();
        c0Var.f356772l = p();
        c0Var.f356774n = j1.b((com.tencent.mm.protobuf.g) ((oh5.n) this.f231298v).getValue());
        HashMap mapL = l();
        mapL.remove("content-length");
        mapL.remove("keep-alive");
        mapL.remove("upgrade");
        mapL.remove("cookie2");
        mapL.remove("trailer");
        mapL.remove("te");
        mapL.remove("host");
        mapL.remove("set-cookie");
        mapL.remove("transfer-encoding");
        String bizId = c0Var.f356762b;
        kotlin.jvm.internal.o.f(bizId, "bizId");
        r6 r6VarO = bVar.O(bizId);
        m2.j("MicroMsg.PrefetchTarget", "createResponse webId: %s, bizId: %s, fileSize: %s", c0Var.f356763c, c0Var.f356762b, Long.valueOf(r6VarO.z()));
        e0 e0Var = new e0();
        List list2 = (List) l().get("content-type");
        if (list2 == null || (str = (String) n0.V(list2)) == null || (string = wk5.n0.q0(wk5.n0.m0(str, ";", str)).toString()) == null) {
            string = "text/html";
        }
        String str3 = string;
        HashMap mapL2 = l();
        LinkedHashMap linkedHashMap = new LinkedHashMap(b1.c(mapL2.size()));
        for (Map.Entry entry : mapL2.entrySet()) {
            Object key = entry.getKey();
            linkedHashMap.put(key, (String) n0.V((List) entry.getValue()));
        }
        e0Var.f356779a = new y0(str3, rv.f32703b, 200, "OK", linkedHashMap, w6.D(r6VarO));
        c0Var.f356767g = e0Var;
        return c0Var;
    }

    public final String c() {
        String str;
        List list = (List) l().get("x-wx-prefetch-pkg-base-ver");
        return (list == null || (str = (String) n0.X(list)) == null) ? "" : str;
    }

    public final String d() {
        return (String) ((oh5.n) this.f231289m).getValue();
    }

    public final int e() {
        return ((Number) ((oh5.n) this.f231293q).getValue()).intValue();
    }

    public final long f() {
        String str;
        List list = (List) l().get("x-wx-client-cache-time");
        if (list == null || (str = (String) n0.V(list)) == null) {
            return -1L;
        }
        return Long.parseLong(str);
    }

    public final long g() {
        String str;
        List list = (List) l().get("x-wx-client-check-update-time");
        long j16 = (list == null || (str = (String) n0.V(list)) == null) ? -1L : Long.parseLong(str);
        return j16 > 0 ? Math.max(j16, 60L) : j16;
    }

    public final long h() {
        String str;
        List list = (List) l().get("x-wx-check-update-time-interval");
        if (list == null || (str = (String) n0.V(list)) == null) {
            return -1L;
        }
        return Long.parseLong(str);
    }

    public final String i() {
        String str;
        List list = (List) l().get("etag");
        return (list == null || (str = (String) n0.V(list)) == null) ? "" : str;
    }

    public final int j() {
        return ((Number) ((oh5.n) this.f231292p).getValue()).intValue();
    }

    public final String k() {
        String str;
        String string;
        if (com.tencent.mm.plugin.brandservice.webprefetcher.debug.b.a()) {
            String str2 = (String) n0.X(wk5.n0.b0((!r1.f171936a.a() || (string = s1.a().getString("debugPatchInfo", "")) == null) ? "" : string, new String[]{","}, false, 0, 6, null));
            if (str2 == null) {
                str2 = "";
            }
            if (str2.length() > 0) {
                return str2;
            }
        }
        List list = (List) l().get("x-wx-prefetch-pkg-url");
        return (list == null || (str = (String) n0.V(list)) == null) ? "" : str;
    }

    public final HashMap l() {
        return (HashMap) ((oh5.n) this.f231300x).getValue();
    }

    public final String m() {
        String str;
        List list = (List) l().get(oa.b.LOCATION);
        return (list == null || (str = (String) n0.V(list)) == null) ? "" : str;
    }

    public final int n() {
        String str;
        String str2;
        List list = (List) l().get("x-wx-max-cache");
        if (list != null && (str2 = (String) n0.V(list)) != null) {
            return Integer.parseInt(str2);
        }
        List list2 = (List) l().get("max-age");
        if (list2 == null || (str = (String) n0.V(list2)) == null) {
            return 600;
        }
        return Integer.parseInt(str);
    }

    public final boolean o() {
        if (h() < 0 || g() < 0) {
            return false;
        }
        return b4.b(g(), h());
    }

    public final String p() {
        return (String) ((oh5.n) this.f231297u).getValue();
    }

    public final String q() {
        String str;
        String string;
        if (com.tencent.mm.plugin.brandservice.webprefetcher.debug.b.a()) {
            String str2 = (String) n0.i0(wk5.n0.b0((!r1.f171936a.a() || (string = s1.a().getString("debugPatchInfo", "")) == null) ? "" : string, new String[]{","}, false, 0, 6, null));
            if (str2 == null) {
                str2 = "";
            }
            if (str2.length() > 0) {
                return str2;
            }
        }
        List list = (List) l().get("x-wx-prefetch-pkg-ver");
        return (list == null || (str = (String) n0.V(list)) == null) ? "" : str;
    }

    /* JADX WARN: Removed duplicated region for block: B:166:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final sj1.c0 r() {
        /*
            Method dump skipped, instructions count: 1256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fl1.o.r():sj1.c0");
    }

    public final int s() {
        return ((Number) ((oh5.n) this.f231294r).getValue()).intValue();
    }

    public final a2 t() {
        String str;
        List list = (List) l().get("x-wx-client-prefetch-type");
        if (list != null && (str = (String) n0.V(list)) != null) {
            String upperCase = str.toUpperCase();
            kotlin.jvm.internal.o.f(upperCase, "toUpperCase(...)");
            a2 a2VarValueOf = a2.valueOf(upperCase);
            if (a2VarValueOf != null) {
                return a2VarValueOf;
            }
        }
        return a2.f88818g;
    }

    public final long u() {
        String str;
        List list = (List) l().get("x-wx-version");
        if (list == null || (str = (String) n0.V(list)) == null) {
            return -1L;
        }
        return Long.parseLong(str);
    }

    public final String v() {
        String str;
        List list = (List) l().get("x-wx-etag");
        return (list == null || (str = (String) n0.V(list)) == null) ? "" : str;
    }

    public final boolean w() {
        lh4.b bVar;
        List list = (List) l().get("status");
        String str = list != null ? (String) n0.X(list) : null;
        if (str == null) {
            return false;
        }
        switch (str.hashCode()) {
            case 49586:
                if (str.equals("200") && (bVar = this.f231279c) != null) {
                    return bVar.M(d());
                }
                return false;
            case 50548:
                if (!str.equals("301")) {
                    return false;
                }
                break;
            case 50549:
                if (!str.equals("302")) {
                    return false;
                }
                break;
            default:
                return false;
        }
        return !wk5.n0.K(m());
    }

    public final boolean x() {
        return f() > 0 && n() > 0 && b4.a(f(), n());
    }

    public final boolean y() {
        List list = (List) l().get("status");
        String str = list != null ? (String) n0.V(list) : null;
        if (kotlin.jvm.internal.o.b(str, "301")) {
            return true;
        }
        return kotlin.jvm.internal.o.b(str, "302");
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x012a A[PHI: r6
  0x012a: PHI (r6v7 java.lang.String) = (r6v2 java.lang.String), (r6v8 java.lang.String), (r6v9 java.lang.String) binds: [B:66:0x00d5, B:63:0x00cc, B:60:0x00c2] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void z(com.tencent.mm.plugin.brandservice.ui.timeline.preload.a2 r9, java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fl1.o.z(com.tencent.mm.plugin.brandservice.ui.timeline.preload.a2, java.lang.String):void");
    }
}
