package wq4;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public class qc1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f408189d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f408190e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public int f408191f;

    /* renamed from: g, reason: collision with root package name */
    public kq1 f408192g;

    /* renamed from: h, reason: collision with root package name */
    public long f408193h;

    /* renamed from: i, reason: collision with root package name */
    public sq1 f408194i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qc1)) {
            return false;
        }
        qc1 qc1Var = (qc1) fVar;
        return oy0.f.a(Integer.valueOf(this.f408189d), Integer.valueOf(qc1Var.f408189d)) && oy0.f.a(this.f408190e, qc1Var.f408190e) && oy0.f.a(Integer.valueOf(this.f408191f), Integer.valueOf(qc1Var.f408191f)) && oy0.f.a(this.f408192g, qc1Var.f408192g) && oy0.f.a(Long.valueOf(this.f408193h), Long.valueOf(qc1Var.f408193h)) && oy0.f.a(this.f408194i, qc1Var.f408194i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f408190e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f408189d);
            aVar.g(2, 8, linkedList);
            aVar.e(3, this.f408191f);
            kq1 kq1Var = this.f408192g;
            if (kq1Var != null) {
                aVar.i(4, kq1Var.computeSize());
                this.f408192g.writeFields(aVar);
            }
            aVar.h(5, this.f408193h);
            sq1 sq1Var = this.f408194i;
            if (sq1Var != null) {
                aVar.i(6, sq1Var.computeSize());
                this.f408194i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f408189d) + 0 + gl5.a.g(2, 8, linkedList) + gl5.a.e(3, this.f408191f);
            kq1 kq1Var2 = this.f408192g;
            if (kq1Var2 != null) {
                iE += gl5.a.i(4, kq1Var2.computeSize());
            }
            int iH = iE + gl5.a.h(5, this.f408193h);
            sq1 sq1Var2 = this.f408194i;
            return sq1Var2 != null ? iH + gl5.a.i(6, sq1Var2.computeSize()) : iH;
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
        qc1 qc1Var = (qc1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                qc1Var.f408189d = aVar3.g(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    sq1 sq1Var3 = new sq1();
                    if (bArr2 != null && bArr2.length > 0) {
                        sq1Var3.parseFrom(bArr2);
                    }
                    qc1Var.f408190e.add(sq1Var3);
                }
                return 0;
            case 3:
                qc1Var.f408191f = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    kq1 kq1Var3 = new kq1();
                    if (bArr3 != null && bArr3.length > 0) {
                        kq1Var3.parseFrom(bArr3);
                    }
                    qc1Var.f408192g = kq1Var3;
                }
                return 0;
            case 5:
                qc1Var.f408193h = aVar3.i(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    sq1 sq1Var4 = new sq1();
                    if (bArr4 != null && bArr4.length > 0) {
                        sq1Var4.parseFrom(bArr4);
                    }
                    qc1Var.f408194i = sq1Var4;
                }
                return 0;
            default:
                return -1;
        }
    }
}
