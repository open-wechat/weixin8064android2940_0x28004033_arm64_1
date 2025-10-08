package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class cn6 extends yf5 {

    /* renamed from: d */
    public com.tencent.mm.protobuf.g f396599d;

    /* renamed from: e */
    public int f396600e;

    /* renamed from: f */
    public String f396601f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cn6)) {
            return false;
        }
        cn6 cn6Var = (cn6) fVar;
        return oy0.f.a(this.BaseResponse, cn6Var.BaseResponse) && oy0.f.a(this.f396599d, cn6Var.f396599d) && oy0.f.a(Integer.valueOf(this.f396600e), Integer.valueOf(cn6Var.f396600e)) && oy0.f.a(this.f396601f, cn6Var.f396601f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f396599d;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            aVar.e(3, this.f396600e);
            String str = this.f396601f;
            if (str != null) {
                aVar.j(4, str);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            com.tencent.mm.protobuf.g gVar2 = this.f396599d;
            if (gVar2 != null) {
                i17 += gl5.a.b(2, gVar2);
            }
            int iE = i17 + gl5.a.e(3, this.f396600e);
            String str2 = this.f396601f;
            return str2 != null ? iE + gl5.a.j(4, str2) : iE;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!super.populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        cn6 cn6Var = (cn6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                cn6Var.f396599d = aVar3.d(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                cn6Var.f396600e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            cn6Var.f396601f = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            kd kdVar3 = new kd();
            if (bArr != null && bArr.length > 0) {
                kdVar3.parseFrom(bArr);
            }
            cn6Var.BaseResponse = kdVar3;
        }
        return 0;
    }
}
