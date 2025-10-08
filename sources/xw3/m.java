package xw3;

import bv4.n0;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import wq4.q84;
import wq4.r50;

/* loaded from: classes4.dex */
public final class m {

    /* renamed from: b, reason: collision with root package name */
    public static f f427996b;

    /* renamed from: f, reason: collision with root package name */
    public static int f428000f;

    /* renamed from: g, reason: collision with root package name */
    public static int f428001g;

    /* renamed from: h, reason: collision with root package name */
    public static int f428002h;

    /* renamed from: i, reason: collision with root package name */
    public static int f428003i;

    /* renamed from: j, reason: collision with root package name */
    public static boolean f428004j;

    /* renamed from: a, reason: collision with root package name */
    public static final m f427995a = new m();

    /* renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f427997c = new ConcurrentHashMap();

    /* renamed from: d, reason: collision with root package name */
    public static final ConcurrentHashMap f427998d = new ConcurrentHashMap();

    /* renamed from: e, reason: collision with root package name */
    public static final HashSet f427999e = new HashSet();

    /* renamed from: k, reason: collision with root package name */
    public static final pf0.a f428005k = new i();

    public static final /* synthetic */ int a() {
        SnsMethodCalculate.markStartTimeMs("access$getMaxKaraTimeStamp$p", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
        int i16 = f428000f;
        SnsMethodCalculate.markEndTimeMs("access$getMaxKaraTimeStamp$p", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
        return i16;
    }

    public static final /* synthetic */ int b() {
        SnsMethodCalculate.markStartTimeMs("access$getMinKaraTimeStamp$p", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
        int i16 = f428001g;
        SnsMethodCalculate.markEndTimeMs("access$getMinKaraTimeStamp$p", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
        return i16;
    }

    public static final void c(m mVar, ArrayList arrayList, boolean z16, c cVar) {
        SnsMethodCalculate.markStartTimeMs("access$setSnsInfoToPredict", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
        mVar.getClass();
        SnsMethodCalculate.markStartTimeMs("setSnsInfoToPredict", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
        m2.j("MicroMsg.SnsKaraOptionConfig", "setSnsInfoToPredict >> " + arrayList.size(), null);
        if (arrayList.isEmpty()) {
            SnsMethodCalculate.markEndTimeMs("setSnsInfoToPredict", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
        } else {
            ArrayList arrayList2 = new ArrayList(arrayList);
            ArrayList arrayList3 = new ArrayList();
            SnsMethodCalculate.markStartTimeMs("getWsExptConfig", "com.tencent.mm.plugin.sns.model.config.SnsVideoOptionConfig");
            boolean zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_sns_ws_small_win_video_enable_v2, true);
            m2.j("MicroMsg.SnsVideoOptionConfig", "getWsExptConfig >> " + zNa, null);
            SnsMethodCalculate.markEndTimeMs("getWsExptConfig", "com.tencent.mm.plugin.sns.model.config.SnsVideoOptionConfig");
            m2.j("MicroMsg.SnsKaraOptionConfig", "setSnsInfoToPredict >> " + arrayList2.size() + ", " + zNa + ", " + z16, null);
            StringBuilder sb6 = new StringBuilder("after check ");
            sb6.append(arrayList2.size());
            m2.j("MicroMsg.SnsKaraOptionConfig", sb6.toString(), null);
            Iterator it = arrayList2.iterator();
            while (true) {
                boolean z17 = false;
                if (!it.hasNext()) {
                    break;
                }
                SnsInfo snsInfo = (SnsInfo) it.next();
                ConcurrentHashMap concurrentHashMap = f427997c;
                if (z16 && concurrentHashMap.containsKey(snsInfo.getSnsId())) {
                    z17 = true;
                }
                if (z17) {
                    m2.j("MicroMsg.SnsKaraOptionConfig", "isPredicted >> " + snsInfo.getSnsId(), null);
                } else {
                    m mVar2 = f427995a;
                    kotlin.jvm.internal.o.d(snsInfo);
                    if (mVar2.d(snsInfo, zNa)) {
                        String snsId = snsInfo.getSnsId();
                        kotlin.jvm.internal.o.f(snsId, "getSnsId(...)");
                        concurrentHashMap.put(snsId, new a(b.f427974e, 0L, 0L));
                        arrayList3.add(snsInfo);
                    }
                }
            }
            m2.j("MicroMsg.SnsKaraOptionConfig", "setSnsInfoToPredict >> after deal targetList size : " + arrayList3.size(), null);
            f fVar = f427996b;
            if (fVar == null) {
                m2.e("MicroMsg.SnsKaraOptionConfig", "setSnsInfoToPredict >> but callback is null", null);
                SnsMethodCalculate.markEndTimeMs("setSnsInfoToPredict", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
            } else {
                ArrayList arrayListA = ((ag0.a) fVar).a(arrayList3);
                m2.j("MicroMsg.SnsKaraOptionConfig", "setSnsInfoToPredict >> " + Integer.valueOf(arrayListA.size()), null);
                if (!arrayList3.isEmpty()) {
                    int type = cVar.getType();
                    if (type == c.f427980e.getType()) {
                        f428002h = ((SnsInfo) ph5.n0.V(arrayList3)).getCreateTime();
                        f428003i = ((SnsInfo) ph5.n0.g0(arrayList3)).getCreateTime();
                    } else if (type == c.f427981f.getType()) {
                        f428000f = ((SnsInfo) ph5.n0.V(arrayList3)).getCreateTime();
                    } else if (type == c.f427982g.getType()) {
                        f428001g = ((SnsInfo) ph5.n0.g0(arrayList3)).getCreateTime();
                    }
                }
                if (!(arrayListA.isEmpty())) {
                    pf0.c.a(arrayListA, f428005k);
                }
                SnsMethodCalculate.markEndTimeMs("setSnsInfoToPredict", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
            }
        }
        SnsMethodCalculate.markEndTimeMs("access$setSnsInfoToPredict", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
    }

    public final boolean d(SnsInfo snsInfo, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("checkIsNeedToPredict", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
        kotlin.jvm.internal.o.g(snsInfo, "snsInfo");
        m2.j("MicroMsg.SnsKaraOptionConfig", "checkIsNeedToPredict >> " + snsInfo.getSnsId() + ", wsConfig: " + z16, null);
        TimeLineObject timeLine = snsInfo.getTimeLine();
        kotlin.jvm.internal.o.f(timeLine, "getTimeLine(...)");
        r50 r50Var = timeLine.ContentObj;
        LinkedList linkedList = r50Var != null ? r50Var.f408750h : null;
        q84 q84Var = !(linkedList == null || linkedList.isEmpty()) ? (q84) linkedList.get(0) : null;
        if (q84Var == null) {
            SnsMethodCalculate.markEndTimeMs("checkIsNeedToPredict", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
            return false;
        }
        if (snsInfo.isAd() || q84Var.N) {
            m2.j("MicroMsg.SnsKaraOptionConfig", "checkIsNeedToPredict >> snsId:" + snsInfo.getSnsId() + " is ad", null);
            SnsMethodCalculate.markEndTimeMs("checkIsNeedToPredict", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
            return false;
        }
        if (q84Var.R * 1000 <= q64.a.f333490g) {
            m2.j("MicroMsg.SnsKaraOptionConfig", "checkIsNeedToPredict >> snsId:" + snsInfo.getSnsId() + " is toLow", null);
            SnsMethodCalculate.markEndTimeMs("checkIsNeedToPredict", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
            return false;
        }
        if (snsInfo.getUserName().equals(l4.lb())) {
            m2.j("MicroMsg.SnsKaraOptionConfig", "checkIsNeedToPredict >> snsId:" + snsInfo.getSnsId() + " is self", null);
            SnsMethodCalculate.markEndTimeMs("checkIsNeedToPredict", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
            return false;
        }
        com.tencent.mm.protobuf.f from = new SnsObject().parseFrom(snsInfo.field_attrBuf);
        kotlin.jvm.internal.o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.SnsObject");
        if (((SnsObject) from).WeiShangVideoSourceType == 1) {
            SnsMethodCalculate.markStartTimeMs("getWsExptConfig", "com.tencent.mm.plugin.sns.model.config.SnsVideoOptionConfig");
            boolean zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_sns_ws_small_win_video_enable_v2, true);
            m2.j("MicroMsg.SnsVideoOptionConfig", "getWsExptConfig >> " + zNa, null);
            SnsMethodCalculate.markEndTimeMs("getWsExptConfig", "com.tencent.mm.plugin.sns.model.config.SnsVideoOptionConfig");
            if (zNa) {
                q84Var.U = "V4";
                m2.j("MicroMsg.SnsKaraOptionConfig", "checkIsNeedToPredict >> snsId:" + snsInfo.getSnsId() + " mediaId:" + q84Var.f408099d + " no to predict for weiShang", null);
                SnsMethodCalculate.markEndTimeMs("checkIsNeedToPredict", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
                return false;
            }
        }
        ConcurrentHashMap concurrentHashMap = f427998d;
        String Id = q84Var.f408099d;
        kotlin.jvm.internal.o.f(Id, "Id");
        String snsId = snsInfo.getSnsId();
        kotlin.jvm.internal.o.f(snsId, "getSnsId(...)");
        concurrentHashMap.put(Id, snsId);
        SnsMethodCalculate.markEndTimeMs("checkIsNeedToPredict", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
        return true;
    }

    public final a e(String snsId) {
        b bVar;
        SnsMethodCalculate.markStartTimeMs("getPredictTypeBySnsId", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
        kotlin.jvm.internal.o.g(snsId, "snsId");
        a aVar = (a) f427997c.get(snsId);
        StringBuilder sb6 = new StringBuilder("getPredictTypeBySnsId >> ");
        sb6.append(snsId);
        sb6.append(", ");
        if (aVar != null) {
            SnsMethodCalculate.markStartTimeMs("getPredictType", "com.tencent.mm.plugin.sns.model.config.KaraPredictItem");
            bVar = aVar.f427971a;
            SnsMethodCalculate.markEndTimeMs("getPredictType", "com.tencent.mm.plugin.sns.model.config.KaraPredictItem");
        } else {
            bVar = null;
        }
        sb6.append(bVar);
        m2.j("MicroMsg.SnsKaraOptionConfig", sb6.toString(), null);
        SnsMethodCalculate.markEndTimeMs("getPredictTypeBySnsId", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
        return aVar;
    }

    public final void f(SnsInfo snsInfo) {
        ArrayList arrayListA;
        SnsMethodCalculate.markStartTimeMs("setNetSceneSnsInfoToPredict", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
        kotlin.jvm.internal.o.g(snsInfo, "snsInfo");
        o oVar = o.f428008a;
        if (oVar.a()) {
            boolean z16 = true;
            if (oVar.c() == 1) {
                boolean zD = oVar.d();
                boolean zD2 = d(snsInfo, zD);
                m2.j("MicroMsg.SnsKaraOptionConfig", "setPreSnsInfoToPredict >> " + zD + ", " + snsInfo.getSnsId() + ", " + zD2, null);
                if (zD2) {
                    f fVar = f427996b;
                    if (fVar == null) {
                        m2.e("MicroMsg.SnsKaraOptionConfig", "setSnsInfoToPredict >> but callback is null", null);
                        SnsMethodCalculate.markEndTimeMs("setNetSceneSnsInfoToPredict", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
                        return;
                    }
                    if (fVar != null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(snsInfo);
                        arrayListA = ((ag0.a) fVar).a(arrayList);
                    } else {
                        arrayListA = null;
                    }
                    StringBuilder sb6 = new StringBuilder("setSnsInfoToPredict >> ");
                    sb6.append(arrayListA != null ? Integer.valueOf(arrayListA.size()) : null);
                    m2.j("MicroMsg.SnsKaraOptionConfig", sb6.toString(), null);
                    if (arrayListA != null && !arrayListA.isEmpty()) {
                        z16 = false;
                    }
                    if (!z16) {
                        pf0.c.a(arrayListA, f428005k);
                    }
                }
                SnsMethodCalculate.markEndTimeMs("setNetSceneSnsInfoToPredict", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
                return;
            }
        }
        m2.j("MicroMsg.SnsKaraOptionConfig", "setPreSnsInfoToPredict >> is no to predict", null);
        SnsMethodCalculate.markEndTimeMs("setNetSceneSnsInfoToPredict", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
    }
}
