package hv2;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import java.util.LinkedList;
import rd5.t0;

/* loaded from: classes2.dex */
public final class k implements h3 {

    /* renamed from: d */
    public final /* synthetic */ String f265330d;

    public k(String str) {
        this.f265330d = str;
    }

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, o oVar, n1 n1Var) {
        com.tencent.mm.protobuf.f fVar;
        if (i16 == 0 && i17 == 0 && (fVar = oVar.f66621b.f66604a) != null) {
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.plugin.game.autogen.luggage.game.GetUrlLiteConfResponse");
            xt2.d dVar = (xt2.d) fVar;
            LinkedList linkedList = dVar.f427613d;
            if (!(linkedList == null || linkedList.isEmpty())) {
                ((t0) t0.f344539d).g(new j(dVar, this.f265330d));
            }
        }
        return 0;
    }
}
