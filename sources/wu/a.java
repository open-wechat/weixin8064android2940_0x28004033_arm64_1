package wu;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.ae0;

/* loaded from: classes8.dex */
public final class a implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public static final a f417242d = new a();

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, o oVar, n1 n1Var) {
        m2.j("MicroMsg.BrandServiceStrategyManager", "doBrsStrategy callback %d/%d %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        d dVar = d.f417245a;
        dVar.a().putLong("brs_time_line_strategy_last_time", System.currentTimeMillis());
        if (i16 == 0 && i17 == 0) {
            f fVar = oVar.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.EcsStrategyResp");
            dVar.b(767, (ae0) fVar, "fetchBrsStrategy");
        }
        return 0;
    }
}
