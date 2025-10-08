package kr4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.o;
import oh5.n;
import ph5.n0;

/* loaded from: classes9.dex */
public class e {

    /* renamed from: a */
    public final String f293770a;

    /* renamed from: b */
    public final oh5.g f293771b;

    /* renamed from: c */
    public long f293772c;

    /* renamed from: d */
    public int f293773d;

    /* renamed from: e */
    public long f293774e;

    /* renamed from: f */
    public long f293775f;

    /* renamed from: g */
    public long f293776g;

    /* renamed from: h */
    public long f293777h;

    /* renamed from: i */
    public final oh5.g f293778i;

    /* renamed from: j */
    public final oh5.g f293779j;

    /* renamed from: k */
    public long f293780k;

    /* renamed from: l */
    public boolean f293781l;

    /* renamed from: m */
    public boolean f293782m;

    public e(String redDotKey) {
        o.g(redDotKey, "redDotKey");
        this.f293770a = redDotKey;
        this.f293771b = oh5.h.a(b.f293767d);
        this.f293778i = oh5.h.a(c.f293768d);
        this.f293779j = oh5.h.a(a.f293766d);
    }

    public Map a() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(c(null, 0L));
        if (!b().isEmpty()) {
            ArrayList arrayList = new ArrayList();
            mr4.e eVar = (mr4.e) ((i) n0.g0(b()));
            eVar.getClass();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.put("start_time", Long.valueOf(eVar.f293806a));
            linkedHashMap3.put("end_time", Long.valueOf(eVar.f293807b));
            linkedHashMap3.put("stay_time", Long.valueOf(eVar.f293808c));
            linkedHashMap2.putAll(linkedHashMap3);
            linkedHashMap2.put("red_dot_text", eVar.f306419e);
            linkedHashMap2.put("red_dot_unread", Integer.valueOf(eVar.f306420f));
            arrayList.add(linkedHashMap2);
            linkedHashMap.put("red_dot_change_list", arrayList);
        }
        return linkedHashMap;
    }

    public final ArrayList b() {
        return (ArrayList) ((n) this.f293771b).getValue();
    }

    public Map c(Long l16, long j16) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(d());
        long jLongValue = this.f293774e;
        long jLongValue2 = this.f293776g;
        if (l16 != null) {
            jLongValue += l16.longValue() - this.f293780k;
            if (jLongValue2 == 0) {
                jLongValue2 = l16.longValue() - this.f293780k;
            }
        }
        linkedHashMap.put("exposure_time", Long.valueOf(jLongValue));
        String str = this.f293770a;
        linkedHashMap.put("red_dot_key", str);
        linkedHashMap.put("first_exposure_time", Long.valueOf(this.f293775f));
        linkedHashMap.put("disappear_time", Long.valueOf(this.f293777h));
        linkedHashMap.put("exposure_cnt", Integer.valueOf(this.f293773d));
        linkedHashMap.put("cur_exposure_time", Long.valueOf(jLongValue2));
        linkedHashMap.put("entry_key", ir4.e.f272221a.a(str));
        return linkedHashMap;
    }

    public final Map d() {
        return (Map) ((n) this.f293778i).getValue();
    }

    public final void e(long j16, Map map) {
        this.f293781l = true;
        if (this.f293775f == 0) {
            this.f293775f = j16;
        }
        if (map != null) {
            d().putAll(map);
        }
        if (j16 > this.f293780k) {
            this.f293780k = j16;
        }
        this.f293773d++;
        i iVar = (i) n0.i0(b());
        if (iVar != null) {
            iVar.f293809d = j16;
        }
    }

    public final void f(long j16, Map map) {
        this.f293781l = false;
        if (map != null) {
            d().putAll(map);
        }
        long j17 = this.f293780k;
        if (j16 > j17) {
            long j18 = j16 - j17;
            this.f293776g = j18;
            this.f293774e += j18;
            this.f293780k = 0L;
        }
        i iVar = (i) n0.i0(b());
        if (iVar != null) {
            iVar.f293807b = j16;
            iVar.f293808c += j16 - iVar.f293809d;
            iVar.f293809d = 0L;
        }
    }

    public final void g(g info) {
        o.g(info, "info");
        oh5.g gVar = this.f293779j;
        if (((ArrayList) ((n) gVar).getValue()).size() > 5) {
            ((ArrayList) ((n) gVar).getValue()).remove(0);
        }
        ((ArrayList) ((n) gVar).getValue()).add(info);
    }

    public String toString() {
        Iterator it = b().iterator();
        String str = "";
        while (it.hasNext()) {
            str = str + '_' + ((i) it.next());
        }
        return "curReportKey = " + this.f293770a + " \nexposureStayTime = " + this.f293774e + " \ncurExposureStayTime = " + this.f293776g + " \nfirstExposureTime = " + this.f293775f + " \ndisappearTime = " + this.f293777h + " \nexposureCnt = " + this.f293773d + " \ndisappearInfoList = " + ((ArrayList) ((n) this.f293779j).getValue()) + " \nchangeList = " + str + " \nparamsInfo = " + n0.e0(d().entrySet(), ",", "{", "}", 0, null, d.f293769d, 24, null) + " \n";
    }
}
