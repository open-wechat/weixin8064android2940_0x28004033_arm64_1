package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class d9 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f397229d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public x66 f397230e;

    /* renamed from: f, reason: collision with root package name */
    public long f397231f;

    /* renamed from: g, reason: collision with root package name */
    public a9 f397232g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d9)) {
            return false;
        }
        d9 d9Var = (d9) fVar;
        return oy0.f.a(this.f397229d, d9Var.f397229d) && oy0.f.a(this.f397230e, d9Var.f397230e) && oy0.f.a(Long.valueOf(this.f397231f), Long.valueOf(d9Var.f397231f)) && oy0.f.a(this.f397232g, d9Var.f397232g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f397229d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            x66 x66Var = this.f397230e;
            if (x66Var != null) {
                aVar.i(2, x66Var.computeSize());
                this.f397230e.writeFields(aVar);
            }
            aVar.h(3, this.f397231f);
            a9 a9Var = this.f397232g;
            if (a9Var != null) {
                aVar.i(4, a9Var.computeSize());
                this.f397232g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0;
            x66 x66Var2 = this.f397230e;
            if (x66Var2 != null) {
                iG += gl5.a.i(2, x66Var2.computeSize());
            }
            int iH = iG + gl5.a.h(3, this.f397231f);
            a9 a9Var2 = this.f397232g;
            return a9Var2 != null ? iH + gl5.a.i(4, a9Var2.computeSize()) : iH;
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
        d9 d9Var = (d9) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                c9 c9Var = new c9();
                if (bArr2 != null && bArr2.length > 0) {
                    c9Var.parseFrom(bArr2);
                }
                d9Var.f397229d.add(c9Var);
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                x66 x66Var3 = new x66();
                if (bArr3 != null && bArr3.length > 0) {
                    x66Var3.parseFrom(bArr3);
                }
                d9Var.f397230e = x66Var3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            d9Var.f397231f = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i19 = 0; i19 < size3; i19++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
            a9 a9Var3 = new a9();
            if (bArr4 != null && bArr4.length > 0) {
                a9Var3.parseFrom(bArr4);
            }
            d9Var.f397232g = a9Var3;
        }
        return 0;
    }
}
