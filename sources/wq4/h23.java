package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class h23 extends yf5 {

    /* renamed from: d */
    public f65 f400478d;

    /* renamed from: e */
    public yi f400479e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h23)) {
            return false;
        }
        h23 h23Var = (h23) fVar;
        return oy0.f.a(this.BaseResponse, h23Var.BaseResponse) && oy0.f.a(this.f400478d, h23Var.f400478d) && oy0.f.a(this.f400479e, h23Var.f400479e);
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
            f65 f65Var = this.f400478d;
            if (f65Var != null) {
                aVar.i(2, f65Var.computeSize());
                this.f400478d.writeFields(aVar);
            }
            yi yiVar = this.f400479e;
            if (yiVar != null) {
                aVar.i(3, yiVar.computeSize());
                this.f400479e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            f65 f65Var2 = this.f400478d;
            if (f65Var2 != null) {
                i17 += gl5.a.i(2, f65Var2.computeSize());
            }
            yi yiVar2 = this.f400479e;
            return yiVar2 != null ? i17 + gl5.a.i(3, yiVar2.computeSize()) : i17;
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
        h23 h23Var = (h23) objArr[1];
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
                h23Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                f65 f65Var3 = new f65();
                if (bArr2 != null && bArr2.length > 0) {
                    f65Var3.parseFrom(bArr2);
                }
                h23Var.f400478d = f65Var3;
            }
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            yi yiVar3 = new yi();
            if (bArr3 != null && bArr3.length > 0) {
                yiVar3.parseFrom(bArr3);
            }
            h23Var.f400479e = yiVar3;
        }
        return 0;
    }
}
