package wh2;

import androidx.lifecycle.c1;
import com.tencent.mm.sdk.platformtools.m2;
import d05.u;
import dz0.w6;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.e1;
import kotlinx.coroutines.l;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.y0;
import wq4.br2;
import wq4.z81;

/* loaded from: classes9.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f392083a = new e();

    /* renamed from: b, reason: collision with root package name */
    public static final b f392084b;

    /* renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f392085c;

    static {
        c1 c1VarA = u.f207372a.e(w6.class).a(b.class);
        o.f(c1VarA, "get(...)");
        f392084b = (b) c1VarA;
        f392085c = new ConcurrentHashMap();
    }

    public final void a(ug2.c cardInfo) {
        o.g(cardInfo, "cardInfo");
        z81 z81Var = cardInfo.f372832d;
        br2 br2Var = z81Var.A;
        boolean z16 = br2Var != null && br2Var.f395871d;
        b bVar = f392084b;
        boolean z17 = bVar.f392074h > 0;
        String str = z81Var.f415830o;
        m2.j("LiveThemePreloadUtil", "checkPreloadAggregationCard: themeId=" + str + ", isCardEnablePreload=" + z16 + ", globalEnablePreload=" + z17, null);
        if (z16 && z17) {
            if (str == null || str.length() == 0) {
                return;
            }
            if (!bVar.C3(str, "")) {
                m2.j("LiveThemePreloadUtil", "checkPreloadAggregationCard: do not need auto refresh, expired=" + bVar.B3(str) + ", themeId=" + str, null);
                return;
            }
            jq1.d dVarA = jq1.c.f282100b.a().a("LiveThemeStream+".concat(str));
            zg2.e eVar = dVarA instanceof zg2.e ? (zg2.e) dVarA : null;
            if (eVar != null) {
                e1 e1Var = eVar.f282110d;
                if (e1Var != null && e1Var.a()) {
                    m2.j("LiveThemePreloadUtil", "checkPreloadAggregationCard: cache is loading, themeId=".concat(str), null);
                    return;
                }
            }
            HashMap map = bVar.f392073g;
            Long l16 = (Long) map.get(str);
            long jLongValue = l16 != null ? l16.longValue() : 0L;
            long j16 = bVar.f392074h;
            if (jLongValue + j16 > System.currentTimeMillis()) {
                m2.j("LiveThemePreloadUtil", "checkPreloadAggregationCard: request too frequency, themeId=" + str + ", globalPrefetchInterval=" + j16, null);
                return;
            }
            ConcurrentHashMap concurrentHashMap = f392085c;
            Object obj = concurrentHashMap.get(str);
            Boolean bool = Boolean.TRUE;
            if (o.b(obj, bool)) {
                m2.j("LiveThemePreloadUtil", "checkPreloadAggregationCard: is requesting, themeId=".concat(str), null);
                return;
            }
            concurrentHashMap.put(str, bool);
            map.put(str, Long.valueOf(System.currentTimeMillis()));
            l.d(y0.a(p1.f293216c), null, null, new d(str, cardInfo, null), 3, null);
        }
    }
}
