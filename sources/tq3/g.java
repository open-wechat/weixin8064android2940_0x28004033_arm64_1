package tq3;

import ah0.v;
import android.content.Context;
import android.database.Cursor;
import android.os.SystemClock;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.AdSnsInfo;
import com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import d05.z;
import iw1.c0;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import mt3.y0;
import nr3.b0;
import nt0.kc;
import oh5.l;
import org.json.JSONArray;
import ph5.n0;
import pw3.d0;
import pw3.l0;
import pw3.p;
import pw3.x0;

/* loaded from: classes4.dex */
public final class g {
    public g(i iVar) {
    }

    public final void a(List list) {
        SnsMethodCalculate.markStartTimeMs("filterFeedList", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
        if (list == null || list.isEmpty()) {
            m2.s("SnsAdSession.SnsAdPullSessionManager", "filterFeedList, list empty", null);
            SnsMethodCalculate.markEndTimeMs("filterFeedList", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
            return;
        }
        int size = list.size();
        v.b0(list, f.f366567d);
        int size2 = size - list.size();
        if (size2 > 0) {
            h(12, size2);
        }
        m2.j("SnsAdSession.SnsAdPullSessionManager", "filterFeedList, delCount=" + size2 + ", totalCount=" + size, null);
        SnsMethodCalculate.markEndTimeMs("filterFeedList", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
    }

    public final String b(int i16, List list) {
        SnsMethodCalculate.markStartTimeMs("findAboveFirstNonAdFeedId", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
        if (list == null || list.isEmpty()) {
            SnsMethodCalculate.markEndTimeMs("findAboveFirstNonAdFeedId", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
            return "";
        }
        while (-1 < i16) {
            if (!((pz3.a) list.get(i16)).k().isAd()) {
                String strT0 = x0.t0(((pz3.a) list.get(i16)).k().G0());
                o.f(strT0, "longToString(...)");
                SnsMethodCalculate.markEndTimeMs("findAboveFirstNonAdFeedId", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
                return strT0;
            }
            g(16);
            i16--;
        }
        SnsMethodCalculate.markEndTimeMs("findAboveFirstNonAdFeedId", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
        return "";
    }

    public final String c(int i16, List list) {
        SnsMethodCalculate.markStartTimeMs("findBelowFirstNonAdFeedId", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
        if (list == null || list.isEmpty()) {
            SnsMethodCalculate.markEndTimeMs("findBelowFirstNonAdFeedId", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
            return "";
        }
        int size = list.size();
        while (i16 < size) {
            if (!((pz3.a) list.get(i16)).k().isAd()) {
                String strT0 = x0.t0(((pz3.a) list.get(i16)).k().G0());
                o.f(strT0, "longToString(...)");
                SnsMethodCalculate.markEndTimeMs("findBelowFirstNonAdFeedId", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
                return strT0;
            }
            g(16);
            i16++;
        }
        SnsMethodCalculate.markEndTimeMs("findBelowFirstNonAdFeedId", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
        return "";
    }

    public final JSONArray d(List list, List list2) {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("getAdPositionRecordJson", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
        if (list == null) {
            SnsMethodCalculate.markEndTimeMs("getAdPositionRecordJson", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
            return null;
        }
        Iterator it = list2.iterator();
        while (true) {
            boolean z17 = false;
            if (!it.hasNext()) {
                break;
            }
            b bVar = (b) it.next();
            SnsMethodCalculate.markStartTimeMs("fillAdRecordFromUIList", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
            int size = list.size();
            int i16 = 0;
            while (true) {
                if (i16 >= size) {
                    SnsMethodCalculate.markEndTimeMs("fillAdRecordFromUIList", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
                    z16 = false;
                    break;
                }
                if (((pz3.a) list.get(i16)).k().isAd() && bVar.d() == ((pz3.a) list.get(i16)).k().G0()) {
                    SnsMethodCalculate.markStartTimeMs("setAdPosAbs", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage$AdRecord");
                    bVar.f366556e = i16;
                    SnsMethodCalculate.markEndTimeMs("setAdPosAbs", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage$AdRecord");
                    bVar.f(b(i16 - 1, list));
                    bVar.g(c(i16 + 1, list));
                    SnsMethodCalculate.markEndTimeMs("fillAdRecordFromUIList", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
                    z16 = true;
                    break;
                }
                i16++;
            }
            if (z16) {
                bVar.e();
                e.f366563a.f(bVar);
                g(13);
            } else {
                SnsMethodCalculate.markStartTimeMs("fillAdRecordFromCache", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
                b bVarB = e.f366563a.b(bVar.d());
                if (bVarB == null) {
                    SnsMethodCalculate.markEndTimeMs("fillAdRecordFromCache", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
                } else {
                    bVar.f(bVarB.a());
                    bVar.g(bVarB.b());
                    SnsMethodCalculate.markEndTimeMs("fillAdRecordFromCache", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
                    z17 = true;
                }
                if (z17) {
                    g(14);
                    bVar.e();
                } else {
                    g(15);
                    m2.e("SnsAdSession.SnsAdPullSessionManager", "ad not found, snsId=" + bVar.e(), null);
                }
            }
        }
        SnsMethodCalculate.markStartTimeMs("convertAdRecordListToJson", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
        JSONArray jSONArray = new JSONArray();
        Iterator it5 = list2.iterator();
        while (it5.hasNext()) {
            b bVar2 = (b) it5.next();
            jSONArray.put(bVar2.h());
            m2.j("SnsAdSession.SnsAdPullSessionManager", "[record]:" + bVar2.h(), null);
            String strA = bVar2.a();
            if (strA == null || strA.length() == 0) {
                g(17);
                bVar2.e();
            }
            String strB = bVar2.b();
            if (strB == null || strB.length() == 0) {
                g(18);
                bVar2.e();
            }
        }
        SnsMethodCalculate.markEndTimeMs("convertAdRecordListToJson", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
        SnsMethodCalculate.markEndTimeMs("getAdPositionRecordJson", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
        return jSONArray;
    }

    public final l e(List list, long j16) {
        SnsMethodCalculate.markStartTimeMs("getLastFeedPosition", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
        if (j16 == 0) {
            g(24);
        }
        String strT0 = x0.t0(j16);
        boolean z16 = true;
        String strT02 = "";
        for (int size = list.size() - 1; -1 < size; size--) {
            pz3.a aVar = (pz3.a) list.get(size);
            if (!aVar.k().isAd()) {
                if (z16) {
                    if (j16 != aVar.k().G0()) {
                        strT02 = x0.t0(aVar.k().G0());
                        o.f(strT02, "longToString(...)");
                        m2.s("SnsAdSession.SnsAdPullSessionManager", "maxId!=lastUIFeed, maxId=" + strT0 + ", lastUIFeedId=" + strT02 + ", idx=" + size, null);
                        g(20);
                    }
                    z16 = false;
                }
                if (j16 == aVar.k().G0()) {
                    l lVar = new l(strT0, Integer.valueOf(size));
                    SnsMethodCalculate.markEndTimeMs("getLastFeedPosition", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
                    return lVar;
                }
            }
        }
        g(19);
        m2.e("SnsAdSession.SnsAdPullSessionManager", "maxId not in uiList, maxId=" + strT0, null);
        strT02.length();
        l lVar2 = new l(strT0, -1);
        SnsMethodCalculate.markEndTimeMs("getLastFeedPosition", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
        return lVar2;
    }

    public final List f(Context context) {
        SnsMethodCalculate.markStartTimeMs("getUIFeedList", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
        o.g(context, "context");
        try {
            z zVar = z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            c1 c1VarA = zVar.a((AppCompatActivity) context).a(ImproveDataUIC.class);
            o.f(c1VarA, "get(...)");
            List listT0 = n0.T0(((ImproveDataUIC) c1VarA).F3().f143239o);
            h.f366568a.a(listT0);
            m2.j("SnsAdSession.SnsAdPullSessionManager", "getUIFeedList, size=" + ((ArrayList) listT0).size(), null);
            SnsMethodCalculate.markEndTimeMs("getUIFeedList", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
            return listT0;
        } catch (Throwable th6) {
            p.c("SnsAdSession_getUIFeedList", th6);
            m2.j("SnsAdSession.SnsAdPullSessionManager", "getUIFeedList, empty list", null);
            ArrayList arrayList = new ArrayList();
            SnsMethodCalculate.markEndTimeMs("getUIFeedList", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
            return arrayList;
        }
    }

    public final void g(int i16) {
        SnsMethodCalculate.markStartTimeMs("idkey", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
        h(i16, 1);
        SnsMethodCalculate.markEndTimeMs("idkey", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
    }

    public final void h(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("idkey", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
        ql3.f.INSTANCE.t(2097L, i16, i17);
        SnsMethodCalculate.markStartTimeMs("access$getErrKeyList$cp", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager");
        SnsMethodCalculate.markEndTimeMs("access$getErrKeyList$cp", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager");
        if (h.f366569b.contains(Integer.valueOf(i16))) {
            d0.b("ad_pull_session", "idkey", i16, 0, "");
        }
        SnsMethodCalculate.markEndTimeMs("idkey", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
    }

    public final boolean i(int i16) {
        SnsMethodCalculate.markStartTimeMs("isValidPullType", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
        if (i16 == 0) {
            SnsMethodCalculate.markEndTimeMs("isValidPullType", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
            return true;
        }
        boolean z16 = l0.l0(c0.clicfg_ad_enable_session_record_with_unread, 0) > 0;
        if (!z16 || i16 != 2) {
            SnsMethodCalculate.markEndTimeMs("isValidPullType", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
            return false;
        }
        m2.j("SnsAdSession.SnsAdPullSessionManager", "isEnableUnread=" + z16, null);
        SnsMethodCalculate.markEndTimeMs("isValidPullType", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
        return true;
    }

    public final List j() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        long j16;
        String str;
        SnsMethodCalculate.markStartTimeMs("queryTopAdListFromDB", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ArrayList arrayList = new ArrayList();
        SnsMethodCalculate.markStartTimeMs("getConfigTopAdCount", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
        int iL0 = l0.l0(c0.clicfg_ad_pull_session_max_record, 30);
        String str2 = "SnsAdSession.SnsAdPullSessionManager";
        m2.j("SnsAdSession.SnsAdPullSessionManager", "expt maxRecordCount=" + iL0, null);
        SnsMethodCalculate.markEndTimeMs("getConfigTopAdCount", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
        int i16 = 0;
        Cursor cursorR0 = l4.Ba().R0(kc.e(), 0, iL0);
        if (cursorR0 != null) {
            try {
                if (cursorR0.moveToFirst()) {
                    int i17 = 0;
                    while (true) {
                        AdSnsInfo adSnsInfo = new AdSnsInfo();
                        adSnsInfo.convertFrom(cursorR0);
                        int iA = y0.a(adSnsInfo);
                        boolean zB = b0.b(adSnsInfo);
                        long j17 = adSnsInfo.field_snsId;
                        String strT0 = x0.t0(j17);
                        str = str2;
                        long j18 = adSnsInfo.field_createAdTime;
                        String str3 = adSnsInfo.getAdInfo().uxInfo;
                        j16 = jElapsedRealtime;
                        o.d(strT0);
                        o.d(str3);
                        arrayList.add(new b(j17, strT0, j18, iA, -1, i16, str3, null, null, zB, 384, null));
                        i16++;
                        if (zB) {
                            i17++;
                        }
                        if (!cursorR0.moveToNext()) {
                            break;
                        }
                        str2 = str;
                        jElapsedRealtime = j16;
                    }
                    i16 = i17;
                } else {
                    j16 = jElapsedRealtime;
                    str = "SnsAdSession.SnsAdPullSessionManager";
                }
                ai5.b.a(cursorR0, null);
            } finally {
            }
        } else {
            j16 = jElapsedRealtime;
            str = "SnsAdSession.SnsAdPullSessionManager";
        }
        if (arrayList.isEmpty()) {
            g(21);
        } else if (arrayList.size() < iL0) {
            g(22);
        }
        m2.j(str, "queryTopAdListFromDB, count=" + arrayList.size() + ", maxCount=" + iL0 + ", expiredCount=" + i16 + ", timeCost=" + (SystemClock.elapsedRealtime() - j16), null);
        SnsMethodCalculate.markEndTimeMs("queryTopAdListFromDB", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
        return arrayList;
    }

    public final void k(List list) {
        SnsMethodCalculate.markStartTimeMs("reportAdDistance", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
        Iterator it = list.iterator();
        int i16 = 0;
        pz3.a aVar = null;
        while (it.hasNext()) {
            pz3.a aVar2 = (pz3.a) it.next();
            if (aVar2.k().isAd()) {
                if (aVar != null) {
                    SnsMethodCalculate.markStartTimeMs("doReportDistance", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
                    int i17 = (i16 < 0 || i16 > 4) ? 50 : i16 + 45;
                    m2.j("SnsAdSession.SnsAdPullSessionManager", "doReportDistance, distance=" + i16 + ", key=" + i17, null);
                    g(i17);
                    SnsMethodCalculate.markEndTimeMs("doReportDistance", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
                    i16 = 0;
                }
                aVar = aVar2;
            } else if (aVar != null) {
                i16++;
            }
        }
        SnsMethodCalculate.markEndTimeMs("reportAdDistance", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion");
    }
}
