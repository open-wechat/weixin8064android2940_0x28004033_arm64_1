package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class r33 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public i65 f408684d;

    /* renamed from: e, reason: collision with root package name */
    public int f408685e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r33)) {
            return false;
        }
        r33 r33Var = (r33) fVar;
        return oy0.f.a(this.BaseResponse, r33Var.BaseResponse) && oy0.f.a(this.f408684d, r33Var.f408684d) && oy0.f.a(Integer.valueOf(this.f408685e), Integer.valueOf(r33Var.f408685e));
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
            i65 i65Var = this.f408684d;
            if (i65Var != null) {
                aVar.i(2, i65Var.computeSize());
                this.f408684d.writeFields(aVar);
            }
            aVar.e(3, this.f408685e);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            i65 i65Var2 = this.f408684d;
            if (i65Var2 != null) {
                i17 += gl5.a.i(2, i65Var2.computeSize());
            }
            return i17 + gl5.a.e(3, this.f408685e);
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
        r33 r33Var = (r33) objArr[1];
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
                r33Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            r33Var.f408685e = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            i65 i65Var3 = new i65();
            if (bArr2 != null && bArr2.length > 0) {
                i65Var3.parseFrom(bArr2);
            }
            r33Var.f408684d = i65Var3;
        }
        return 0;
    }
}
