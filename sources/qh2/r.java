package qh2;

import com.tencent.mm.autogen.mmdata.rpt.NearbyLiveSquareReportStruct;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import oh5.f0;

/* loaded from: classes9.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f337090d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(q qVar) {
        super(0);
        this.f337090d = qVar;
    }

    @Override // di5.a
    public Object invoke() {
        s sVar = s.f337091a;
        NearbyLiveSquareReportStruct nearbyLiveSquareReportStruct = new NearbyLiveSquareReportStruct();
        q qVar = this.f337090d;
        nearbyLiveSquareReportStruct.f56716f = (int) qVar.f337086o;
        nearbyLiveSquareReportStruct.f56714d = (int) qVar.f337083l;
        nearbyLiveSquareReportStruct.f56715e = (int) qVar.f337084m;
        nearbyLiveSquareReportStruct.f56717g = (int) qVar.f337085n;
        nearbyLiveSquareReportStruct.f56725o = qVar.f337080i;
        nearbyLiveSquareReportStruct.f56723m = vi.d.e(a3.f181960a).f381907d;
        nearbyLiveSquareReportStruct.f56721k = s.f337094d ? 1 : 0;
        nearbyLiveSquareReportStruct.f56724n = nearbyLiveSquareReportStruct.b("networkType", w4.c(a3.f181960a), true);
        nearbyLiveSquareReportStruct.f56726p = 2;
        nearbyLiveSquareReportStruct.f56718h = (int) qVar.f337087p;
        nearbyLiveSquareReportStruct.f56719i = (int) qVar.f337088q;
        nearbyLiveSquareReportStruct.f56722l = s.f337096f ? 1 : 0;
        nearbyLiveSquareReportStruct.f56720j = (int) s.f337100j;
        nearbyLiveSquareReportStruct.f56727q = qVar.f337081j;
        nearbyLiveSquareReportStruct.f56728r = nearbyLiveSquareReportStruct.b("tabName", qVar.f337082k, true);
        if (s.f337095e) {
            nearbyLiveSquareReportStruct.f56721k = 2;
        }
        m2.j("FinderNearbyLiveLoadingReporter", "reportILog\uff1a\n " + nearbyLiveSquareReportStruct.n() + " \uff0cisFromRedClick = " + s.f337095e, null);
        nearbyLiveSquareReportStruct.k();
        return f0.f319900a;
    }
}
