package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class o01 extends yf5 {

    /* renamed from: d */
    public final LinkedList f406169d = new LinkedList();

    /* renamed from: e */
    public com.tencent.mm.protobuf.g f406170e;

    /* renamed from: f */
    public int f406171f;

    /* renamed from: g */
    public int f406172g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o01)) {
            return false;
        }
        o01 o01Var = (o01) fVar;
        return oy0.f.a(this.BaseResponse, o01Var.BaseResponse) && oy0.f.a(this.f406169d, o01Var.f406169d) && oy0.f.a(this.f406170e, o01Var.f406170e) && oy0.f.a(Integer.valueOf(this.f406171f), Integer.valueOf(o01Var.f406171f)) && oy0.f.a(Integer.valueOf(this.f406172g), Integer.valueOf(o01Var.f406172g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f406169d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            com.tencent.mm.protobuf.g gVar = this.f406170e;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            aVar.e(4, this.f406171f);
            aVar.e(5, this.f406172g);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList);
            com.tencent.mm.protobuf.g gVar2 = this.f406170e;
            if (gVar2 != null) {
                i17 += gl5.a.b(3, gVar2);
            }
            return i17 + gl5.a.e(4, this.f406171f) + gl5.a.e(5, this.f406172g);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        o01 o01Var = (o01) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                kd kdVar3 = new kd();
                if (bArr2 != null && bArr2.length > 0) {
                    kdVar3.parseFrom(bArr2);
                }
                o01Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                o01Var.f406170e = aVar3.d(iIntValue);
                return 0;
            }
            if (iIntValue == 4) {
                o01Var.f406171f = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            o01Var.f406172g = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
            gm6 gm6Var = new gm6();
            if (bArr3 != null && bArr3.length > 0) {
                gm6Var.parseFrom(bArr3);
            }
            o01Var.f406169d.add(gm6Var);
        }
        return 0;
    }
}
