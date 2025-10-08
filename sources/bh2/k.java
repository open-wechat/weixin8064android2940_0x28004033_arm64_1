package bh2;

import bv4.n0;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import dz0.w6;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import pp2.z8;
import rg0.j1;
import wq4.ac2;
import wq4.li1;
import wq4.nk2;
import wq4.yb2;

/* loaded from: classes9.dex */
public final class k {

    /* renamed from: e, reason: collision with root package name */
    public static long f15924e;

    /* renamed from: f, reason: collision with root package name */
    public static li1 f15925f;

    /* renamed from: g, reason: collision with root package name */
    public static com.tencent.mm.protobuf.g f15926g;

    /* renamed from: j, reason: collision with root package name */
    public static boolean f15929j;

    /* renamed from: k, reason: collision with root package name */
    public static q2 f15930k;

    /* renamed from: l, reason: collision with root package name */
    public static int f15931l;

    /* renamed from: m, reason: collision with root package name */
    public static int f15932m;

    /* renamed from: n, reason: collision with root package name */
    public static int f15933n;

    /* renamed from: o, reason: collision with root package name */
    public static boolean f15934o;

    /* renamed from: a, reason: collision with root package name */
    public static final k f15920a = new k();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f15921b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f15922c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public static final HashMap f15923d = new HashMap();

    /* renamed from: h, reason: collision with root package name */
    public static String f15927h = "";

    /* renamed from: i, reason: collision with root package name */
    public static String f15928i = "";

    public static final void a(k kVar, fc5.e eVar) {
        z8 z8VarKe;
        ra raVarI0;
        kVar.getClass();
        if (eVar == fc5.e.f227801h || (raVarI0 = (z8VarKe = ((w6) n0.c(w6.class)).ke()).I0("FinderLiveEntrance")) == null || raVarI0.P0("FinderLiveEntrance") == null || raVarI0.field_ctrInfo.f404135e != 16) {
            return;
        }
        z8VarKe.a0(raVarI0);
    }

    public final void b(String source) {
        o.g(source, "source");
        StringBuilder sb6 = new StringBuilder("clearNewEntranceCache: source=");
        sb6.append(source);
        sb6.append(", curPreloadJob=");
        sb6.append(f15930k);
        sb6.append(", isActive=");
        q2 q2Var = f15930k;
        sb6.append(q2Var != null ? Boolean.valueOf(q2Var.a()) : null);
        m2.j("NewSquarePreloadUtil", sb6.toString(), null);
        q2 q2Var2 = f15930k;
        if (q2Var2 != null) {
            o2.a(q2Var2, null, 1, null);
        }
        f15930k = null;
        zg2.h hVar = zg2.j.f444679l;
        jq1.b bVar = jq1.c.f282100b;
        jq1.d dVarA = bVar.a().a(hVar.a("default"));
        zg2.j jVar = dVarA instanceof zg2.j ? (zg2.j) dVarA : null;
        StringBuilder sb7 = new StringBuilder("clearNewEntranceCache: source=");
        sb7.append(source);
        sb7.append(", cache=");
        sb7.append(jVar);
        sb7.append(" data=");
        sb7.append(jVar != null ? (com.tencent.mm.modelbase.f) jVar.f282108b : null);
        m2.j("NewSquarePreloadUtil", sb7.toString(), null);
        if ((jVar != null ? (com.tencent.mm.modelbase.f) jVar.f282108b : null) != null) {
            jq1.d dVarA2 = bVar.a().a(hVar.a("default"));
            zg2.j jVar2 = dVarA2 instanceof zg2.j ? (zg2.j) dVarA2 : null;
            if (jVar2 != null) {
                jVar2.g();
            }
        }
        rg2.b.f345652a.d(hVar.a("default"), 0);
    }

    public final com.tencent.mm.protobuf.g c() {
        if (f15926g == null) {
            String strV = j1.u().d().v(y2.USERINFO_FINDER_NEARBY_MORE_LIVE_OBJECTS_BUFFER_STRING, "");
            o.d(strV);
            if (strV.length() == 0) {
                return null;
            }
            byte[] bArrH = x8.h(strV);
            f15926g = new com.tencent.mm.protobuf.g(bArrH, 0, bArrH.length);
        }
        return f15926g;
    }

    public final li1 d() {
        if (f15925f == null) {
            String strV = j1.u().d().v(y2.USERINFO_FINDER_NEARBY_NO_REDDOT_PRELOAD_CONFIG_STRING, "");
            o.d(strV);
            if (strV.length() == 0) {
                return null;
            }
            try {
                li1 li1Var = new li1();
                li1Var.parseFrom(x8.h(strV));
                f15925f = li1Var;
            } catch (Exception e16) {
                m2.n("NewSquarePreloadUtil", e16, "get noRedDotPreloadConfig", new Object[0]);
            }
        }
        return f15925f;
    }

    public final String e(ra raVar) {
        nk2 nk2Var = raVar != null ? raVar.N : null;
        String str = raVar != null ? raVar.field_tipsId : null;
        if (str != null) {
            return str;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(nk2Var != null ? nk2Var.getString(0) : null);
        sb6.append('_');
        sb6.append(nk2Var != null ? Long.valueOf(nk2Var.getLong(3)) : null);
        return sb6.toString();
    }

    public final String f(li1 li1Var) {
        o.g(li1Var, "<this>");
        return "refresh_preload_config: " + li1Var.getBoolean(0) + ", preload_control_flag: " + li1Var.getLong(1) + ", preload_feed_effective_time: " + li1Var.getInteger(2) + ", preload_config_effective_unix_time: " + li1Var.getLong(3) + ", preload_freq_limit_retry_delay_time: " + li1Var.getInteger(4) + ", request_preload_buff: " + li1Var.getByteString(5) + " preload_feed_refresh_time=" + li1Var.getInteger(10);
    }

    public final void g(String source, li1 config) {
        o.g(source, "source");
        o.g(config, "config");
        m2.j("NewSquarePreloadUtil", "updateNoRedDotPreloadConfig: source=" + source + ", switch=" + config.getInteger(7), null);
        if (config.getInteger(7) == 0) {
            return;
        }
        f15925f = config;
        j1.u().d().x(y2.USERINFO_FINDER_NEARBY_NO_REDDOT_PRELOAD_CONFIG_STRING, x8.l(config.toByteArray()));
    }

    public final void h(String source, ac2 resp) {
        o.g(source, "source");
        o.g(resp, "resp");
        m2.j("NewSquarePreloadUtil", "updatePreloadControlConfig: source=".concat(source), null);
        li1 li1Var = (li1) resp.getCustom(18);
        k kVar = f15920a;
        if (li1Var != null) {
            yb2 yb2Var = (yb2) resp.getCustom(16);
            if (yb2Var != null) {
                li1Var.set(8, Integer.valueOf(yb2Var.getInteger(11)));
            }
            kVar.g(source, li1Var);
        }
        yb2 yb2Var2 = (yb2) resp.getCustom(16);
        if (yb2Var2 != null) {
            if (yb2Var2.getInteger(13) == 1 || yb2Var2.getInteger(12) == 1) {
                m2.j("NewSquarePreloadUtil", "update preload config, disable red dot preload", null);
                Iterator it = f15921b.entrySet().iterator();
                while (it.hasNext()) {
                    li1 li1Var2 = (li1) ((Map.Entry) it.next()).getValue();
                    if (li1Var2 != null) {
                        li1Var2.set(1, 0L);
                    }
                }
            }
            if (yb2Var2.getInteger(13) == 1 || yb2Var2.getInteger(10) == 1) {
                m2.j("NewSquarePreloadUtil", "update preload config, disable no red dot preload", null);
                li1 li1VarD = kVar.d();
                if (li1VarD != null) {
                    li1VarD.set(7, 1);
                    kVar.g("disablePreload", li1VarD);
                    return;
                }
                return;
            }
            if (yb2Var2.getInteger(6) == 1) {
                li1 li1VarD2 = kVar.d();
                boolean z16 = false;
                if (li1VarD2 != null && li1VarD2.getInteger(7) == 5) {
                    z16 = true;
                }
                if (z16) {
                    m2.j("NewSquarePreloadUtil", "update preload config, disable no red dot client model preload", null);
                    li1 li1VarD3 = kVar.d();
                    if (li1VarD3 != null) {
                        li1VarD3.set(7, 1);
                        kVar.g("disableClientModel", li1VarD3);
                    }
                }
            }
        }
    }
}
