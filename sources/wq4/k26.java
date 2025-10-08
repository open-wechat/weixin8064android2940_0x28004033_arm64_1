package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class k26 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public c20 f402838d;

    /* renamed from: e, reason: collision with root package name */
    public int f402839e;

    /* renamed from: f, reason: collision with root package name */
    public nh5 f402840f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k26)) {
            return false;
        }
        k26 k26Var = (k26) fVar;
        return oy0.f.a(this.BaseResponse, k26Var.BaseResponse) && oy0.f.a(this.f402838d, k26Var.f402838d) && oy0.f.a(Integer.valueOf(this.f402839e), Integer.valueOf(k26Var.f402839e)) && oy0.f.a(this.f402840f, k26Var.f402840f);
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
            c20 c20Var = this.f402838d;
            if (c20Var != null) {
                aVar.i(2, c20Var.computeSize());
                this.f402838d.writeFields(aVar);
            }
            aVar.e(3, this.f402839e);
            nh5 nh5Var = this.f402840f;
            if (nh5Var != null) {
                aVar.i(4, nh5Var.computeSize());
                this.f402840f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            c20 c20Var2 = this.f402838d;
            if (c20Var2 != null) {
                i17 += gl5.a.i(2, c20Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(3, this.f402839e);
            nh5 nh5Var2 = this.f402840f;
            return nh5Var2 != null ? iE + gl5.a.i(4, nh5Var2.computeSize()) : iE;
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
        k26 k26Var = (k26) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                kd kdVar3 = new kd();
                if (bArr != null && bArr.length > 0) {
                    kdVar3.parseFrom(bArr);
                }
                k26Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                c20 c20Var3 = new c20();
                if (bArr2 != null && bArr2.length > 0) {
                    c20Var3.parseFrom(bArr2);
                }
                k26Var.f402838d = c20Var3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            k26Var.f402839e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            nh5 nh5Var3 = new nh5();
            if (bArr3 != null && bArr3.length > 0) {
                nh5Var3.b(bArr3);
            }
            k26Var.f402840f = nh5Var3;
        }
        return 0;
    }
}
