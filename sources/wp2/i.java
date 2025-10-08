package wp2;

import bv4.n0;
import iw1.d0;
import iw1.e0;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlinx.coroutines.q2;
import ph5.z;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public static final i f394236a = new i();

    /* renamed from: b, reason: collision with root package name */
    public static final Set f394237b = z.y0(new String[]{"/cgi-bin/micromsg-bin/findernavlivestream", "/cgi-bin/micromsg-bin/finderlbslivestream", "/cgi-bin/micromsg-bin/finderlivestreamgetasyncloadinfo", "/cgi-bin/micromsg-bin/findergetliverelatedlist", "/cgi-bin/micromsg-bin/findercreateliveprepare", "/cgi-bin/micromsg-bin/findercreatelive", "/cgi-bin/micromsg-bin/finderjoinlive", "/cgi-bin/micromsg-bin/findergetlivemsg", "/cgi-bin/micromsg-bin/finderlivesyncextrainfo", "/cgi-bin/micromsg-bin/finderlivegetshopshelf", "/cgi-bin/micromsg-bin/findergetliverewardgiftlist", "/cgi-bin/micromsg-bin/finderlivereward", "/cgi-bin/micromsg-bin/finderpostlivemsg", "/cgi-bin/micromsg-bin/finderlikelive", "/cgi-bin/micromsg-bin/finderliveapplymicwithaudience", "/cgi-bin/micromsg-bin/finderliveacceptmicwithaudience", "/cgi-bin/micromsg-bin/finderliveclosemicwithaudience", "/cgi-bin/micromsg-bin/finderlivenewapplypk", "/cgi-bin/micromsg-bin/finderlivenewacceptpk", "/cgi-bin/micromsg-bin/finderlivenewclosepk", "/cgi-bin/micromsg-bin/finderlivenewapplybattle", "/cgi-bin/micromsg-bin/finderlivenewacceptbattle", "/cgi-bin/micromsg-bin/finderlivenewclosebattle", "/cgi-bin/micromsg-bin/getliveonlinememberbyid", "/cgi-bin/micromsg-bin/findergetlivesonglist", "/cgi-bin/micromsg-bin/finderlivektvgetsonglist", "/cgi-bin/micromsg-bin/finderlivektvgetsongplayinfo", "/cgi-bin/micromsg-bin/finderlivektvgetresource", "/cgi-bin/micromsg-bin/finderliveaudienceopfanclub"});

    /* renamed from: c, reason: collision with root package name */
    public static final long f394238c = 300000;

    /* renamed from: d, reason: collision with root package name */
    public static final HashMap f394239d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public static final HashMap f394240e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public static q2 f394241f;

    /* renamed from: g, reason: collision with root package name */
    public static final boolean f394242g;

    static {
        f394242g = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_finder_live_disable_cgi_count_monitor, 0) == 1;
    }

    public static final void a(i iVar, String str, String str2) {
        iVar.getClass();
        HashMap map = f394239d;
        Object map2 = map.get(str);
        if (map2 == null) {
            map2 = new HashMap();
            map.put(str, map2);
        }
        Map map3 = (Map) map2;
        Object obj = map3.get(str2);
        if (obj == null) {
            obj = 0;
            map3.put(str2, obj);
        }
        int iIntValue = ((Number) obj).intValue();
        HashMap map4 = (HashMap) map.get(str);
        if (map4 != null) {
        }
    }
}
