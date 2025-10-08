package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class de3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public boolean f397301d;

    /* renamed from: f, reason: collision with root package name */
    public boolean f397303f;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f397302e = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f397304g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof de3)) {
            return false;
        }
        de3 de3Var = (de3) fVar;
        return oy0.f.a(this.BaseResponse, de3Var.BaseResponse) && oy0.f.a(Boolean.valueOf(this.f397301d), Boolean.valueOf(de3Var.f397301d)) && oy0.f.a(this.f397302e, de3Var.f397302e) && oy0.f.a(Boolean.valueOf(this.f397303f), Boolean.valueOf(de3Var.f397303f)) && oy0.f.a(this.f397304g, de3Var.f397304g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f397304g;
        LinkedList linkedList2 = this.f397302e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.a(2, this.f397301d);
            aVar.g(3, 8, linkedList2);
            aVar.a(4, this.f397303f);
            aVar.g(5, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.a(2, this.f397301d) + gl5.a.g(3, 8, linkedList2) + gl5.a.a(4, this.f397303f) + gl5.a.g(5, 8, linkedList);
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
        de3 de3Var = (de3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                kd kdVar3 = new kd();
                if (bArr2 != null && bArr2.length > 0) {
                    kdVar3.parseFrom(bArr2);
                }
                de3Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            de3Var.f397301d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                co5 co5Var = new co5();
                if (bArr3 != null && bArr3.length > 0) {
                    co5Var.parseFrom(bArr3);
                }
                de3Var.f397302e.add(co5Var);
            }
            return 0;
        }
        if (iIntValue == 4) {
            de3Var.f397303f = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i19 = 0; i19 < size3; i19++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
            co5 co5Var2 = new co5();
            if (bArr4 != null && bArr4.length > 0) {
                co5Var2.parseFrom(bArr4);
            }
            de3Var.f397304g.add(co5Var2);
        }
        return 0;
    }
}
