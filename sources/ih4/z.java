package ih4;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.appcache.w8;
import com.tencent.mm.plugin.appbrand.service.h5;
import com.tencent.mm.plugin.appbrand.service.i5;
import com.tencent.mm.plugin.appbrand.service.m5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import rd5.t0;
import wq4.pz4;
import wq4.vq;

/* loaded from: classes6.dex */
public final class z {

    /* renamed from: a */
    public static final z f270130a = new z();

    /* renamed from: b */
    public static final String f270131b = vj0.b.e() + "/WebCanvasPkg";

    /* renamed from: c */
    public static final String f270132c = vj0.b.e() + "/WebPrefetcherPkg";

    /* renamed from: d */
    public static final CopyOnWriteArraySet f270133d = new CopyOnWriteArraySet();

    /* renamed from: e */
    public static final oh5.g f270134e = oh5.h.a(t.f270124d);

    /* renamed from: f */
    public static final oh5.g f270135f = oh5.h.a(r.f270122d);

    /* renamed from: g */
    public static final oh5.g f270136g = oh5.h.a(u.f270125d);

    /* renamed from: h */
    public static final oh5.g f270137h;

    /* renamed from: i */
    public static final oh5.g f270138i;

    /* renamed from: j */
    public static final oh5.g f270139j;

    static {
        oh5.h.a(s.f270123d);
        f270137h = oh5.h.a(l.f270114d);
        f270138i = oh5.h.a(v.f270126d);
        f270139j = oh5.h.a(y.f270129d);
    }

    public static final void a(z zVar, r6 r6Var, String appId, long j16) {
        r6[] r6VarArrE;
        zVar.getClass();
        if (r6Var.m()) {
            i5 i5Var = (i5) n0.c(i5.class);
            if (i5Var != null) {
                kotlin.jvm.internal.o.g(appId, "appId");
                vq vqVarG = zVar.g(appId);
                i5Var.ve(appId, vqVarG != null ? vqVarG.f412732f : 0);
            }
            r4 r4VarF = zVar.f();
            kotlin.jvm.internal.o.g(appId, "<this>");
            String strT = r4VarF.t("webcanvas_last_use_pkg_path_".concat(appId), "");
            long jP = zVar.f().p("webcanvas_last_use_pkg_time_".concat(appId), 0L);
            String strL = zVar.l(appId);
            if (r6Var.m() && r6Var.w() && (r6VarArrE = r6Var.E()) != null) {
                for (r6 r6Var2 : r6VarArrE) {
                    r6Var2.o();
                    r6Var2.getName();
                    if (!x8.D0(r6Var2.o(), strT) && !x8.D0(r6Var2.o(), strL)) {
                        r6Var2.l();
                        d(appId, r6Var2);
                        m2.j("MicroMsg.WebCanvasStorageLogic", "clearInvalidPkg appId=" + appId + ", path=" + r6Var2.o(), null);
                        ql3.f.INSTANCE.t(1454L, 120L, 1L);
                    } else if (f270130a.j().contains(appId) && jP != 0 && j16 - jP > 2592000000L) {
                        r6Var2.l();
                        d(appId, r6Var2);
                        m2.j("MicroMsg.WebCanvasStorageLogic", "clearInvalidPkg on timeout appId=" + appId + ", path=" + r6Var2.o() + '}', null);
                        ql3.f.INSTANCE.t(1454L, 121L, 1L);
                    }
                }
            }
        }
    }

    public static final void d(String str, r6 r6Var) {
        CopyOnWriteArraySet copyOnWriteArraySet = f270133d;
        synchronized (copyOnWriteArraySet) {
            Iterator it = copyOnWriteArraySet.iterator();
            while (it.hasNext()) {
                ((ll1.a) ((j) it.next())).getClass();
                StringBuilder sb6 = new StringBuilder("onPkgClear appId: ");
                sb6.append(str);
                sb6.append(", pkgFile: ");
                sb6.append(r6Var != null ? r6Var.o() : null);
                m2.j("MicroMsg.WebPrefetcherPkgManager", sb6.toString(), null);
            }
        }
    }

    public static final String i(String str) {
        if (str == null) {
            return "";
        }
        z zVar = f270130a;
        String strH = zVar.k() == 1 ? zVar.h(str, 2) : zVar.l(str);
        return strH == null ? "" : strH;
    }

    public final synchronized void b(String appId) {
        kotlin.jvm.internal.o.g(appId, "appId");
        if ((appId.length() > 0) && !j().contains(appId)) {
            j().add(appId);
            i5 i5Var = (i5) n0.c(i5.class);
            if (i5Var != null) {
                i5Var.ve(appId, 0);
            }
            m();
        }
    }

    public final void c(boolean z16) {
        long jP = f().p("webcanvas_last_clear_pkg_time", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jAbs = Math.abs(jCurrentTimeMillis - jP);
        if (z16 || jAbs >= 86400000) {
            f().y("webcanvas_last_clear_pkg_time", jCurrentTimeMillis);
            ((t0) t0.f344539d).j(o.f270117d, 20000L);
        }
    }

    public final Object e(lh4.a aVar, String str, String str2, int i16, Continuation continuation) {
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        z zVar = f270130a;
        long jLongValue = ((Number) ((oh5.n) f270139j).getValue()).longValue();
        zVar.b(str);
        if (zVar.k() == 1) {
            ((h5) n0.c(h5.class)).R6("wx97b7aebac2183fd2", 2, new m("wx97b7aebac2183fd2"), new n("wx97b7aebac2183fd2"));
            ((h5) n0.c(h5.class)).R6(str, 2, new m(str), new n(str));
        } else {
            zVar.o();
            zVar.p(str, jLongValue, 10);
        }
        if (w6.k(zVar.l(str))) {
            sj4.g.a(sj4.e.f356833e, sj4.f.f356840g, aVar.f298190a.f404521d, i16, aVar.f298193d, aVar.f298194e, "", "");
            Result.Companion companion = Result.INSTANCE;
            nVar.resumeWith(Result.m311constructorimpl(Boolean.TRUE));
        } else {
            m2.j("MicroMsg.WebCanvasStorageLogic", "fetchBizPrefetchPkg pkg not exist, wait for download complete. appId=".concat(str), null);
            sj4.g.a(sj4.e.f356835g, sj4.f.f356840g, aVar.f298190a.f404521d, i16, aVar.f298193d, aVar.f298194e, "", "");
            ((h5) n0.c(h5.class)).R6(str, zVar.k() != 1 ? 0 : 2, new p(str, nVar), new q(str, nVar));
        }
        Object objA = nVar.a();
        uh5.a aVar2 = uh5.a.f373049d;
        return objA;
    }

    public final r4 f() {
        return (r4) ((oh5.n) f270135f).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final wq4.vq g(java.lang.String r4) {
        /*
            r3 = this;
            java.lang.String r0 = "appId"
            kotlin.jvm.internal.o.g(r4, r0)
            com.tencent.mm.sdk.platformtools.r4 r0 = r3.f()
            java.lang.String r1 = "<get-mmkv>(...)"
            kotlin.jvm.internal.o.f(r0, r1)
            java.lang.String r1 = "webcanvas_pkg_info_"
            java.lang.String r4 = r1.concat(r4)
            boolean r1 = r0.f(r4)
            if (r1 == 0) goto L45
            byte[] r4 = r0.j(r4)
            if (r4 == 0) goto L45
            int r0 = r4.length
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L28
            r0 = r1
            goto L29
        L28:
            r0 = r2
        L29:
            r0 = r0 ^ r1
            if (r0 == 0) goto L45
            java.lang.Class<wq4.vq> r0 = wq4.vq.class
            java.lang.Object r0 = r0.newInstance()     // Catch: java.lang.Exception -> L3b
            r1 = r0
            com.tencent.mm.protobuf.f r1 = (com.tencent.mm.protobuf.f) r1     // Catch: java.lang.Exception -> L3b
            r1.parseFrom(r4)     // Catch: java.lang.Exception -> L3b
            com.tencent.mm.protobuf.f r0 = (com.tencent.mm.protobuf.f) r0     // Catch: java.lang.Exception -> L3b
            goto L46
        L3b:
            r4 = move-exception
            java.lang.Object[] r0 = new java.lang.Object[r2]
            java.lang.String r1 = "MultiProcessMMKV.decodeProtoBuffer"
            java.lang.String r2 = "decode ProtoBuffer"
            com.tencent.mm.sdk.platformtools.m2.n(r1, r4, r2, r0)
        L45:
            r0 = 0
        L46:
            wq4.vq r0 = (wq4.vq) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ih4.z.g(java.lang.String):wq4.vq");
    }

    public final String h(String appId, int i16) {
        kotlin.jvm.internal.o.g(appId, "appId");
        try {
            w8 w8VarL5 = ((i5) n0.c(i5.class)).L5(appId, i16, 0);
            StringBuilder sb6 = new StringBuilder("getPreviewPkgPath appId=");
            sb6.append(appId);
            sb6.append(", pkgType=");
            sb6.append(i16);
            sb6.append(", md5=");
            sb6.append(w8VarL5 != null ? w8VarL5.field_versionMd5 : null);
            sb6.append(" download version= ");
            sb6.append(w8VarL5 != null ? Integer.valueOf(w8VarL5.field_version) : null);
            sb6.append(" path=");
            sb6.append(w8VarL5 != null ? w8VarL5.field_pkgPath : null);
            m2.j("MicroMsg.WebCanvasStorageLogic", sb6.toString(), null);
            if (w8VarL5 != null) {
                return w8VarL5.field_pkgPath;
            }
            return null;
        } catch (Exception e16) {
            m2.s("MicroMsg.WebCanvasStorageLogic", "getPreviewPkgPath ex " + e16.getMessage(), null);
            return null;
        }
    }

    public final LinkedList j() {
        return (LinkedList) ((oh5.n) f270134e).getValue();
    }

    public final int k() {
        return ((Number) ((oh5.n) f270136g).getValue()).intValue();
    }

    public final String l(String appId) {
        kotlin.jvm.internal.o.g(appId, "appId");
        if (x8.K0(appId)) {
            return null;
        }
        vq vqVarG = g(appId);
        if (vqVarG == null) {
            m2.j("MicroMsg.WebCanvasStorageLogic", "geReleasePkgPath pkgInfo is null, appId: %s", appId);
            return null;
        }
        if (w6.k(vqVarG.f412731e)) {
            f().A("webcanvas_last_use_pkg_path_".concat(appId), new r6(vqVarG.f412731e).o());
            f().y("webcanvas_last_use_pkg_time_".concat(appId), System.currentTimeMillis());
            return vqVarG.f412731e;
        }
        String strH = h(appId, 0);
        if (!w6.k(strH)) {
            m2.j("MicroMsg.WebCanvasStorageLogic", "geReleasePkgPath pkgInfo " + vqVarG.f412731e + " not exist", null);
            return null;
        }
        ql3.f.INSTANCE.t(1454L, 123L, 1L);
        m2.j("MicroMsg.WebCanvasStorageLogic", "geReleasePkgPath use wxa appId=" + appId + ", md5=" + vqVarG.f412734h + " download version= " + vqVarG.f412732f + " path=" + strH, null);
        return strH;
    }

    public final synchronized void m() {
        try {
            r4 r4VarF = f();
            pz4 pz4Var = new pz4();
            pz4Var.f407836d = f270130a.j();
            r4VarF.D("KPrefetcherBizAppIds", pz4Var.toByteArray());
        } catch (Exception e16) {
            m2.e("MicroMsg.WebCanvasStorageLogic", "saveBizAppIds ex " + e16.getMessage(), null);
        }
    }

    public final void n(String appId, vq pkg) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(pkg, "pkg");
        f().D("webcanvas_pkg_info_".concat(appId), pkg.toByteArray());
    }

    public final void o() {
        if (p("wx97b7aebac2183fd2", ((Number) ((oh5.n) f270138i).getValue()).longValue(), 6)) {
            ql3.f.INSTANCE.t(1454L, 54L, 1L);
        }
    }

    public final boolean p(String str, long j16, int i16) {
        r4 r4VarF = f();
        kotlin.jvm.internal.o.g(str, "<this>");
        long j17 = r4VarF.getLong(str.concat("-lastDownLoawnTime"), 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jAbs = Math.abs(jCurrentTimeMillis - j17);
        if ((k() == 0 && jAbs < j16) || (k() != 0 && jAbs < 10000)) {
            k();
            return false;
        }
        f().y(str.concat("-lastDownLoawnTime"), jCurrentTimeMillis);
        if (((List) ((oh5.n) f270137h).getValue()).contains(str)) {
            ((h5) n0.c(h5.class)).R6(str, 0, new w(str), new x(str));
            return true;
        }
        ((m5) n0.c(m5.class)).M7(null, str, i16);
        return true;
    }
}
