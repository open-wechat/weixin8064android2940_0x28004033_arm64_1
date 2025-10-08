package pv2;

import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.plugin.game.luggage.model.H5CgiPreloadModel;
import com.tencent.mm.sdk.platformtools.m2;
import vv2.g2;

/* loaded from: classes6.dex */
public final class d implements h3 {

    /* renamed from: d */
    public final /* synthetic */ long f331114d;

    public d(long j16) {
        this.f331114d = j16;
    }

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, o oVar, n1 n1Var) {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f331114d;
        if (i16 == 0 && i17 == 0) {
            com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
            if (fVar instanceof g2) {
                kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.plugin.game.protobuf.GetGameIndexPreloadCgiResponse");
                H5CgiPreloadModel h5CgiPreloadModelA = e.f331115a.a();
                h5CgiPreloadModelA.f131440g = ((g2) fVar).f386415d;
                h5CgiPreloadModelA.f131439f = false;
                h5CgiPreloadModelA.f131437d = System.currentTimeMillis();
                h5CgiPreloadModelA.f131438e = jCurrentTimeMillis;
                e.d(true);
            }
            m2.j("GameH5CgiPreloadManager", "gamelog.preloadH5CgiData, docgi , success cgiResponseStr= " + e.f331115a.a(), null);
        } else {
            H5CgiPreloadModel h5CgiPreloadModelA2 = e.f331115a.a();
            h5CgiPreloadModelA2.f131440g = null;
            h5CgiPreloadModelA2.f131439f = true;
            h5CgiPreloadModelA2.f131437d = System.currentTimeMillis();
            h5CgiPreloadModelA2.f131438e = jCurrentTimeMillis;
            e.d(true);
            m2.j("GameH5CgiPreloadManager", "gamelog.preloadH5CgiData, docgi , falied  errorCode =" + i17 + " errorMsg = " + str, null);
        }
        b bVar = e.f331120f;
        if (bVar != null) {
            e eVar = e.f331115a;
            H5CgiPreloadModel data = eVar.a();
            kotlin.jvm.internal.o.g(data, "data");
            r rVar = ((k) bVar).f331132a;
            if (rVar != null) {
                rVar.a(eVar.a());
            }
            eVar.getClass();
            e.f331120f = null;
        }
        return 0;
    }
}
