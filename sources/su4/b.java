package su4;

import wq4.kd;
import wq4.oh5;
import wq4.q83;
import wq4.r83;

/* loaded from: classes4.dex */
public final class b extends com.tencent.mm.modelbase.i {
    public b(int i16, byte[] bArr, byte[] bArr2) {
        q83 q83Var = new q83();
        q83Var.f408095d = i16;
        bArr = bArr == null ? new byte[0] : bArr;
        q83Var.f408096e = new com.tencent.mm.protobuf.g(bArr, 0, bArr.length);
        bArr2 = bArr2 == null ? new byte[0] : bArr2;
        q83Var.f408097f = new com.tencent.mm.protobuf.g(bArr2, 0, bArr2.length);
        r83 r83Var = new r83();
        kd kdVar = new kd();
        r83Var.BaseResponse = kdVar;
        kdVar.f403045e = new oh5();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = q83Var;
        lVar.f66575b = r83Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/getlenslist";
        lVar.f66577d = 3847;
        k(lVar.a());
    }
}
