package fn2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes14.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f232112d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f232113e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ dm.g f232114f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(y yVar, String str, dm.g gVar) {
        super(0);
        this.f232112d = yVar;
        this.f232113e = str;
        this.f232114f = gVar;
    }

    @Override // di5.a
    public Object invoke() {
        y yVar = this.f232112d;
        ConcurrentHashMap concurrentHashMap = yVar.f232202b;
        String str = this.f232113e;
        e eVar = (e) concurrentHashMap.get(str);
        if (eVar != null) {
            eVar.f232041J = true;
            dm.g gVar = this.f232114f;
            long j16 = gVar.field_recvedBytes;
            eVar.H = j16;
            eVar.G = eVar.F + j16;
            if (gVar.field_retCode == 0) {
                eVar.M = true;
            }
            if (!eVar.N) {
                yVar.c(j16);
                e.V.e(eVar, gVar);
            }
            m2.j("FinderNetworkFlowReport", "PRERENDER_handleDownloaderComeStopStateInPreRender update:" + eVar.N + ' ' + eVar.Q + ' ' + str + " item:" + eVar, null);
            eVar.E = true;
            if (eVar.I) {
                concurrentHashMap.remove(str);
                yVar.f(eVar, "handleDownloaderComeStopStateInPreRender");
            }
        }
        return oh5.f0.f319900a;
    }
}
