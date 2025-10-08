package vk1;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;
import wq4.sk3;

/* loaded from: classes4.dex */
public final class p implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public static final p f383695d = new p();

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, n1 n1Var) {
        m2.j("MicroMsg.TransferRequestTokenManager", "[transferRequest] h5Auth errType: " + i16 + ", errCode: " + i17 + ", errMsg: " + str, null);
        if (i16 == 0 && i17 == 0) {
            com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
            sk3 sk3Var = fVar instanceof sk3 ? (sk3) fVar : null;
            if (sk3Var != null) {
                s sVar = s.f383698a;
                ((t0) t0.f344539d).h(new r(sk3Var), "TransferRequestTokenManager");
                return 0;
            }
        }
        s sVar2 = s.f383698a;
        ((t0) t0.f344539d).h(q.f383696d, "TransferRequestTokenManager");
        return 0;
    }
}
