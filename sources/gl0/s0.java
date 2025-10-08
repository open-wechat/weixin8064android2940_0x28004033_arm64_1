package gl0;

import android.os.Process;
import com.tencent.mm.feature.performance.r4;
import com.tencent.mm.matrix.battery.accumulate.acc.AccProcLifeStats;
import com.tencent.mm.sdk.platformtools.g7;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public final class s0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f254198d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Map f254199e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f254200f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AccProcLifeStats f254201g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f254202h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f254203i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(long j16, Map map, long j17, AccProcLifeStats accProcLifeStats, t0 t0Var, long j18, long j19) {
        super(1);
        this.f254198d = j16;
        this.f254199e = map;
        this.f254200f = j17;
        this.f254201g = accProcLifeStats;
        this.f254202h = j18;
        this.f254203i = j19;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        long jC;
        long jC2;
        long jC3;
        long jLongValue;
        long j16;
        long jLongValue2;
        long j17;
        int i16;
        long jLongValue3;
        long jLongValue4;
        long jLongValue5;
        long j18;
        AccProcLifeStats it = (AccProcLifeStats) obj;
        kotlin.jvm.internal.o.g(it, "it");
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(this.f254198d);
        Integer numValueOf = Integer.valueOf(calendar.get(11));
        Map map = this.f254199e;
        map.put("report-fromHr", numValueOf);
        map.put("report-periodHr", Long.valueOf(this.f254200f));
        map.put("usr-id", Integer.valueOf(g7.b()));
        String strC = g7.c(com.tencent.mm.sdk.platformtools.a3.f181960a);
        kotlin.jvm.internal.o.f(strC, "getAppUserInfo(...)");
        map.put("usr-info", strC);
        map.put("usr-profile", g7.a(com.tencent.mm.sdk.platformtools.a3.f181960a));
        String strGa = ((r4) ((lf3.h) bv4.n0.c(lf3.h.class))).ga();
        kotlin.jvm.internal.o.f(strGa, "getProcRecycleCfg(...)");
        map.put("report-cfg", strGa);
        w1 w1Var = a3.f254075d;
        map.put("report-supported", Boolean.valueOf(w1Var.a().m()));
        AccProcLifeStats accProcLifeStats = this.f254201g;
        map.put("report-aliveCount", Long.valueOf(accProcLifeStats.getAccCheckAliveCount()));
        map.put("report-suicideMin", Integer.valueOf(w1Var.a().e()));
        map.put("report-suicideMode", Integer.valueOf(w1Var.a().n()));
        map.put("report-pullMainProc", Boolean.FALSE);
        map.put("report-nonSplash", Boolean.valueOf(com.tencent.mm.sdk.platformtools.r4.G().getInt("battery-accproclife-last-non-splash", 0) == Process.myPid()));
        AccProcLifeStats accProcLifeStatsB = hl0.f0.b(z9.f182650b);
        if (accProcLifeStatsB == null) {
            accProcLifeStatsB = new AccProcLifeStats();
        }
        map.put("standby-count", Long.valueOf(accProcLifeStatsB.getAccMainProcStandByCount()));
        long accMainProcStandbyMs = accProcLifeStatsB.getAccMainProcStandbyMs();
        long j19 = CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
        map.put("standby-minute", Long.valueOf(accMainProcStandbyMs / j19));
        map.put("standby-dataPushCount", Long.valueOf(accProcLifeStatsB.getAccMainProcStandByMsgCount()));
        map.put("all-voipCount", Long.valueOf(accProcLifeStatsB.getAccAllVoipCount()));
        map.put("standby-voipCount", Long.valueOf(accProcLifeStatsB.getAccMainProcStandByVoipCount()));
        long size = 0;
        while (accProcLifeStatsB.getAccMainProcStandByAddNsgGroup().values().iterator().hasNext()) {
            size += r7.next().size();
        }
        map.put("standby-addMsgGroupCount", Integer.valueOf(accProcLifeStatsB.getAccMainProcStandByAddNsgGroup().keySet().size()));
        map.put("standby-addMsgCount", Long.valueOf(size));
        map.put("push-ready-cnt", Long.valueOf(accProcLifeStatsB.getAccPushStartUpCount()));
        map.put("push-ready-avg", Long.valueOf(accProcLifeStatsB.getAccPushStartUpAvgCostMs()));
        List<oh5.l> accProcSate = accProcLifeStatsB.getAccProcSate();
        long jLongValue6 = 0;
        for (oh5.l lVar : accProcSate) {
            jLongValue6 += ((Number) lVar.f319908e).longValue() - ((Number) lVar.f319907d).longValue();
        }
        float f16 = jLongValue6;
        float f17 = this.f254202h;
        map.put("push-port-0", Long.valueOf(fi5.d.c((f16 * 100.0f) / f17)));
        float f18 = CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
        map.put("push-lost-min", Long.valueOf(fi5.d.c((f16 * 1.0f) / f18)));
        map.put("push-lost-cnt", Integer.valueOf(accProcSate.size()));
        int size2 = accProcSate.size();
        if (5 <= size2) {
            size2 = 5;
        }
        List<oh5.l> listSubList = accProcSate.subList(0, size2);
        ArrayList arrayList = new ArrayList(ph5.d0.q(listSubList, 10));
        for (oh5.l lVar2 : listSubList) {
            arrayList.add(Long.valueOf((((Number) lVar2.f319908e).longValue() - ((Number) lVar2.f319907d).longValue()) / j19));
        }
        map.put("push-lost-lst", ph5.n0.Q0(arrayList));
        List<oh5.l> accHibernateList = accProcLifeStatsB.getAccHibernateList();
        long jLongValue7 = 0;
        for (oh5.l lVar3 : accHibernateList) {
            jLongValue7 += ((Number) lVar3.f319908e).longValue() - ((Number) lVar3.f319907d).longValue();
        }
        float f19 = jLongValue7;
        map.put("doze-port-0", Long.valueOf(fi5.d.c((f19 * 100.0f) / f17)));
        map.put("doze-lost-min", Long.valueOf(fi5.d.c((f19 * 1.0f) / f18)));
        map.put("doze-lost-cnt", Integer.valueOf(accHibernateList.size()));
        int size3 = accHibernateList.size();
        if (5 <= size3) {
            size3 = 5;
        }
        List<oh5.l> listSubList2 = accHibernateList.subList(0, size3);
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(listSubList2, 10));
        for (oh5.l lVar4 : listSubList2) {
            arrayList2.add(Long.valueOf((((Number) lVar4.f319908e).longValue() - ((Number) lVar4.f319907d).longValue()) / j19));
        }
        map.put("doze-lost-lst", ph5.n0.Q0(arrayList2));
        List listT0 = ph5.n0.T0(accProcLifeStatsB.getAccNetworkState());
        boolean z16 = accProcLifeStatsB.getLastNetworkState() != null;
        long j26 = this.f254203i;
        if (z16) {
            oh5.l lastNetworkState = accProcLifeStatsB.getLastNetworkState();
            kotlin.jvm.internal.o.d(lastNetworkState);
            ((ArrayList) listT0).add(new oh5.l(lastNetworkState.f319908e, Long.valueOf(j26)));
        }
        ArrayList arrayList3 = (ArrayList) listT0;
        Iterator it5 = arrayList3.iterator();
        long jLongValue8 = 0;
        while (it5.hasNext()) {
            oh5.l lVar5 = (oh5.l) it5.next();
            jLongValue8 += ((Number) lVar5.f319908e).longValue() - ((Number) lVar5.f319907d).longValue();
        }
        float f26 = jLongValue8;
        map.put("net-port-0", Long.valueOf(fi5.d.c((f26 * 100.0f) / f17)));
        map.put("net-lost-min", Long.valueOf(fi5.d.c((f26 * 1.0f) / f18)));
        map.put("net-lost-cnt", Integer.valueOf(arrayList3.size()));
        int size4 = arrayList3.size();
        if (5 <= size4) {
            size4 = 5;
        }
        List<oh5.l> listSubList3 = arrayList3.subList(0, size4);
        ArrayList arrayList4 = new ArrayList(ph5.d0.q(listSubList3, 10));
        for (oh5.l lVar6 : listSubList3) {
            arrayList4.add(Long.valueOf((((Number) lVar6.f319908e).longValue() - ((Number) lVar6.f319907d).longValue()) / j19));
        }
        map.put("net-lost-lst", ph5.n0.Q0(arrayList4));
        List listT02 = ph5.n0.T0(accProcLifeStatsB.getAccMarsState());
        if (accProcLifeStatsB.getLastMarsState() != null) {
            oh5.l lastMarsState = accProcLifeStatsB.getLastMarsState();
            kotlin.jvm.internal.o.d(lastMarsState);
            ((ArrayList) listT02).add(new oh5.l(lastMarsState.f319908e, Long.valueOf(j26)));
        }
        ArrayList arrayList5 = (ArrayList) listT02;
        Iterator it6 = arrayList5.iterator();
        long jLongValue9 = 0;
        while (it6.hasNext()) {
            oh5.l lVar7 = (oh5.l) it6.next();
            jLongValue9 += ((Number) lVar7.f319908e).longValue() - ((Number) lVar7.f319907d).longValue();
        }
        float f27 = jLongValue9;
        map.put("mars-port-0", Long.valueOf(fi5.d.c((f27 * 100.0f) / f17)));
        map.put("mars-lost-min", Long.valueOf(fi5.d.c((f27 * 1.0f) / f18)));
        map.put("mars-lost-cnt", Integer.valueOf(arrayList5.size()));
        int size5 = arrayList5.size();
        if (5 <= size5) {
            size5 = 5;
        }
        List<oh5.l> listSubList4 = arrayList5.subList(0, size5);
        ArrayList arrayList6 = new ArrayList(ph5.d0.q(listSubList4, 10));
        for (oh5.l lVar8 : listSubList4) {
            arrayList6.add(Long.valueOf((((Number) lVar8.f319908e).longValue() - ((Number) lVar8.f319907d).longValue()) / j19));
        }
        map.put("mars-lost-lst", ph5.n0.Q0(arrayList6));
        map.put("bg-during-cnt", Long.valueOf(accProcLifeStats.getAccBgCount()));
        map.put("bg-during-avg", Long.valueOf(accProcLifeStats.getAccBgAvgDuringMs()));
        map.put("notify-cost-cnt", Long.valueOf(accProcLifeStats.getAccNotifyDispatchCount()));
        map.put("notify-cost-avg", Long.valueOf(accProcLifeStats.getAccNotifyDispatchAvgCostMs()));
        if (accProcLifeStats.getAccVoipInviteCostList().isEmpty()) {
            jC = 0;
        } else {
            List<oh5.l> accVoipInviteCostList = accProcLifeStats.getAccVoipInviteCostList();
            ArrayList arrayList7 = new ArrayList(ph5.d0.q(accVoipInviteCostList, 10));
            for (oh5.l lVar9 : accVoipInviteCostList) {
                arrayList7.add(Long.valueOf(((Number) lVar9.f319907d).longValue() + ((Number) lVar9.f319908e).longValue()));
            }
            jC = fi5.d.c(ph5.n0.K(ph5.n0.Q0(arrayList7)));
        }
        map.put("voip-cost-avg", Long.valueOf(jC));
        if (accProcLifeStats.getAccVoipInviteCostList().isEmpty()) {
            jC2 = 0;
        } else {
            List<oh5.l> accVoipInviteCostList2 = accProcLifeStats.getAccVoipInviteCostList();
            ArrayList arrayList8 = new ArrayList(ph5.d0.q(accVoipInviteCostList2, 10));
            Iterator<T> it7 = accVoipInviteCostList2.iterator();
            while (it7.hasNext()) {
                arrayList8.add(Long.valueOf(((Number) ((oh5.l) it7.next()).f319907d).longValue()));
            }
            jC2 = fi5.d.c(ph5.n0.K(ph5.n0.Q0(arrayList8)));
        }
        map.put("voip-costDsp-avg", Long.valueOf(jC2));
        if (accProcLifeStats.getAccVoipInviteCostList().isEmpty()) {
            jC3 = 0;
        } else {
            List<oh5.l> accVoipInviteCostList3 = accProcLifeStats.getAccVoipInviteCostList();
            ArrayList arrayList9 = new ArrayList(ph5.d0.q(accVoipInviteCostList3, 10));
            Iterator<T> it8 = accVoipInviteCostList3.iterator();
            while (it8.hasNext()) {
                arrayList9.add(Long.valueOf(((Number) ((oh5.l) it8.next()).f319908e).longValue()));
            }
            jC3 = fi5.d.c(ph5.n0.K(ph5.n0.Q0(arrayList9)));
        }
        map.put("voip-costHdl-avg", Long.valueOf(jC3));
        map.put("notify-msg-cnt", accProcLifeStats.getAccMsgNotifyCost().f319907d);
        map.put("notify-msg-avg", accProcLifeStats.getAccMsgNotifyCost().f319908e);
        for (Map.Entry<Integer, Integer> entry : accProcLifeStats.getAccMsgNotifyCostLevel().entrySet()) {
            map.put("notify-msg-l" + entry.getKey().intValue(), entry.getValue());
        }
        oh5.l lVar10 = new oh5.l("", 0);
        for (Map.Entry<String, Integer> entry2 : accProcLifeStats.getAccMsgNotifyAttrs().entrySet()) {
            map.put("notify-msgAttr-" + entry2.getKey(), entry2.getValue());
            if (entry2.getValue().intValue() > ((Number) lVar10.f319908e).intValue()) {
                lVar10 = new oh5.l(entry2.getKey(), entry2.getValue());
            }
        }
        map.put("notify-msgAttr-top", lVar10.f319907d);
        List listT03 = ph5.n0.T0(accProcLifeStats.getAccKernelStartUpCostList());
        ArrayList arrayList10 = (ArrayList) listT03;
        int size6 = arrayList10.size();
        if (size6 > 0) {
            ph5.g0.t(listT03, l0.f254130d);
            jLongValue = ((Number) arrayList10.get(0)).longValue();
            long jLongValue10 = ((Number) arrayList10.get(size6 / 2)).longValue();
            jLongValue2 = ((Number) arrayList10.get(size6 - 1)).longValue();
            Iterator it9 = arrayList10.iterator();
            long jLongValue11 = 0;
            while (it9.hasNext()) {
                jLongValue11 += ((Number) it9.next()).longValue();
            }
            j17 = jLongValue11 / size6;
            j16 = jLongValue10;
        } else {
            jLongValue = 0;
            j16 = 0;
            jLongValue2 = 0;
            j17 = 0;
        }
        map.put("report-startUpCnt", Integer.valueOf(size6));
        map.put("report-startUpAvg", Long.valueOf(j17));
        map.put("report-startUpMax", Long.valueOf(jLongValue2));
        map.put("report-startUpMid", Long.valueOf(j16));
        map.put("report-startUpMin", Long.valueOf(jLongValue));
        List listT04 = ph5.n0.T0(accProcLifeStats.getAccRecycleCostList());
        ArrayList arrayList11 = (ArrayList) listT04;
        int size7 = arrayList11.size();
        if (size7 > 0) {
            ph5.g0.t(listT04, m0.f254140d);
            i16 = 0;
            jLongValue3 = ((Number) arrayList11.get(0)).longValue();
            jLongValue4 = ((Number) arrayList11.get(size7 / 2)).longValue();
            jLongValue5 = ((Number) arrayList11.get(size7 - 1)).longValue();
            Iterator it10 = arrayList11.iterator();
            long jLongValue12 = 0;
            while (it10.hasNext()) {
                jLongValue12 += ((Number) it10.next()).longValue();
            }
            j18 = jLongValue12 / size7;
        } else {
            i16 = 0;
            jLongValue3 = 0;
            jLongValue4 = 0;
            jLongValue5 = 0;
            j18 = 0;
        }
        map.put("recycle-cost-cnt", Integer.valueOf(size7));
        map.put("recycle-cost-avg", Long.valueOf(j18));
        map.put("recycle-cost-max", Long.valueOf(jLongValue5));
        map.put("recycle-cost-mid", Long.valueOf(jLongValue4));
        map.put("recycle-cost-min", Long.valueOf(jLongValue3));
        map.put("dead-main-count", Long.valueOf(accProcLifeStats.getAccDeadCount()));
        map.put("dead-main-during", Long.valueOf(accProcLifeStats.getAccDeadDuringMs()));
        map.put("dead-continuous-count", Long.valueOf(accProcLifeStats.getAccContinuousRecycleCount()));
        for (Map.Entry entry3 : ((LinkedHashMap) dh.m.B(accProcLifeStats.getAccRecycleGroup(), n0.f254145d)).entrySet()) {
            int iIntValue = ((Number) entry3.getKey()).intValue();
            map.put("recycle-from-" + iIntValue, Long.valueOf(((Number) entry3.getValue()).longValue()));
        }
        int i17 = i16;
        int i18 = i17;
        for (Map.Entry entry4 : ((LinkedHashMap) dh.m.B(accProcLifeStats.getAccPullUpGroup(), o0.f254152d)).entrySet()) {
            String str = (String) entry4.getKey();
            int iIntValue2 = ((Number) entry4.getValue()).intValue();
            StringBuilder sb6 = new StringBuilder("pull-top-");
            i18++;
            sb6.append(i18);
            map.put(sb6.toString(), str);
            map.put("pull-of-" + str, Integer.valueOf(iIntValue2));
            i17 += iIntValue2;
        }
        map.put("pull-total-count", Integer.valueOf(i17));
        int i19 = i16;
        int i26 = i19;
        for (Map.Entry entry5 : ((LinkedHashMap) dh.m.B(accProcLifeStats.getAccRecycleAbortGroup(), p0.f254160d)).entrySet()) {
            String str2 = (String) entry5.getKey();
            int iIntValue3 = ((Number) entry5.getValue()).intValue();
            StringBuilder sb7 = new StringBuilder("abort-top-");
            i26++;
            sb7.append(i26);
            map.put(sb7.toString(), str2);
            map.put("abort-of-" + str2, Integer.valueOf(iIntValue3));
            i19 += iIntValue3;
        }
        map.put("abort-total-count", Integer.valueOf(i19));
        List<oh5.l> accRecycleAbortCostList = accProcLifeStats.getAccRecycleAbortCostList();
        ArrayList arrayList12 = new ArrayList(ph5.d0.q(accRecycleAbortCostList, 10));
        Iterator<T> it11 = accRecycleAbortCostList.iterator();
        while (it11.hasNext()) {
            arrayList12.add(Integer.valueOf(((Number) ((oh5.l) it11.next()).f319907d).intValue()));
        }
        double dJ = ph5.n0.J(ph5.n0.Q0(arrayList12));
        map.put("abortRetry-count-avg", Integer.valueOf(Double.isNaN(dJ) ? i16 : fi5.d.a(dJ)));
        List<oh5.l> accRecycleAbortCostList2 = accProcLifeStats.getAccRecycleAbortCostList();
        ArrayList arrayList13 = new ArrayList(ph5.d0.q(accRecycleAbortCostList2, 10));
        Iterator<T> it12 = accRecycleAbortCostList2.iterator();
        while (it12.hasNext()) {
            arrayList13.add(Long.valueOf(((Number) ((oh5.l) it12.next()).f319908e).longValue()));
        }
        double dK = ph5.n0.K(ph5.n0.Q0(arrayList13));
        map.put("abortRetry-cost-avg", Long.valueOf(Double.isNaN(dK) ? 0L : fi5.d.c(dK)));
        int i27 = i16;
        int i28 = i27;
        for (Map.Entry entry6 : ((LinkedHashMap) dh.m.B(accProcLifeStats.getAccNetRunningGroup(), q0.f254171d)).entrySet()) {
            String str3 = (String) entry6.getKey();
            int iIntValue4 = ((Number) entry6.getValue()).intValue();
            if (i28 < 5) {
                map.put("netRun-top-" + (i28 + 1), str3);
                map.put("netRun-of-" + str3, Integer.valueOf(iIntValue4));
            }
            i27 += iIntValue4;
            i28++;
        }
        map.put("netRun-total-count", Integer.valueOf(i27));
        int i29 = i16;
        for (Map.Entry entry7 : ((LinkedHashMap) dh.m.B(accProcLifeStats.getAccNetWaitingGroup(), r0.f254190d)).entrySet()) {
            String str4 = (String) entry7.getKey();
            int iIntValue5 = ((Number) entry7.getValue()).intValue();
            if (i16 < 5) {
                map.put("netWait-top-" + (i16 + 1), str4);
                map.put("netWait-of-" + str4, Integer.valueOf(iIntValue5));
            }
            i29 += iIntValue5;
            i16++;
        }
        return map.put("netWait-total-count", Integer.valueOf(i29));
    }
}
