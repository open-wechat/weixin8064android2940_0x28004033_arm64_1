package sp2;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import iw1.d0;
import iw1.e0;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;
import kotlin.jvm.internal.o;
import oh5.l;
import wk5.n0;

/* loaded from: classes9.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f357879a = new e();

    /* renamed from: b, reason: collision with root package name */
    public static final ConcurrentSkipListSet f357880b;

    /* renamed from: c, reason: collision with root package name */
    public static final ConcurrentSkipListSet f357881c;

    /* renamed from: d, reason: collision with root package name */
    public static int f357882d;

    /* renamed from: e, reason: collision with root package name */
    public static a f357883e;

    /* renamed from: f, reason: collision with root package name */
    public static a f357884f;

    /* renamed from: g, reason: collision with root package name */
    public static final ConcurrentHashMap f357885g;

    /* renamed from: h, reason: collision with root package name */
    public static final ConcurrentHashMap f357886h;

    /* renamed from: i, reason: collision with root package name */
    public static final ConcurrentSkipListSet f357887i;

    /* renamed from: j, reason: collision with root package name */
    public static final ConcurrentSkipListSet f357888j;

    /* renamed from: k, reason: collision with root package name */
    public static long f357889k;

    static {
        ConcurrentSkipListSet concurrentSkipListSet = new ConcurrentSkipListSet();
        f357880b = concurrentSkipListSet;
        f357881c = new ConcurrentSkipListSet();
        f357883e = new a(200, 60L);
        f357884f = new a(1000, 60L);
        f357885g = new ConcurrentHashMap();
        f357886h = new ConcurrentHashMap();
        f357887i = new ConcurrentSkipListSet();
        f357888j = new ConcurrentSkipListSet();
        concurrentSkipListSet.add("finderstatsreport");
        concurrentSkipListSet.add("findergetlivemsg");
        concurrentSkipListSet.add("findermarkread");
    }

    public final l a(ConcurrentHashMap concurrentHashMap, a aVar, String str) {
        Object objPutIfAbsent;
        if (str == null || x8.K0(str)) {
            return new l(Boolean.TRUE, null);
        }
        String strL0 = n0.l0(str, "/", str);
        Object bVar = concurrentHashMap.get(strL0);
        if (bVar == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(strL0, (bVar = new b(0, SystemClock.elapsedRealtime())))) != null) {
            bVar = objPutIfAbsent;
        }
        b bVar2 = (b) bVar;
        if (bVar2.f357871a >= aVar.f357869a) {
            if (SystemClock.elapsedRealtime() - bVar2.f357872b <= aVar.f357870b * 60 * 1000) {
                return new l(Boolean.TRUE, bVar2);
            }
            bVar2.f357871a = 0;
            bVar2.f357872b = SystemClock.elapsedRealtime();
        }
        bVar2.f357871a++;
        return new l(Boolean.FALSE, null);
    }

    public final void b() {
        eo.j jVar = new eo.j();
        o32.g gVar = n32.c.f308600a;
        String strFa = ((oy1.e) ((e0) bv4.n0.c(e0.class))).Fa(d0.clicfg_finder_cgi_block_limit, "200, 60, 1000, 60", true);
        o.f(strFa, "getExpt(...)");
        List listO1 = x8.O1(strFa, ",");
        o.d(listO1);
        String str = (String) ph5.n0.Y(listO1, 0);
        f357883e = new a(x8.D1(str != null ? n0.q0(str).toString() : null, 0), x8.D1(((String) ph5.n0.Y(listO1, 1)) != null ? n0.q0(r11).toString() : null, 0));
        String str2 = (String) ph5.n0.Y(listO1, 2);
        f357884f = new a(x8.D1(str2 != null ? n0.q0(str2).toString() : null, 0), x8.D1(((String) ph5.n0.Y(listO1, 3)) != null ? n0.q0(r6).toString() : null, 0));
        e0 e0Var = (e0) bv4.n0.c(e0.class);
        d0 d0Var = d0.clicfg_finder_cgi_blocklist;
        String strFa2 = ((oy1.e) e0Var).Fa(d0Var, "", true);
        o.f(strFa2, "getExpt(...)");
        int iD1 = x8.D1(n0.q0(strFa2).toString(), 0);
        f357882d = iD1;
        if (iD1 > 0) {
            m2.e("Finder.CgiStrategy", "blockAll cgi " + f357882d, null);
            return;
        }
        String strFa3 = ((oy1.e) ((e0) bv4.n0.c(e0.class))).Fa(d0Var, "", true);
        o.f(strFa3, "getExpt(...)");
        List listO12 = x8.O1(strFa3, ",");
        m2.j("Finder.CgiStrategy", "init blockString " + strFa2 + " limitString " + strFa + " size " + listO12.size() + " autoLimitErrorBlock:" + f357883e.f357869a + ' ' + f357883e.f357870b + " autoLimitBlock:" + f357884f.f357869a + ' ' + f357884f.f357870b + " errorReport " + f357887i.size() + ' ' + f357888j.size() + " cost:" + jVar.a(), null);
        ConcurrentSkipListSet concurrentSkipListSet = f357881c;
        concurrentSkipListSet.clear();
        concurrentSkipListSet.addAll(listO12);
    }
}
