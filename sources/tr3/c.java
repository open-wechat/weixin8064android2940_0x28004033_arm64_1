package tr3;

import android.os.SystemClock;
import com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.k;
import nz3.p;
import oh5.f0;
import ph5.n0;
import pw3.x0;
import qb3.o;
import tq3.g;
import tq3.h;

/* loaded from: classes4.dex */
public final class c implements k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f366739d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImproveDataUIC f366740e;

    public c(f fVar, ImproveDataUIC improveDataUIC) {
        this.f366739d = fVar;
        this.f366740e = improveDataUIC;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        String str;
        String str2;
        long jElapsedRealtime;
        boolean zB3;
        String str3;
        ArrayList arrayList;
        int i16;
        boolean z16;
        String str4 = "emit";
        SnsMethodCalculate.markStartTimeMs("emit", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC$observeUIRefresh$1$1");
        o oVar = (o) obj;
        SnsMethodCalculate.markStartTimeMs("emit", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC$observeUIRefresh$1$1");
        m2.j(f.C3(this.f366739d), "timeline state change: " + oVar.f335231a, null);
        int iOrdinal = oVar.f335231a.ordinal();
        ImproveDataUIC improveDataUIC = this.f366740e;
        if (iOrdinal != 0) {
            if (iOrdinal == 2) {
                g gVar = h.f366568a;
                ArrayList arrayList2 = improveDataUIC.F3().f143239o;
                SnsMethodCalculate.markStartTimeMs("updateAdRecordsFromUIChange", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
                try {
                    boolean z17 = x8.f182599a;
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                    SnsMethodCalculate.markStartTimeMs("isEnablePullSession", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC$Companion");
                    zB3 = f.B3();
                    SnsMethodCalculate.markEndTimeMs("isEnablePullSession", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC$Companion");
                    str3 = "SnsAdSession.SnsAdPullSessionManager";
                } catch (Throwable th6) {
                    th = th6;
                    str = "emit";
                }
                if (zB3) {
                    if (arrayList2 == null || arrayList2.isEmpty()) {
                        m2.j("SnsAdSession.SnsAdPullSessionManager", "updateAdRecordsFromUIChange, list empty", null);
                        SnsMethodCalculate.markEndTimeMs("updateAdRecordsFromUIChange", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
                    } else {
                        List listT0 = n0.T0(arrayList2);
                        ArrayList arrayList3 = (ArrayList) listT0;
                        int size = arrayList3.size();
                        int i17 = 0;
                        int i18 = 0;
                        while (i18 < size) {
                            p pVarK = ((pz3.a) arrayList3.get(i18)).k();
                            try {
                                if (pVarK.isAd()) {
                                    i17++;
                                    tq3.e eVar = tq3.e.f366563a;
                                    String str5 = str3;
                                    tq3.b bVarB = eVar.b(pVarK.G0());
                                    if (bVarB == null) {
                                        h.f366568a.g(23);
                                        str3 = str5;
                                        m2.e(str3, "ad no cache record, snsId=" + x0.t0(pVarK.G0()), null);
                                    } else {
                                        str3 = str5;
                                        g gVar2 = h.f366568a;
                                        String strB = gVar2.b(i18 - 1, listT0);
                                        arrayList = arrayList3;
                                        i16 = size;
                                        if (kotlin.jvm.internal.o.b(bVarB.a(), strB)) {
                                            str = str4;
                                            z16 = false;
                                        } else {
                                            StringBuilder sb6 = new StringBuilder();
                                            str = str4;
                                            sb6.append("adRecord aboveSnsId changed, snsId=");
                                            sb6.append(bVarB.e());
                                            sb6.append(", oldAboveId=");
                                            sb6.append(bVarB.a());
                                            sb6.append(", new=");
                                            sb6.append(strB);
                                            m2.j(str3, sb6.toString(), null);
                                            bVarB.f(strB);
                                            z16 = true;
                                        }
                                        String strC = gVar2.c(i18 + 1, listT0);
                                        if (!kotlin.jvm.internal.o.b(bVarB.b(), strC)) {
                                            m2.j(str3, "adRecord belowSnsId changed, snsId=" + bVarB.e() + ", oldBellowId=" + bVarB.b() + ", new=" + strC, null);
                                            bVarB.g(strC);
                                            z16 = true;
                                        }
                                        if (z16) {
                                            eVar.f(bVarB);
                                        } else {
                                            bVarB.e();
                                        }
                                        i17 = i17;
                                        i18++;
                                        arrayList3 = arrayList;
                                        size = i16;
                                        str4 = str;
                                    }
                                }
                                i18++;
                                arrayList3 = arrayList;
                                size = i16;
                                str4 = str;
                            } catch (Throwable th7) {
                                th = th7;
                                pw3.p.c("SnsAdSession_updateAdRecordsFromUIChange", th);
                                SnsMethodCalculate.markEndTimeMs("updateAdRecordsFromUIChange", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
                                str2 = str;
                                SnsMethodCalculate.markEndTimeMs(str2, "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC$observeUIRefresh$1$1");
                                f0 f0Var = f0.f319900a;
                                SnsMethodCalculate.markEndTimeMs(str2, "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC$observeUIRefresh$1$1");
                                return f0Var;
                            }
                            str = str4;
                            arrayList = arrayList3;
                            i16 = size;
                        }
                        str = str4;
                        m2.j(str3, "updateAdRecordsFromUIChange, feedList.size=" + Integer.valueOf(arrayList2.size()) + ", adCount=" + i17 + ", timeCost=" + (SystemClock.elapsedRealtime() - jElapsedRealtime), null);
                        SnsMethodCalculate.markEndTimeMs("updateAdRecordsFromUIChange", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
                    }
                } else {
                    m2.s("SnsAdSession.SnsAdPullSessionManager", "updateAdRecordsFromUIChange, isEnableSession=false", null);
                    SnsMethodCalculate.markEndTimeMs("updateAdRecordsFromUIChange", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
                }
            }
            str2 = "emit";
            SnsMethodCalculate.markEndTimeMs(str2, "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC$observeUIRefresh$1$1");
            f0 f0Var2 = f0.f319900a;
            SnsMethodCalculate.markEndTimeMs(str2, "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC$observeUIRefresh$1$1");
            return f0Var2;
        }
        str = "emit";
        SnsMethodCalculate.markStartTimeMs("access$adConsecutiveCheck", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
        SnsMethodCalculate.markStartTimeMs("adConsecutiveCheck", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
        SnsMethodCalculate.markStartTimeMs("isEnableDeleteAdAfterLoadPage", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC$Companion");
        SnsMethodCalculate.markStartTimeMs("access$getSIsEnableDeleteAdAfterLoadPage$cp", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
        boolean z18 = f.f366747n;
        SnsMethodCalculate.markEndTimeMs("access$getSIsEnableDeleteAdAfterLoadPage$cp", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
        boolean z19 = z18 && f.B3();
        SnsMethodCalculate.markEndTimeMs("isEnableDeleteAdAfterLoadPage", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC$Companion");
        if (z19) {
            improveDataUIC.F3().d(new a(improveDataUIC));
        }
        SnsMethodCalculate.markEndTimeMs("adConsecutiveCheck", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
        SnsMethodCalculate.markEndTimeMs("access$adConsecutiveCheck", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
        str2 = str;
        SnsMethodCalculate.markEndTimeMs(str2, "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC$observeUIRefresh$1$1");
        f0 f0Var22 = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs(str2, "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC$observeUIRefresh$1$1");
        return f0Var22;
    }
}
