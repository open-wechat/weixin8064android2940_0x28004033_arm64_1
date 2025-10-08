package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class tq4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public n05 f410946d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f410947e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public String f410948f;

    /* renamed from: g, reason: collision with root package name */
    public g86 f410949g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tq4)) {
            return false;
        }
        tq4 tq4Var = (tq4) fVar;
        return oy0.f.a(this.f410946d, tq4Var.f410946d) && oy0.f.a(this.f410947e, tq4Var.f410947e) && oy0.f.a(this.f410948f, tq4Var.f410948f) && oy0.f.a(this.f410949g, tq4Var.f410949g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f410947e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            n05 n05Var = this.f410946d;
            if (n05Var != null) {
                aVar.i(1, n05Var.computeSize());
                this.f410946d.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            String str = this.f410948f;
            if (str != null) {
                aVar.j(3, str);
            }
            g86 g86Var = this.f410949g;
            if (g86Var != null) {
                aVar.i(4, g86Var.computeSize());
                this.f410949g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            n05 n05Var2 = this.f410946d;
            int i17 = (n05Var2 != null ? 0 + gl5.a.i(1, n05Var2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList);
            String str2 = this.f410948f;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            g86 g86Var2 = this.f410949g;
            return g86Var2 != null ? i17 + gl5.a.i(4, g86Var2.computeSize()) : i17;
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
        tq4 tq4Var = (tq4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                n05 n05Var3 = new n05();
                if (bArr2 != null && bArr2.length > 0) {
                    n05Var3.parseFrom(bArr2);
                }
                tq4Var.f410946d = n05Var3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                zt5 zt5Var = new zt5();
                if (bArr3 != null && bArr3.length > 0) {
                    zt5Var.parseFrom(bArr3);
                }
                tq4Var.f410947e.add(zt5Var);
            }
            return 0;
        }
        if (iIntValue == 3) {
            tq4Var.f410948f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
            g86 g86Var3 = new g86();
            if (bArr4 != null && bArr4.length > 0) {
                g86Var3.parseFrom(bArr4);
            }
            tq4Var.f410949g = g86Var3;
        }
        return 0;
    }
}
