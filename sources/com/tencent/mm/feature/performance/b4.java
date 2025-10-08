package com.tencent.mm.feature.performance;

import android.app.ApplicationExitInfo;
import android.content.SharedPreferences;
import android.os.Build;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.tav.coremedia.TimeUtil;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;

/* loaded from: classes11.dex */
public final class b4 implements dh.t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ StringBuilder f63587a;

    public b4(StringBuilder sb6, o0.a aVar, o0.a aVar2) {
        this.f63587a = sb6;
    }

    @Override // dh.t0
    public void accept(Object obj) {
        bh.h feat = (bh.h) obj;
        kotlin.jvm.internal.o.g(feat, "feat");
        ((q) ((c70.y2) bv4.n0.c(c70.y2.class))).getClass();
        long jSa = ((gl0.m) ((sg.l) bv4.n0.c(sg.l.class))).sa();
        d4 d4Var = d4.f63610a;
        String str = "\n";
        StringBuilder sb6 = this.f63587a;
        if (jSa > 0) {
            sb6.append("[chargeLast] ");
            long jLongValue = Long.valueOf(jSa).longValue();
            Calendar calendar = Calendar.getInstance();
            calendar.add(14, TimeZone.getDefault().getOffset(calendar.getTimeInMillis()));
            sb6.append(new SimpleDateFormat(TimeUtil.YYYY2MM2DD_HH1MM1SS, Locale.getDefault()).format(new Date(jLongValue)));
            sb6.append("\n");
            sb6.append("[chargeLast] ");
            sb6.append((String) d4Var.apply(Long.valueOf(System.currentTimeMillis() - jSa)));
            sb6.append(" ago\n");
        }
        bh.g gVarK = feat.k();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        Map procStatsCpuSysTimeMs = gVarK.f15855v0;
        kotlin.jvm.internal.o.f(procStatsCpuSysTimeMs, "procStatsCpuSysTimeMs");
        for (Map.Entry entry : procStatsCpuSysTimeMs.entrySet()) {
            String str2 = (String) entry.getKey();
            yg.x2 x2Var = (yg.x2) entry.getValue();
            kotlin.jvm.internal.o.d(str2);
            Object n3Var = map.get(str2);
            if (n3Var == null) {
                n3Var = new n3(0L, 0L, 0L, 0L, 0L, 31, null);
                map.put(str2, n3Var);
            }
            Number number = x2Var.f436542a;
            kotlin.jvm.internal.o.f(number, "get(...)");
            ((n3) n3Var).f63668a = number.longValue();
        }
        Map procStatsCpuUsrTimeMs = gVarK.f15853u0;
        kotlin.jvm.internal.o.f(procStatsCpuUsrTimeMs, "procStatsCpuUsrTimeMs");
        for (Iterator it = procStatsCpuUsrTimeMs.entrySet().iterator(); it.hasNext(); it = it) {
            Map.Entry entry2 = (Map.Entry) it.next();
            String str3 = (String) entry2.getKey();
            yg.x2 x2Var2 = (yg.x2) entry2.getValue();
            kotlin.jvm.internal.o.d(str3);
            Object n3Var2 = map.get(str3);
            if (n3Var2 == null) {
                n3Var2 = new n3(0L, 0L, 0L, 0L, 0L, 31, null);
                map.put(str3, n3Var2);
            }
            Number number2 = x2Var2.f436542a;
            kotlin.jvm.internal.o.f(number2, "get(...)");
            ((n3) n3Var2).f63669b = number2.longValue();
        }
        Map procStatsStartCount = gVarK.f15859x0;
        kotlin.jvm.internal.o.f(procStatsStartCount, "procStatsStartCount");
        for (Iterator it5 = procStatsStartCount.entrySet().iterator(); it5.hasNext(); it5 = it5) {
            Map.Entry entry3 = (Map.Entry) it5.next();
            String str4 = (String) entry3.getKey();
            yg.x2 x2Var3 = (yg.x2) entry3.getValue();
            kotlin.jvm.internal.o.d(str4);
            Object n3Var3 = map.get(str4);
            if (n3Var3 == null) {
                n3Var3 = new n3(0L, 0L, 0L, 0L, 0L, 31, null);
                map.put(str4, n3Var3);
            }
            Number number3 = x2Var3.f436542a;
            kotlin.jvm.internal.o.f(number3, "get(...)");
            ((n3) n3Var3).f63670c = number3.longValue();
        }
        if (Build.VERSION.SDK_INT >= 30 && jSa > 0) {
            List listC = gl0.p1.f254161d.a().c();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listC) {
                if (((ApplicationExitInfo) obj2).getTimestamp() >= jSa) {
                    arrayList.add(obj2);
                }
            }
            Iterator it6 = arrayList.iterator();
            while (it6.hasNext()) {
                String processName = ((ApplicationExitInfo) it6.next()).getProcessName();
                kotlin.jvm.internal.o.f(processName, "getProcessName(...)");
                Object n3Var4 = map.get(processName);
                if (n3Var4 == null) {
                    n3Var4 = new n3(0L, 0L, 0L, 0L, 0L, 31, null);
                    map.put(processName, n3Var4);
                }
                ((n3) n3Var4).f63671d++;
            }
        }
        int i16 = 4;
        Set<String> stringSet = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("acc-proc-life-stats.sp", 4).getStringSet("processList", ph5.r0.f327433d);
        if (stringSet != null) {
            sb6.append("[proc] ");
            StringBuilder sb7 = new StringBuilder();
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(stringSet, 10));
            Iterator<T> it7 = stringSet.iterator();
            while (it7.hasNext()) {
                arrayList2.add(yh.i.h((String) it7.next()));
            }
            Set setV0 = ph5.n0.V0(arrayList2);
            sb7.append(setV0.size() + ": " + ph5.n0.e0(setV0, ",", null, null, 0, null, null, 62, null));
            sb7.append('\n');
            sb6.append(sb7.toString());
            for (String str5 : stringSet) {
                SharedPreferences sharedPreferences = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("full-charge-proc-life-cpu-stats.sp." + yh.i.h(str5), i16);
                long j16 = sharedPreferences.getLong("jiffies", 0L);
                Object n3Var5 = map.get(str5);
                if (n3Var5 == null) {
                    n3Var5 = new n3(0L, 0L, 0L, 0L, 0L, 31, null);
                    map.put(str5, n3Var5);
                }
                d4 d4Var2 = d4Var;
                ((n3) n3Var5).f63672e = 10 * j16;
                Map<String, ?> all = sharedPreferences.getAll();
                if (all != null) {
                    for (Map.Entry<String, ?> entry4 : all.entrySet()) {
                        String key = entry4.getKey();
                        Object value = entry4.getValue();
                        kotlin.jvm.internal.o.d(key);
                        if (wk5.i0.w(key, "jiffies-", false)) {
                            String strSubstring = key.substring(wk5.n0.I(key, "jiffies-", 0, false, 6, null) + 8);
                            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                            kotlin.jvm.internal.o.e(value, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue2 = ((Long) value).longValue();
                            Long l16 = (Long) map2.get(strSubstring);
                            if (l16 == null) {
                                l16 = 0L;
                            }
                            map2.put(strSubstring, Long.valueOf(l16.longValue() + jLongValue2));
                        }
                    }
                }
                d4Var = d4Var2;
                i16 = 4;
            }
        }
        d4 d4Var3 = d4Var;
        StringBuilder sb8 = new StringBuilder("[time] ");
        long jLongValue3 = gVarK.f15839n0.f436542a.longValue();
        long j17 = CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
        sb8.append(jLongValue3 / j17);
        sb8.append(", ");
        sb8.append(gVarK.f15841o0.f436542a.longValue() / j17);
        sb8.append(", ");
        sb8.append(gVarK.f15843p0.f436542a.longValue() / j17);
        sb8.append(", ");
        sb8.append(gVarK.f15845q0.f436542a.longValue() / j17);
        sb8.append(", ");
        sb8.append(gVarK.f15847r0.f436542a.longValue() / j17);
        sb8.append(", ");
        sb8.append(gVarK.f15849s0.f436542a.longValue() / j17);
        sb8.append(", ");
        sb8.append(gVarK.f15851t0.f436542a.longValue() / j17);
        sb8.append('\n');
        sb6.append(sb8.toString());
        sb6.append("[impt] ");
        Set<Map.Entry> setEntrySet = map2.entrySet();
        kotlin.jvm.internal.o.f(setEntrySet, "<get-entries>(...)");
        ArrayList arrayList3 = new ArrayList(ph5.d0.q(setEntrySet, 10));
        for (Map.Entry entry5 : setEntrySet) {
            kotlin.jvm.internal.o.d(entry5);
            arrayList3.add(((String) entry5.getKey()) + '=' + ((((Long) entry5.getValue()).longValue() * 10) / j17));
            str = str;
        }
        sb6.append(ph5.n0.e0(ph5.n0.Q0(arrayList3), " ", null, null, 0, null, null, 62, null));
        sb6.append(str);
        String str6 = String.format("[totl] " + ((String) d4Var3.apply(gVarK.f15856w.f436542a)) + ", " + ((String) d4Var3.apply(gVarK.f15854v.f436542a)) + '\n', Arrays.copyOf(new Object[0], 0));
        kotlin.jvm.internal.o.f(str6, "format(...)");
        sb6.append(str6);
        for (Map.Entry entry6 : ph5.c1.o(ph5.n0.D0(ph5.e1.t(map), new a4())).entrySet()) {
            String str7 = (String) entry6.getKey();
            n3 n3Var6 = (n3) entry6.getValue();
            String strZ0 = kotlin.jvm.internal.o.b(str7, z9.f182649a) ? FlattProperty.PROC_MM : wk5.p0.z0(str7, 4);
            sb6.append("[" + strZ0 + "] " + ((String) d4Var3.apply(Long.valueOf(n3Var6.f63668a))) + ", " + ((String) d4Var3.apply(Long.valueOf(n3Var6.f63669b))) + ", " + ((String) d4Var3.apply(Long.valueOf(n3Var6.f63672e))) + ", " + n3Var6.f63670c + '-' + n3Var6.f63671d + '\n');
            StringBuilder sb9 = new StringBuilder("proc: ");
            sb9.append(strZ0);
            sb9.append(", ProcStats=");
            sb9.append(n3Var6);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.FeatureService", sb9.toString(), null);
        }
        gl0.m mVar = (gl0.m) ((sg.k) bv4.n0.c(sg.k.class));
        mVar.getClass();
        mVar.ma(new gl0.g(mVar));
        fl0.j jVarA = fl0.j.f231085j.a();
        sb6.append("[bind] " + jVarA.f231220f.f436542a + '-' + (jVarA.f231221g.f436542a.longValue() / j17) + "mn of " + (jVarA.f231218d.f436542a.longValue() / j17) + "mn\n");
        StringBuilder sb10 = new StringBuilder("[rank] ");
        List listB = jVarA.b();
        int size = jVarA.b().size();
        if (size > 3) {
            size = 3;
        }
        sb10.append(ph5.n0.e0(listB.subList(0, size), ", ", null, null, 0, null, new w3(jVarA), 30, null));
        sb10.append('\n');
        sb6.append(sb10.toString());
        sb6.append("[rate] " + ph5.n0.e0(ph5.e1.t(jVarA.d()), ", ", null, null, 0, null, x3.f63829d, 30, null) + '\n');
        fl0.p pVarA = fl0.p.f231136m.a();
        StringBuilder sb11 = new StringBuilder("[net ] ");
        long j18 = (long) 1048576;
        sb11.append(pVarA.f231068g.f436542a.longValue() / j18);
        sb11.append("MB-");
        sb11.append(pVarA.f231069h.f436542a.longValue() / j18);
        sb11.append("MB of ");
        sb11.append(pVarA.f231065d.f436542a.longValue() / j17);
        sb11.append("mn\n");
        sb6.append(sb11.toString());
        StringBuilder sb12 = new StringBuilder("[rank] ");
        List list = pVarA.f231070i;
        int size2 = list.size();
        sb12.append(ph5.n0.e0(list.subList(0, size2 > 3 ? 3 : size2), ", ", null, null, 0, null, new y3(pVarA), 30, null));
        sb12.append('\n');
        sb6.append(sb12.toString());
        sb6.append("[rate] " + ph5.n0.e0(ph5.e1.t(pVarA.e()), ", ", null, null, 0, null, z3.f63842d, 30, null) + '\n');
    }
}
