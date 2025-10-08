package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class bh4 extends yf5 {

    /* renamed from: d */
    public com.tencent.mm.protobuf.g f395567d;

    /* renamed from: e */
    public final LinkedList f395568e = new LinkedList();

    /* renamed from: f */
    public int f395569f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bh4)) {
            return false;
        }
        bh4 bh4Var = (bh4) fVar;
        return oy0.f.a(this.BaseResponse, bh4Var.BaseResponse) && oy0.f.a(this.f395567d, bh4Var.f395567d) && oy0.f.a(this.f395568e, bh4Var.f395568e) && oy0.f.a(Integer.valueOf(this.f395569f), Integer.valueOf(bh4Var.f395569f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f395568e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f395567d;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            aVar.g(3, 8, linkedList);
            aVar.e(4, this.f395569f);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            com.tencent.mm.protobuf.g gVar2 = this.f395567d;
            if (gVar2 != null) {
                i17 += gl5.a.b(2, gVar2);
            }
            return i17 + gl5.a.g(3, 8, linkedList) + gl5.a.e(4, this.f395569f);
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
        bh4 bh4Var = (bh4) objArr[1];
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
                bh4Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            bh4Var.f395567d = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            bh4Var.f395569f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
            gh4 gh4Var = new gh4();
            if (bArr3 != null && bArr3.length > 0) {
                gh4Var.parseFrom(bArr3);
            }
            bh4Var.f395568e.add(gh4Var);
        }
        return 0;
    }
}
