package gj4;

import wq4.qr3;
import wq4.rr3;

/* loaded from: classes4.dex */
public final class b extends com.tencent.mm.modelbase.i {
    public b(int i16, String str, String str2, String str3, int i17) {
        qr3 qr3Var = new qr3();
        qr3Var.f408461d = i16;
        qr3Var.f408462e = str;
        qr3Var.f408463f = str2;
        qr3Var.f408464g = str3;
        qr3Var.f408465h = i17;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = qr3Var;
        lVar.f66575b = new rr3();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/jsapi-moduseuserinfo";
        lVar.f66577d = 4810;
        k(lVar.a());
    }

    @Override // com.tencent.mm.modelbase.i
    /* renamed from: g */
    public void v(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.protobuf.f fVar2 = this.f66557f.f66620a.f66594a;
        if (fVar2 instanceof qr3) {
            kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.JSAPIModUseUserInfoRequest");
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
    }
}
