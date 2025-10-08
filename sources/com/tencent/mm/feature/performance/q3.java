package com.tencent.mm.feature.performance;

import com.eclipsesource.mmv8.Platform;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.matrix.battery.accumulate.acc.AccProcLifeStats;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes11.dex */
public final class q3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ long f63691d;

    /* renamed from: e */
    public final /* synthetic */ long f63692e;

    /* renamed from: f */
    public final /* synthetic */ long f63693f;

    /* renamed from: g */
    public final /* synthetic */ long f63694g;

    /* renamed from: h */
    public final /* synthetic */ long f63695h;

    /* renamed from: i */
    public final /* synthetic */ long f63696i;

    /* renamed from: m */
    public final /* synthetic */ long f63697m;

    public q3(long j16, long j17, long j18, long j19, long j26, r4 r4Var, String str, long j27, long j28) {
        this.f63691d = j16;
        this.f63692e = j17;
        this.f63693f = j18;
        this.f63694g = j19;
        this.f63695h = j26;
        this.f63696i = j27;
        this.f63697m = j28;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j16;
        String str;
        String str2;
        String str3;
        String str4;
        gl0.t0 t0Var = gl0.t0.f254212k;
        String PROCESS_PUSH = z9.f182650b;
        kotlin.jvm.internal.o.f(PROCESS_PUSH, "PROCESS_PUSH");
        AccProcLifeStats accProcLifeStatsL = t0Var.l(PROCESS_PUSH);
        if (accProcLifeStatsL == null) {
            return;
        }
        List listR = ph5.d0.r(accProcLifeStatsL.getAccMainProcStandByAddNsgGroup().values());
        long j17 = this.f63691d;
        boolean zContains = ((ArrayList) listR).contains(Long.valueOf(j17));
        long j18 = this.f63693f;
        long j19 = this.f63692e;
        if (zContains) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.FeatureService", "Skip light-push msg: " + j17, null);
            long j26 = j19 - j18;
            if (j26 > 600000) {
                zn.a.a(1, "longMsgNotifyLightPush", null, null, String.valueOf(j26 / CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL), String.valueOf(j17), String.valueOf(j17), String.valueOf(((ArrayList) ph5.d0.r(accProcLifeStatsL.getAccMainProcStandByAddNsgGroup().values())).size()));
                return;
            }
            return;
        }
        long j27 = j19 - j18;
        long j28 = this.f63694g;
        long j29 = j28 - j18;
        long j36 = j28 - this.f63695h;
        t0Var.i().collectMsgNotifyCost(j27);
        if (j27 > 1800000) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            long j37 = CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
            long j38 = j27 / j37;
            long j39 = j29 / j37;
            long j46 = j36 / j37;
            p3 p3Var = p3.f63683a;
            long j47 = j27 + 600000;
            long j48 = j28 - j47;
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.FeatureService", "startTime=" + ((String) p3Var.apply(Long.valueOf(j48))) + ", duringMin=" + (j47 / j37), null);
            long j49 = j46;
            List<oh5.l> accProcSate = accProcLifeStatsL.getAccProcSate();
            ArrayList arrayList = new ArrayList();
            Iterator it = accProcSate.iterator();
            while (true) {
                j16 = j49;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                oh5.l lVar = (oh5.l) next;
                Iterator it5 = it;
                if (((Number) lVar.f319907d).longValue() >= j48 || ((Number) lVar.f319908e).longValue() >= j48) {
                    arrayList.add(next);
                }
                it = it5;
                j49 = j16;
            }
            List listQ0 = ph5.n0.Q0(arrayList);
            Iterator it6 = listQ0.iterator();
            long jLongValue = 0;
            while (it6.hasNext()) {
                Iterator it7 = it6;
                oh5.l lVar2 = (oh5.l) it6.next();
                long j56 = j28;
                long jLongValue2 = ((Number) lVar2.f319907d).longValue();
                Number number = (Number) lVar2.f319908e;
                jLongValue += jLongValue2 >= j48 ? number.longValue() - ((Number) lVar2.f319907d).longValue() : number.longValue() - j48;
                it6 = it7;
                j28 = j56;
            }
            long j57 = j28;
            float f16 = jLongValue;
            float f17 = j47;
            long jC = fi5.d.c((f16 * 100.0f) / f17);
            String str5 = "";
            if (("".length() == 0) && jC >= 90) {
                str5 = FlattProperty.PROC_PUSH;
            }
            linkedHashMap.put("push-port-0", Long.valueOf(jC));
            float f18 = CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
            String str6 = str5;
            linkedHashMap.put("push-lost-min", Long.valueOf(fi5.d.c((f16 * 1.0f) / f18)));
            linkedHashMap.put("push-lost-cnt", Integer.valueOf(listQ0.size()));
            int size = listQ0.size();
            if (5 <= size) {
                size = 5;
            }
            List<oh5.l> listSubList = listQ0.subList(0, size);
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(listSubList, 10));
            for (oh5.l lVar3 : listSubList) {
                long jLongValue3 = ((Number) lVar3.f319907d).longValue();
                long jLongValue4 = ((Number) lVar3.f319908e).longValue();
                arrayList2.add(Long.valueOf((jLongValue3 >= j48 ? jLongValue4 - ((Number) lVar3.f319907d).longValue() : jLongValue4 - j48) / j37));
            }
            linkedHashMap.put("push-lost-lst", ph5.n0.Q0(arrayList2));
            StringBuilder sb6 = new StringBuilder("push bounded: lostMin=");
            Iterator it8 = listQ0.iterator();
            float f19 = f18;
            long jLongValue5 = 0;
            while (it8.hasNext()) {
                oh5.l lVar4 = (oh5.l) it8.next();
                Iterator it9 = it8;
                long jLongValue6 = ((Number) lVar4.f319907d).longValue();
                float f26 = f19;
                Number number2 = (Number) lVar4.f319908e;
                jLongValue5 += (jLongValue6 >= j48 ? number2.longValue() - ((Number) lVar4.f319907d).longValue() : number2.longValue() - j48) / j37;
                it8 = it9;
                f19 = f26;
            }
            float f27 = f19;
            sb6.append(jLongValue5);
            String str7 = ", boundedSize=";
            sb6.append(", boundedSize=");
            sb6.append(listQ0.size());
            String str8 = ", \nboundedList=\n - ";
            sb6.append(", \nboundedList=\n - ");
            List listV0 = ph5.n0.v0(listQ0);
            ArrayList arrayList3 = new ArrayList(ph5.d0.q(listV0, 10));
            Iterator it10 = listV0.iterator();
            while (true) {
                str = "min";
                str2 = str8;
                str3 = "\t=\t";
                str4 = str7;
                if (!it10.hasNext()) {
                    break;
                }
                oh5.l lVar5 = (oh5.l) it10.next();
                Iterator it11 = it10;
                StringBuilder sb7 = new StringBuilder();
                LinkedHashMap linkedHashMap2 = linkedHashMap;
                sb7.append((String) p3Var.apply(lVar5.f319908e));
                sb7.append("\t-\t");
                Object obj = lVar5.f319907d;
                sb7.append((String) p3Var.apply(obj));
                sb7.append("\t=\t");
                Number number3 = (Number) obj;
                long jLongValue7 = number3.longValue();
                Number number4 = (Number) lVar5.f319908e;
                sb7.append((jLongValue7 >= j48 ? number4.longValue() - number3.longValue() : number4.longValue() - j48) / j37);
                sb7.append("min");
                arrayList3.add(sb7.toString());
                str8 = str2;
                str7 = str4;
                it10 = it11;
                linkedHashMap = linkedHashMap2;
            }
            LinkedHashMap linkedHashMap3 = linkedHashMap;
            sb6.append(ph5.n0.e0(ph5.n0.Q0(arrayList3), "\n - ", null, null, 0, null, null, 62, null));
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.FeatureService", sb6.toString(), null);
            List<oh5.l> accNetworkState = accProcLifeStatsL.getAccNetworkState();
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : accNetworkState) {
                oh5.l lVar6 = (oh5.l) obj2;
                if (((Number) lVar6.f319907d).longValue() >= j48 || ((Number) lVar6.f319908e).longValue() >= j48) {
                    arrayList4.add(obj2);
                }
            }
            List listT0 = ph5.n0.T0(arrayList4);
            if (accProcLifeStatsL.getLastNetworkState() != null) {
                oh5.l lastNetworkState = accProcLifeStatsL.getLastNetworkState();
                kotlin.jvm.internal.o.d(lastNetworkState);
                ((ArrayList) listT0).add(new oh5.l(lastNetworkState.f319908e, Long.valueOf(j57)));
            }
            ArrayList arrayList5 = (ArrayList) listT0;
            Iterator it12 = arrayList5.iterator();
            String str9 = "MicroMsg.proc.FeatureService";
            long jLongValue8 = 0;
            while (it12.hasNext()) {
                Iterator it13 = it12;
                oh5.l lVar7 = (oh5.l) it12.next();
                AccProcLifeStats accProcLifeStats = accProcLifeStatsL;
                long jLongValue9 = ((Number) lVar7.f319907d).longValue();
                String str10 = str9;
                long jLongValue10 = ((Number) lVar7.f319908e).longValue();
                jLongValue8 += jLongValue9 >= j48 ? jLongValue10 - ((Number) lVar7.f319907d).longValue() : jLongValue10 - j48;
                accProcLifeStatsL = accProcLifeStats;
                it12 = it13;
                str9 = str10;
            }
            AccProcLifeStats accProcLifeStats2 = accProcLifeStatsL;
            String str11 = str9;
            float f28 = jLongValue8;
            long jC2 = fi5.d.c((f28 * 100.0f) / f17);
            if ((str6.length() == 0) && jC2 >= 90) {
                str6 = "net";
            }
            linkedHashMap3.put("net-port-0", Long.valueOf(jC2));
            linkedHashMap3.put("net-lost-min", Long.valueOf(fi5.d.c((f28 * 1.0f) / f27)));
            linkedHashMap3.put("net-lost-cnt", Integer.valueOf(arrayList5.size()));
            int size2 = arrayList5.size();
            if (5 <= size2) {
                size2 = 5;
            }
            List listSubList2 = arrayList5.subList(0, size2);
            ArrayList arrayList6 = new ArrayList(ph5.d0.q(listSubList2, 10));
            Iterator it14 = listSubList2.iterator();
            while (it14.hasNext()) {
                oh5.l lVar8 = (oh5.l) it14.next();
                long jLongValue11 = ((Number) lVar8.f319907d).longValue();
                Iterator it15 = it14;
                long jLongValue12 = ((Number) lVar8.f319908e).longValue();
                arrayList6.add(Long.valueOf((jLongValue11 >= j48 ? jLongValue12 - ((Number) lVar8.f319907d).longValue() : jLongValue12 - j48) / j37));
                it14 = it15;
            }
            linkedHashMap3.put("net-lost-lst", ph5.n0.Q0(arrayList6));
            StringBuilder sb8 = new StringBuilder("network bounded: lostMin=");
            Iterator it16 = arrayList5.iterator();
            long jLongValue13 = 0;
            while (it16.hasNext()) {
                oh5.l lVar9 = (oh5.l) it16.next();
                Iterator it17 = it16;
                long jLongValue14 = ((Number) lVar9.f319907d).longValue();
                float f29 = f17;
                Number number5 = (Number) lVar9.f319908e;
                jLongValue13 += (jLongValue14 >= j48 ? number5.longValue() - ((Number) lVar9.f319907d).longValue() : number5.longValue() - j48) / j37;
                it16 = it17;
                f17 = f29;
            }
            float f36 = f17;
            sb8.append(jLongValue13);
            sb8.append(str4);
            sb8.append(arrayList5.size());
            sb8.append(str2);
            List listV02 = ph5.n0.v0(listT0);
            ArrayList arrayList7 = new ArrayList(ph5.d0.q(listV02, 10));
            Iterator it18 = listV02.iterator();
            while (it18.hasNext()) {
                oh5.l lVar10 = (oh5.l) it18.next();
                StringBuilder sb9 = new StringBuilder();
                sb9.append((String) p3Var.apply(lVar10.f319908e));
                sb9.append("\t-\t");
                Object obj3 = lVar10.f319907d;
                Iterator it19 = it18;
                sb9.append((String) p3Var.apply(obj3));
                sb9.append(str3);
                Number number6 = (Number) obj3;
                long jLongValue15 = number6.longValue();
                long jLongValue16 = ((Number) lVar10.f319908e).longValue();
                sb9.append((jLongValue15 >= j48 ? jLongValue16 - number6.longValue() : jLongValue16 - j48) / j37);
                sb9.append("min");
                arrayList7.add(sb9.toString());
                str3 = str3;
                it18 = it19;
            }
            String str12 = str3;
            sb8.append(ph5.n0.e0(ph5.n0.Q0(arrayList7), "\n - ", null, null, 0, null, null, 62, null));
            String str13 = str11;
            com.tencent.mm.sdk.platformtools.m2.s(str13, sb8.toString(), null);
            List<oh5.l> accMarsState = accProcLifeStats2.getAccMarsState();
            ArrayList arrayList8 = new ArrayList();
            for (Object obj4 : accMarsState) {
                oh5.l lVar11 = (oh5.l) obj4;
                if (((Number) lVar11.f319907d).longValue() >= j48 || ((Number) lVar11.f319908e).longValue() >= j48) {
                    arrayList8.add(obj4);
                }
            }
            List listT02 = ph5.n0.T0(arrayList8);
            if (accProcLifeStats2.getLastMarsState() != null) {
                oh5.l lastMarsState = accProcLifeStats2.getLastMarsState();
                kotlin.jvm.internal.o.d(lastMarsState);
                ((ArrayList) listT02).add(new oh5.l(lastMarsState.f319908e, Long.valueOf(j57)));
            }
            ArrayList arrayList9 = (ArrayList) listT02;
            Iterator it20 = arrayList9.iterator();
            long jLongValue17 = 0;
            while (it20.hasNext()) {
                Iterator it21 = it20;
                oh5.l lVar12 = (oh5.l) it20.next();
                String str14 = str13;
                long jLongValue18 = ((Number) lVar12.f319907d).longValue();
                String str15 = str;
                Number number7 = (Number) lVar12.f319908e;
                jLongValue17 += jLongValue18 >= j48 ? number7.longValue() - ((Number) lVar12.f319907d).longValue() : number7.longValue() - j48;
                str = str15;
                it20 = it21;
                str13 = str14;
            }
            String str16 = str13;
            String str17 = str;
            float f37 = jLongValue17;
            long jC3 = fi5.d.c((f37 * 100.0f) / f36);
            if ((str6.length() == 0) && jC3 >= 90) {
                str6 = "mars";
            }
            LinkedHashMap linkedHashMap4 = linkedHashMap3;
            linkedHashMap4.put("mars-port-0", Long.valueOf(jC3));
            linkedHashMap4.put("mars-lost-min", Long.valueOf(fi5.d.c((f37 * 1.0f) / f27)));
            linkedHashMap4.put("mars-lost-cnt", Integer.valueOf(arrayList9.size()));
            int size3 = arrayList9.size();
            if (5 <= size3) {
                size3 = 5;
            }
            List listSubList3 = arrayList9.subList(0, size3);
            ArrayList arrayList10 = new ArrayList(ph5.d0.q(listSubList3, 10));
            Iterator it22 = listSubList3.iterator();
            while (it22.hasNext()) {
                oh5.l lVar13 = (oh5.l) it22.next();
                long jLongValue19 = ((Number) lVar13.f319907d).longValue();
                Iterator it23 = it22;
                Number number8 = (Number) lVar13.f319908e;
                arrayList10.add(Long.valueOf((jLongValue19 >= j48 ? number8.longValue() - ((Number) lVar13.f319907d).longValue() : number8.longValue() - j48) / j37));
                it22 = it23;
            }
            linkedHashMap4.put("mars-lost-lst", ph5.n0.Q0(arrayList10));
            StringBuilder sb10 = new StringBuilder("mars bounded: lostMin=");
            Iterator it24 = arrayList9.iterator();
            long jLongValue20 = 0;
            while (it24.hasNext()) {
                Iterator it25 = it24;
                oh5.l lVar14 = (oh5.l) it24.next();
                LinkedHashMap linkedHashMap5 = linkedHashMap4;
                long jLongValue21 = ((Number) lVar14.f319907d).longValue();
                String str18 = str12;
                long jLongValue22 = ((Number) lVar14.f319908e).longValue();
                jLongValue20 += (jLongValue21 >= j48 ? jLongValue22 - ((Number) lVar14.f319907d).longValue() : jLongValue22 - j48) / j37;
                linkedHashMap4 = linkedHashMap5;
                it24 = it25;
                str12 = str18;
            }
            String str19 = str12;
            LinkedHashMap linkedHashMap6 = linkedHashMap4;
            sb10.append(jLongValue20);
            sb10.append(str4);
            sb10.append(arrayList9.size());
            sb10.append(str2);
            List<oh5.l> listV03 = ph5.n0.v0(listT02);
            ArrayList arrayList11 = new ArrayList(ph5.d0.q(listV03, 10));
            for (oh5.l lVar15 : listV03) {
                StringBuilder sb11 = new StringBuilder();
                sb11.append((String) p3Var.apply(lVar15.f319908e));
                sb11.append("\t-\t");
                Object obj5 = lVar15.f319907d;
                sb11.append((String) p3Var.apply(obj5));
                String str20 = str19;
                sb11.append(str20);
                long jLongValue23 = ((Number) obj5).longValue();
                long jLongValue24 = ((Number) lVar15.f319908e).longValue();
                sb11.append((jLongValue23 >= j48 ? jLongValue24 - ((Number) obj5).longValue() : jLongValue24 - j48) / j37);
                sb11.append(str17);
                arrayList11.add(sb11.toString());
                str19 = str20;
            }
            String str21 = str19;
            sb10.append(ph5.n0.e0(ph5.n0.Q0(arrayList11), "\n - ", null, null, 0, null, null, 62, null));
            com.tencent.mm.sdk.platformtools.m2.s(str16, sb10.toString(), null);
            List<oh5.l> accHibernateList = accProcLifeStats2.getAccHibernateList();
            ArrayList arrayList12 = new ArrayList();
            for (Object obj6 : accHibernateList) {
                oh5.l lVar16 = (oh5.l) obj6;
                if (((Number) lVar16.f319907d).longValue() >= j48 || ((Number) lVar16.f319908e).longValue() >= j48) {
                    arrayList12.add(obj6);
                }
            }
            List listQ02 = ph5.n0.Q0(arrayList12);
            Iterator it26 = listQ02.iterator();
            long jLongValue25 = 0;
            while (it26.hasNext()) {
                oh5.l lVar17 = (oh5.l) it26.next();
                Iterator it27 = it26;
                jLongValue25 += ((Number) lVar17.f319907d).longValue() >= j48 ? ((Number) lVar17.f319908e).longValue() - ((Number) lVar17.f319907d).longValue() : ((Number) lVar17.f319908e).longValue() - j48;
                it26 = it27;
            }
            float f38 = jLongValue25;
            long jC4 = fi5.d.c((100.0f * f38) / f36);
            if ((str6.length() == 0) && jC4 >= 90) {
                str6 = "doze";
            }
            linkedHashMap6.put("doze-port-0", Long.valueOf(jC4));
            linkedHashMap6.put("doze-lost-min", Long.valueOf(fi5.d.c((f38 * 1.0f) / f27)));
            linkedHashMap6.put("doze-lost-cnt", Integer.valueOf(listQ02.size()));
            int size4 = listQ02.size();
            if (5 <= size4) {
                size4 = 5;
            }
            List<oh5.l> listSubList4 = listQ02.subList(0, size4);
            ArrayList arrayList13 = new ArrayList(ph5.d0.q(listSubList4, 10));
            for (oh5.l lVar18 : listSubList4) {
                arrayList13.add(Long.valueOf((((Number) lVar18.f319907d).longValue() >= j48 ? ((Number) lVar18.f319908e).longValue() - ((Number) lVar18.f319907d).longValue() : ((Number) lVar18.f319908e).longValue() - j48) / j37));
            }
            linkedHashMap6.put("doze-lost-lst", ph5.n0.Q0(arrayList13));
            StringBuilder sb12 = new StringBuilder("hibernate bounded: lostMin=");
            Iterator it28 = listQ02.iterator();
            long jLongValue26 = 0;
            while (it28.hasNext()) {
                oh5.l lVar19 = (oh5.l) it28.next();
                Iterator it29 = it28;
                jLongValue26 += (((Number) lVar19.f319907d).longValue() >= j48 ? ((Number) lVar19.f319908e).longValue() - ((Number) lVar19.f319907d).longValue() : ((Number) lVar19.f319908e).longValue() - j48) / j37;
                it28 = it29;
            }
            sb12.append(jLongValue26);
            sb12.append(str4);
            sb12.append(listQ02.size());
            sb12.append(str2);
            List<oh5.l> listV04 = ph5.n0.v0(listQ02);
            ArrayList arrayList14 = new ArrayList(ph5.d0.q(listV04, 10));
            for (oh5.l lVar20 : listV04) {
                StringBuilder sb13 = new StringBuilder();
                sb13.append((String) p3Var.apply(lVar20.f319908e));
                sb13.append("\t-\t");
                Object obj7 = lVar20.f319907d;
                sb13.append((String) p3Var.apply(obj7));
                sb13.append(str21);
                long jLongValue27 = ((Number) obj7).longValue();
                Number number9 = (Number) lVar20.f319908e;
                sb13.append((jLongValue27 >= j48 ? number9.longValue() - ((Number) obj7).longValue() : number9.longValue() - j48) / j37);
                sb13.append(str17);
                arrayList14.add(sb13.toString());
            }
            sb12.append(ph5.n0.e0(ph5.n0.Q0(arrayList14), "\n - ", null, null, 0, null, null, 62, null));
            com.tencent.mm.sdk.platformtools.m2.s(str16, sb12.toString(), null);
            linkedHashMap6.put("standby-addMsgGroupCount", Integer.valueOf(accProcLifeStats2.getAccMainProcStandByAddNsgGroup().keySet().size()));
            Iterator<T> it30 = accProcLifeStats2.getAccMainProcStandByAddNsgGroup().values().iterator();
            int size5 = 0;
            while (it30.hasNext()) {
                size5 += ((List) it30.next()).size();
            }
            linkedHashMap6.put("standby-addMsgCount", Integer.valueOf(size5));
            linkedHashMap6.put("start-push-count", Long.valueOf(accProcLifeStats2.getAccStartsCount()));
            linkedHashMap6.put("exit-push-count", Long.valueOf(accProcLifeStats2.getAccExitCount()));
            linkedHashMap6.put("exit-push-duringMin", Long.valueOf(accProcLifeStats2.getAccExitDuringMs() / j37));
            gl0.t tVar = gl0.t0.f254211j;
            gl0.t0 t0Var2 = gl0.t0.f254212k;
            String PROCESS_MAIN = z9.f182649a;
            kotlin.jvm.internal.o.f(PROCESS_MAIN, "PROCESS_MAIN");
            AccProcLifeStats accProcLifeStatsL2 = t0Var2.l(PROCESS_MAIN);
            if (accProcLifeStatsL2 != null) {
                linkedHashMap6.put("start-main-count", Long.valueOf(accProcLifeStatsL2.getAccStartsCount()));
                linkedHashMap6.put("exit-main-count", Long.valueOf(accProcLifeStatsL2.getAccExitCount()));
                linkedHashMap6.put("exit-main-duringMin", Long.valueOf(accProcLifeStatsL2.getAccExitDuringMs() / j37));
            }
            ((gl0.m) ((sg.k) bv4.n0.c(sg.k.class))).getClass();
            long j58 = com.tencent.mm.sdk.platformtools.r4.G().getLong("battery-accstats-lastreportms", 0L);
            if (j58 > 0) {
                long j59 = (j57 - j58) / j37;
                linkedHashMap6.put("report-agoMin", Long.valueOf(j59));
                if (j59 >= j38) {
                    if (str6.length() == 0) {
                        str6 = Platform.UNKNOWN;
                    }
                    t0Var2.i().collectMsgNotifyAttribution(str6);
                }
            }
            com.tencent.mm.sdk.platformtools.m2.s(str16, "longMsgNotifyDispatch:" + j17 + ", costSrv=" + j19 + '-' + j18 + '=' + j38 + "min, costLocal=" + j39 + "min, diffMs=" + this.f63696i + "ms, costNotify=" + j16 + "min, syncNum=" + this.f63697m, null);
            zn.a.a(1, "longMsgNotifyDispatch", null, linkedHashMap6, String.valueOf(j38), String.valueOf(j39), String.valueOf(this.f63696i), String.valueOf(j16), String.valueOf(this.f63697m));
        }
    }
}
