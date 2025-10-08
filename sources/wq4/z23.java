package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class z23 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f415710d;

    /* renamed from: e, reason: collision with root package name */
    public int f415711e;

    /* renamed from: f, reason: collision with root package name */
    public int f415712f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof z23)) {
            return false;
        }
        z23 z23Var = (z23) fVar;
        return oy0.f.a(this.BaseResponse, z23Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f415710d), Integer.valueOf(z23Var.f415710d)) && oy0.f.a(Integer.valueOf(this.f415711e), Integer.valueOf(z23Var.f415711e)) && oy0.f.a(Integer.valueOf(this.f415712f), Integer.valueOf(z23Var.f415712f));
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
            aVar.e(2, this.f415710d);
            aVar.e(3, this.f415711e);
            aVar.e(4, this.f415712f);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f415710d) + gl5.a.e(3, this.f415711e) + gl5.a.e(4, this.f415712f);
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
        z23 z23Var = (z23) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                z23Var.f415710d = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                z23Var.f415711e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            z23Var.f415712f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            kd kdVar3 = new kd();
            if (bArr != null && bArr.length > 0) {
                kdVar3.parseFrom(bArr);
            }
            z23Var.BaseResponse = kdVar3;
        }
        return 0;
    }
}
