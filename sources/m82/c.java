package m82;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import kotlin.jvm.internal.o;
import qp2.j;
import wq4.kd;
import wq4.lo3;
import wq4.mo3;
import wq4.oh5;

/* loaded from: classes9.dex */
public final class c extends j {
    /* JADX WARN: Multi-variable type inference failed */
    public c(lo3 lo3Var, com.tencent.mm.protobuf.f fVar, String str, int i16) {
        super(null, null, 3, null);
        if (lo3Var instanceof com.tencent.mm.protobuf.f) {
            if (fVar instanceof mo3) {
                mo3 mo3Var = (mo3) fVar;
                mo3Var.setBaseResponse(new kd());
                kd baseResponse = mo3Var.getBaseResponse();
                if (baseResponse != null) {
                    baseResponse.f403045e = new oh5();
                }
            }
            l lVar = new l();
            lVar.f66574a = (com.tencent.mm.protobuf.f) lo3Var;
            lVar.f66575b = fVar;
            lVar.f66576c = str;
            lVar.f66577d = i16;
            k(lVar.a());
        }
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f resp, n1 n1Var) {
        o.g(resp, "resp");
    }
}
