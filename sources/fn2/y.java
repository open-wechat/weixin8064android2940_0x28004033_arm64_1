package fn2;

import com.tencent.mm.autogen.mmdata.rpt.FinderVideoDownloadPlayStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.n8;
import hu0.h1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import nt0.kc;
import ph5.n0;
import sf2.d3;

/* loaded from: classes14.dex */
public final class y {

    /* renamed from: a */
    public final ConcurrentHashMap f232201a = new ConcurrentHashMap();

    /* renamed from: b */
    public final ConcurrentHashMap f232202b = new ConcurrentHashMap();

    /* renamed from: c */
    public final ConcurrentHashMap f232203c = new ConcurrentHashMap();

    /* renamed from: d */
    public long f232204d;

    /* renamed from: e */
    public long f232205e;

    /* renamed from: f */
    public long f232206f;

    /* renamed from: g */
    public long f232207g;

    public static final void a(y yVar, String str, h hVar, String str2) {
        boolean z16;
        yVar.getClass();
        boolean z17 = hVar.f232106c;
        ConcurrentHashMap concurrentHashMap = yVar.f232203c;
        if (z17) {
            ArrayList arrayList = new ArrayList();
            ArrayList<e> arrayList2 = hVar.f232109f;
            for (Object obj : arrayList2) {
                e eVar = (e) obj;
                if (((int) eVar.f232042a) == 2 || !(z16 = eVar.B) || (z16 && eVar.C)) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.size() == arrayList2.size()) {
                concurrentHashMap.remove(str);
                m2.j("FinderNetworkFlowReport", "PLAY_checkPlaySessionReport " + str2 + " size:" + arrayList.size(), null);
                for (e eVar2 : arrayList2) {
                    if (((int) eVar2.f232042a) == 2 || !eVar2.B) {
                        eVar2.f232051j = 0L;
                        eVar2.f232052k = "";
                        eVar2.f232053l = "";
                    }
                    long j16 = eVar2.f232060s - eVar2.f232059r;
                    eVar2.f232057p = j16;
                    eVar2.f232056o = j16 - eVar2.P;
                    eVar2.f232058q = dl2.w.c(dl2.w.f214876a, str, false, false, false, 14, null).field_playCount;
                    eVar2.f232055n = eVar2.R.size() * 100;
                    yVar.f(eVar2, "checkPlaySessionReport#" + str2);
                }
            } else if (kotlin.jvm.internal.o.b(str2, "onPlayerStop")) {
                Iterator it = n0.o0(arrayList2, arrayList).iterator();
                while (it.hasNext()) {
                    m2.s("FinderNetworkFlowReport", "PLAY_checkPlaySessionReport " + str2 + " come stop but item" + ((e) it.next()), null);
                }
            }
        }
        if (concurrentHashMap.size() > 200) {
            m2.s("FinderNetworkFlowReport", "checkIfDeleteSomeItem leak 200", null);
            concurrentHashMap.clear();
        }
    }

    public static final void b(y yVar, h hVar, e eVar, d3 d3Var, long j16, long j17, boolean z16, f fVar, String str) {
        yVar.getClass();
        eVar.f232062u = j16;
        eVar.f232060s = kc.a();
        eVar.A = z16;
        if (j17 > 0) {
            eVar.f232048g = j17;
            eVar.f232047f = j17 / 1000;
        }
        eVar.f232065x = kc.a();
        if (((int) eVar.f232042a) == 2 || !eVar.B) {
            m2.j("FinderNetworkFlowReport", "PLAY_handleOnPlayItemClose#closeitem local play " + eVar.Q + "  " + str, null);
            e.V.d(eVar, d3Var);
            return;
        }
        if (eVar.C) {
            m2.j("FinderNetworkFlowReport", "PLAY_handleOnPlayItemClose " + eVar.Q + ' ' + str + " return for stopDownloaderHit.", null);
            return;
        }
        m2.j("FinderNetworkFlowReport", "PLAY_handleOnPlayItemClose " + eVar.Q + ' ' + str + " observer:" + fVar + '.', null);
        if (fVar != null) {
            fVar.a(new k(eVar, str, yVar, z16, hVar));
        }
    }

    public final void c(long j16) {
        this.f232204d += j16;
        m2.j("FinderNetworkFlowReport", "FinderNetworkFlowReport.checkTotalSize finderTotalDownloadSize cdr " + n8.f182379t + ':' + e() + ':' + this.f232204d + ':' + this.f232205e + " percent:" + ((this.f232205e * 1.0f) / this.f232204d) + " gap size:" + (this.f232204d - this.f232205e), null);
    }

    public final String d(long j16) {
        return j16 == 1 ? "\u9884\u4e0b\u8f7d" : j16 == 2 ? "\u672c\u5730\u64ad\u653e" : j16 == 3 ? "\u8fb9\u4e0b\u8fb9\u64ad" : j16 == 4 ? "\u672c\u5730\u9884\u6e32\u67d3" : j16 == 5 ? "\u5728\u7ebf\u9884\u6e32\u67d3" : "\u672a\u77e5\u975e\u6cd5";
    }

    public final long e() {
        ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).getClass();
        return h1.f264936y;
    }

    public final void f(e eVar, String str) {
        FinderVideoDownloadPlayStruct finderVideoDownloadPlayStruct = new FinderVideoDownloadPlayStruct();
        finderVideoDownloadPlayStruct.f55136d = eVar.f232042a;
        finderVideoDownloadPlayStruct.f55137e = eVar.f232043b;
        finderVideoDownloadPlayStruct.f55138f = eVar.f232044c;
        finderVideoDownloadPlayStruct.f55139g = eVar.f232045d;
        finderVideoDownloadPlayStruct.f55140h = finderVideoDownloadPlayStruct.b("FeedId", eVar.f232046e, true);
        finderVideoDownloadPlayStruct.f55141i = eVar.f232047f;
        finderVideoDownloadPlayStruct.f55142j = eVar.f232048g;
        finderVideoDownloadPlayStruct.f55143k = eVar.f232049h;
        finderVideoDownloadPlayStruct.f55144l = finderVideoDownloadPlayStruct.b("VideoFormat", eVar.f232050i, true);
        finderVideoDownloadPlayStruct.f55145m = eVar.f232051j;
        finderVideoDownloadPlayStruct.f55146n = finderVideoDownloadPlayStruct.b("DownloadStartTime", eVar.f232052k, true);
        finderVideoDownloadPlayStruct.f55147o = finderVideoDownloadPlayStruct.b("DownloadEndTime", eVar.f232053l, true);
        finderVideoDownloadPlayStruct.f55148p = eVar.f232054m;
        finderVideoDownloadPlayStruct.f55149q = eVar.f232055n;
        finderVideoDownloadPlayStruct.f55150r = eVar.f232056o;
        finderVideoDownloadPlayStruct.f55151s = eVar.f232057p;
        finderVideoDownloadPlayStruct.f55152t = eVar.f232058q;
        finderVideoDownloadPlayStruct.f55153u = finderVideoDownloadPlayStruct.b("PlayStartTime", String.valueOf(eVar.f232059r), true);
        finderVideoDownloadPlayStruct.f55154v = finderVideoDownloadPlayStruct.b("PlayEndTime", String.valueOf(eVar.f232060s), true);
        finderVideoDownloadPlayStruct.f55155w = eVar.f232061t;
        finderVideoDownloadPlayStruct.f55156x = eVar.f232062u;
        finderVideoDownloadPlayStruct.f55158z = n8.f182379t - this.f232207g;
        finderVideoDownloadPlayStruct.f55157y = e() - this.f232206f;
        finderVideoDownloadPlayStruct.A = finderVideoDownloadPlayStruct.b("NetConnInfo", eVar.T, true);
        finderVideoDownloadPlayStruct.C = finderVideoDownloadPlayStruct.b("ByPass", wk5.i0.t(eVar.U, ",", ";", false, 4, null), true);
        this.f232206f = e();
        this.f232207g = n8.f182379t;
        finderVideoDownloadPlayStruct.k();
        if (eVar.f232042a == -1) {
            m2.e("FinderNetworkFlowReport", "FinderNetworkFlowReport.checkValidItem invalid actionType " + eVar, null);
        }
        if (eVar.f232043b == -1) {
            m2.e("FinderNetworkFlowReport", "FinderNetworkFlowReport.checkValidItem invalid downloadType " + eVar, null);
        }
        if (eVar.f232049h <= 0) {
            m2.e("FinderNetworkFlowReport", "FinderNetworkFlowReport.checkValidItem invalid fileSize:" + eVar.f232049h + ' ' + eVar, null);
        }
        if (eVar.f232051j < 0) {
            m2.e("FinderNetworkFlowReport", "FinderNetworkFlowReport.checkValidItem invalid downloadSize:" + eVar.f232051j + ' ' + eVar, null);
        }
        if (eVar.f232051j - eVar.f232049h > 1024) {
            m2.e("FinderNetworkFlowReport", "FinderNetworkFlowReport.checkValidItem invalid gap size:" + (eVar.f232051j - eVar.f232049h) + ' ' + eVar, null);
        }
        this.f232205e += eVar.f232051j;
        m2.j("FinderNetworkFlowReport", "checkTotalSize finderTotalReportSize wcdr " + n8.f182379t + ':' + e() + ':' + this.f232204d + ':' + this.f232205e + " percent:" + ((this.f232205e * 1.0f) / this.f232204d) + " gap size:" + (this.f232204d - this.f232205e), null);
        m2.j("FinderNetworkFlowReport", "FinderNetworkFlowReport.handleReport " + d(eVar.f232042a) + ' ' + eVar.f232066y + " ftpp:" + eVar.Q + " mediaId:" + eVar.f232063v + " recordMs:" + (eVar.f232065x - eVar.f232064w) + ' ' + str + ' ' + g() + " downloadReportData:" + eVar, null);
    }

    public final String g() {
        ConcurrentHashMap concurrentHashMap = this.f232203c;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            if (((h) entry.getValue()).f232107d) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry2 : concurrentHashMap.entrySet()) {
            if (!((h) entry2.getValue()).f232107d) {
                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        return "T:" + concurrentHashMap.size() + " P:" + this.f232201a.size() + " R:" + this.f232202b.size() + " L:" + linkedHashMap.size() + " O:" + linkedHashMap2.size();
    }

    public final void h(String mediaId, dj2.m mVar, d3 cache) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(cache, "cache");
        if (mVar != null) {
            long j16 = mVar.W1;
            s64.b taskContext = mVar.U1;
            kotlin.jvm.internal.o.g(taskContext, "taskContext");
            ah0.v.N("FinderNetworkFlowReport_Thread", new v(j16, mediaId, taskContext, cache, this));
            return;
        }
        m2.s("FinderNetworkFlowReport", "PRELOAD_startPreload mediaId:" + mediaId + " return for result is null  size:" + this.f232201a.size() + " list:", null);
    }

    public final void i(String mediaId, dm.g gVar, String invokeSource) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(invokeSource, "invokeSource");
        if (gVar != null) {
            ah0.v.N("FinderNetworkFlowReport_Thread", new x(this, mediaId, invokeSource, gVar));
            return;
        }
        m2.s("FinderNetworkFlowReport", "PRELOAD_stopPreload mediaId:" + mediaId + ' ' + invokeSource + " return for result is null  size:" + this.f232201a.size() + " list:", null);
    }
}
