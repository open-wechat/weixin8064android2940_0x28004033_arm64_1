package x;

import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import hb5.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import l.o;

/* loaded from: classes11.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static hb5.b f418619a;

    /* renamed from: b, reason: collision with root package name */
    public static final Runnable f418620b = new d();

    public static void a(hb5.b bVar) {
        if (bVar == null) {
            throw new IllegalArgumentException("dnsConfig".concat(" can not be null"));
        }
        f418619a = bVar;
        Random random = new Random();
        char[] cArr = new char[12];
        for (int i16 = 0; i16 < 12; i16++) {
            cArr[i16] = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".charAt(random.nextInt(62));
        }
        c.a.f18846c = new String(cArr);
        ((ib5.b) ib5.d.f269222b).b(f418620b, 300000L);
        f fVar = new f();
        synchronized (f.c.class) {
            if (f.c.f224744b) {
                if (f.c.f224743a.isEmpty()) {
                    f.c.f224743a = new ArrayList();
                }
                f.c.f224743a.add(fVar);
            }
        }
    }

    public static void b(String str, Map map) {
        List list = j.a.f275240a;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        boolean z16 = true;
        if (2 >= g.b.f234453a) {
            for (Map.Entry entry : map.entrySet()) {
                g.b.b("%s: %s", entry.getKey(), entry.getValue());
            }
        }
        List list2 = j.a.f275240a;
        if (list2.isEmpty() && j.a.f275241b.isEmpty()) {
            z16 = false;
        }
        if (z16) {
            g.b.b("HTTPDNS_SDK_VER:4.9.0a, Try to report %s", str);
            Iterator it = list2.iterator();
            if (it.hasNext()) {
                s.e.a(it.next());
                throw null;
            }
            Iterator it5 = j.a.f275241b.iterator();
            if (it5.hasNext()) {
                s.e.a(it5.next());
                throw null;
            }
        }
    }

    public static void c(String str, kb5.f fVar) {
        b.b bVar;
        if (fVar == null) {
            throw new IllegalArgumentException("lookupResult".concat(" can not be null"));
        }
        o oVar = fVar.f288287e;
        if (!(oVar instanceof nb5.c)) {
            g.b.e("lookupResult.stat is not instanceof StatisticsMerge", new Object[0]);
            return;
        }
        nb5.c cVar = (nb5.c) oVar;
        b.b bVarC = b.b.c();
        Context context = j.f260489a;
        String str2 = b.f418615a;
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        String simOperator = (telephonyManager == null || 5 != telephonyManager.getSimState()) ? "-1" : telephonyManager.getSimOperator();
        String strB = bVarC.b();
        int i16 = cVar.f309761h;
        String str3 = i16 != 1 ? i16 != 2 ? i16 != 3 ? null : "dual" : "aaaa" : "a";
        hb5.b bVar2 = f418619a;
        if (bVar2.f260476j) {
            mb5.a aVar = cVar.f309763m;
            if (aVar.f303805r) {
                return;
            }
            int i17 = aVar.f303799i;
            if (i17 == 0) {
                Integer num = 0;
                bVarC.f10500a.set(num.intValue());
                g.b.b(Thread.currentThread().getName() + " set mErrorCount: " + num, new Object[0]);
                d.b bVar3 = ib5.d.f269222b;
                String str4 = cVar.f309757d;
                hb5.b bVar4 = f418619a;
                String str5 = bVar4.f260469c.f351256b;
                String str6 = bVar4.f260468b;
                String str7 = bVar4.f260475i;
                long jCurrentTimeMillis = System.currentTimeMillis();
                mb5.a aVar2 = cVar.f309763m;
                ((ib5.b) bVar3).execute(new a(simOperator, str4, str5, str6, str7, str, jCurrentTimeMillis, strB, aVar2.f309754f, r3.f309754f, cVar.f309759f, str3, f418619a.f260470d, aVar2.f303799i, aVar2.f303808u, aVar2.f303805r, 1, c.a.e(cVar.f309762i.f309752d, ","), c.a.e(cVar.f309763m.f309752d, ",")));
                return;
            }
            if (i17 != 2 && (!"Https".equals(bVar2.f260475i) || cVar.f309763m.f303799i != 1)) {
                d.b bVar5 = ib5.d.f269222b;
                String str8 = cVar.f309757d;
                hb5.b bVar6 = f418619a;
                String str9 = bVar6.f260469c.f351256b;
                String str10 = bVar6.f260468b;
                String str11 = bVar6.f260475i;
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                mb5.a aVar3 = cVar.f309763m;
                ((ib5.b) bVar5).execute(new a(simOperator, str8, str9, str10, str11, str, jCurrentTimeMillis2, strB, aVar3.f309754f, r3.f309754f, cVar.f309759f, str3, f418619a.f260470d, aVar3.f303799i, aVar3.f303808u, aVar3.f303805r, 1, c.a.e(cVar.f309762i.f309752d, ","), c.a.e(cVar.f309763m.f309752d, ",")));
                return;
            }
            if (bVarC.f10500a.get() + 1 >= 3) {
                d.b bVar7 = ib5.d.f269222b;
                String str12 = cVar.f309757d;
                hb5.b bVar8 = f418619a;
                String str13 = bVar8.f260469c.f351256b;
                String str14 = bVar8.f260468b;
                String str15 = bVar8.f260475i;
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                mb5.a aVar4 = cVar.f309763m;
                ((ib5.b) bVar7).execute(new a(simOperator, str12, str13, str14, str15, str, jCurrentTimeMillis3, strB, aVar4.f309754f, r2.f309754f, cVar.f309759f, str3, f418619a.f260470d, aVar4.f303799i, aVar4.f303808u, aVar4.f303805r, 1, c.a.e(cVar.f309762i.f309752d, ","), c.a.e(cVar.f309763m.f309752d, ",")));
                bVar = bVarC;
            } else {
                bVar = bVarC;
            }
            g.b.b(Thread.currentThread().getName() + " increment mErrorCount: " + Integer.valueOf(bVar.f10500a.incrementAndGet()), new Object[0]);
            StringBuilder sb6 = new StringBuilder("dnsip\u8fde\u63a5\u5931\u8d25, \u5f53\u524d\u5931\u8d25\u6b21\u6570\uff1a");
            sb6.append(bVar.f10500a.get());
            g.b.b(sb6.toString(), new Object[0]);
        }
    }
}
