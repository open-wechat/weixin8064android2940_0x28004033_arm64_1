package bu0;

import com.tencent.mm.sdk.platformtools.r4;
import wq4.hl;
import wq4.zs6;

/* loaded from: classes4.dex */
public abstract class l2 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.protobuf.f f17891d;

    public l2(com.tencent.mm.protobuf.f fVar) {
        this.f17891d = fVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public final void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.protobuf.f fVar = this.f17891d;
        if (n1Var == null || !(n1Var instanceof m2)) {
            return;
        }
        try {
            fVar.parseFrom(((hl) ((com.tencent.mm.modelbase.o) n1Var.getReqResp()).f66621b.f66604a).f400862e.f181696a);
        } catch (Throwable unused) {
        }
        e1 e1Var = (e1) this;
        zs6 zs6Var = (zs6) fVar;
        if (zs6Var.f416363d != null) {
            try {
                r4.I("brandService", 1, null).D(f1.a(e1Var.f17817e, 2, null), zs6Var.f416363d.toByteArray());
            } catch (Throwable unused2) {
            }
        }
    }
}
