package v82;

import com.tencent.mm.autogen.mmdata.rpt.FinderLiveKTVReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class f extends zd2.e {

    /* renamed from: f, reason: collision with root package name */
    public final ConcurrentHashMap f380218f;

    /* renamed from: g, reason: collision with root package name */
    public final ConcurrentHashMap f380219g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(tb2.e liveContext) {
        super(liveContext);
        o.g(liveContext, "liveContext");
        this.f380218f = new ConcurrentHashMap();
        this.f380219g = new ConcurrentHashMap();
    }

    public final void A3(String userId, long j16) {
        o.g(userId, "userId");
        if ((userId.length() == 0) || j16 <= 0) {
            return;
        }
        e eVar = (e) this.f380219g.get(userId);
        if (eVar == null) {
            eVar = new e(this, userId);
            this.f380219g.put(userId, eVar);
        }
        synchronized (eVar.f380217a) {
            eVar.f380217a.add(Long.valueOf(j16));
            eVar.a();
        }
    }

    public final void B3(String uniqueId, b resultType, l lVar) {
        o.g(uniqueId, "uniqueId");
        o.g(resultType, "resultType");
        StringBuilder sb6 = new StringBuilder("report: ");
        sb6.append(uniqueId);
        sb6.append(" resultType: ");
        sb6.append(resultType);
        sb6.append(" data: ");
        ConcurrentHashMap concurrentHashMap = this.f380218f;
        sb6.append(concurrentHashMap.get(uniqueId));
        m2.j("LiveKTVReportSlice", sb6.toString(), null);
        d dVar = (d) concurrentHashMap.get(uniqueId);
        if (dVar != null) {
            FinderLiveKTVReportStruct finderLiveKTVReportStruct = dVar.f380215a;
            if (lVar != null) {
                lVar.invoke(finderLiveKTVReportStruct);
            }
            finderLiveKTVReportStruct.f54333j = resultType.f380213d;
            finderLiveKTVReportStruct.f54336m = (int) (System.currentTimeMillis() - dVar.f380216b);
            finderLiveKTVReportStruct.k();
            m2.j("LiveKTVReportSlice", "realReport: " + finderLiveKTVReportStruct.n(), null);
        }
        concurrentHashMap.remove(uniqueId);
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
    }
}
