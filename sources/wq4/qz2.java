package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class qz2 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f408590d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f408591e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f408592f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f408593g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f408594h = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qz2)) {
            return false;
        }
        qz2 qz2Var = (qz2) fVar;
        return oy0.f.a(this.BaseResponse, qz2Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f408590d), Integer.valueOf(qz2Var.f408590d)) && oy0.f.a(this.f408591e, qz2Var.f408591e) && oy0.f.a(this.f408592f, qz2Var.f408592f) && oy0.f.a(this.f408593g, qz2Var.f408593g) && oy0.f.a(this.f408594h, qz2Var.f408594h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f408594h;
        LinkedList linkedList2 = this.f408593g;
        LinkedList linkedList3 = this.f408592f;
        LinkedList linkedList4 = this.f408591e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f408590d);
            aVar.g(3, 2, linkedList4);
            aVar.g(4, 8, linkedList3);
            aVar.g(5, 8, linkedList2);
            aVar.g(7, 6, linkedList);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f408590d) + gl5.a.g(3, 2, linkedList4) + gl5.a.g(4, 8, linkedList3) + gl5.a.g(5, 8, linkedList2) + gl5.a.g(7, 6, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList4.clear();
            linkedList3.clear();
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
        qz2 qz2Var = (qz2) objArr[1];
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
                qz2Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            qz2Var.f408590d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            qz2Var.f408591e.add(Integer.valueOf(aVar3.g(iIntValue)));
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                pz2 pz2Var = new pz2();
                if (bArr3 != null && bArr3.length > 0) {
                    pz2Var.parseFrom(bArr3);
                }
                qz2Var.f408592f.add(pz2Var);
            }
            return 0;
        }
        if (iIntValue != 5) {
            if (iIntValue != 7) {
                return -1;
            }
            qz2Var.f408594h.add(aVar3.d(iIntValue));
            return 0;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i19 = 0; i19 < size3; i19++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
            kz2 kz2Var = new kz2();
            if (bArr4 != null && bArr4.length > 0) {
                kz2Var.parseFrom(bArr4);
            }
            qz2Var.f408593g.add(kz2Var);
        }
        return 0;
    }
}
