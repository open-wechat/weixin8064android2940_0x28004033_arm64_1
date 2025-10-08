package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class pf3 extends yf5 {

    /* renamed from: e */
    public com.tencent.mm.protobuf.g f407342e;

    /* renamed from: g */
    public int f407344g;

    /* renamed from: d */
    public final LinkedList f407341d = new LinkedList();

    /* renamed from: f */
    public final LinkedList f407343f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pf3)) {
            return false;
        }
        pf3 pf3Var = (pf3) fVar;
        return oy0.f.a(this.BaseResponse, pf3Var.BaseResponse) && oy0.f.a(this.f407341d, pf3Var.f407341d) && oy0.f.a(this.f407342e, pf3Var.f407342e) && oy0.f.a(this.f407343f, pf3Var.f407343f) && oy0.f.a(Integer.valueOf(this.f407344g), Integer.valueOf(pf3Var.f407344g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f407343f;
        LinkedList linkedList2 = this.f407341d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList2);
            com.tencent.mm.protobuf.g gVar = this.f407342e;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            aVar.g(4, 8, linkedList);
            aVar.e(5, this.f407344g);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList2);
            com.tencent.mm.protobuf.g gVar2 = this.f407342e;
            if (gVar2 != null) {
                i17 += gl5.a.b(3, gVar2);
            }
            return i17 + gl5.a.g(4, 8, linkedList) + gl5.a.e(5, this.f407344g);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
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
        pf3 pf3Var = (pf3) objArr[1];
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
                pf3Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                gm6 gm6Var = new gm6();
                if (bArr3 != null && bArr3.length > 0) {
                    gm6Var.parseFrom(bArr3);
                }
                pf3Var.f407341d.add(gm6Var);
            }
            return 0;
        }
        if (iIntValue == 3) {
            pf3Var.f407342e = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            pf3Var.f407344g = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
            ls lsVar = new ls();
            if (bArr4 != null && bArr4.length > 0) {
                lsVar.parseFrom(bArr4);
            }
            pf3Var.f407343f.add(lsVar);
        }
        return 0;
    }
}
