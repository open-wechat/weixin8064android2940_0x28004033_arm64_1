package g82;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import f12.s1;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import pp2.a7;
import vh0.r;
import wq4.b02;
import wq4.ps;
import wq4.rz3;
import xh0.t;
import xh0.w;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a */
    public static final b f236753a = new b();

    /* renamed from: b */
    public static final HashSet f236754b = new HashSet();

    public final String a(String defaultUrl, rz3 rz3Var) {
        o.g(defaultUrl, "defaultUrl");
        if (!f236754b.contains(defaultUrl) || rz3Var == null) {
            return defaultUrl;
        }
        HashMap map = new HashMap();
        LinkedList<ps> linkedList = rz3Var.f409431m;
        if (linkedList != null) {
            for (ps psVar : linkedList) {
                Integer numValueOf = Integer.valueOf(psVar.f407594f);
                String str = psVar.f407593e;
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                int i16 = psVar.f407598m;
                String str3 = psVar.f407599n;
                String str4 = psVar.f407601p;
                if (str4 != null) {
                    str2 = str4;
                }
                map.put(numValueOf, new r(str, i16, str3, str2));
            }
        }
        m2.j("FinderLivePlayerUtils", "cdn_quality_h265backcfg: " + rz3Var.f409439r + " cdnUrlMap: " + map, null);
        r rVar = (r) map.get(Integer.valueOf(rz3Var.f409439r));
        String str5 = rVar != null ? rVar.f381742a : null;
        return str5 == null ? defaultUrl : str5;
    }

    public final void b(String url) {
        o.g(url, "url");
        m2.j("FinderLivePlayerUtils", "mark hasH265Error = ".concat(url), null);
        f236754b.add(url);
    }

    public final void c(String source, w player, rz3 rz3Var, b02 b02Var) {
        o.g(source, "source");
        o.g(player, "player");
        t tVar = (t) player;
        boolean zMa = ((s1) ((a7) n0.c(a7.class))).ma(source, tVar.f423682n);
        boolean z16 = w4.i(a3.f181960a) == -1;
        m2.j("FinderLivePlayerUtils", "tryReplayLive: source=" + source + ", markIPInvalid=" + zMa + ", nonNetwork=" + z16, null);
        if (zMa) {
            ((s1) ((a7) n0.c(a7.class))).Ba(source);
            if (z16) {
                return;
            }
            w.s(player, false, false, false, 6, null);
            tVar.M(tVar.f423682n, 1, rz3Var, b02Var, true);
        }
    }
}
