package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class ii6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f401628d;

    /* renamed from: e */
    public LinkedList f401629e = new LinkedList();

    /* renamed from: f */
    public LinkedList f401630f = new LinkedList();

    /* renamed from: g */
    public LinkedList f401631g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ii6)) {
            return false;
        }
        ii6 ii6Var = (ii6) fVar;
        return oy0.f.a(this.f401628d, ii6Var.f401628d) && oy0.f.a(this.f401629e, ii6Var.f401629e) && oy0.f.a(this.f401630f, ii6Var.f401630f) && oy0.f.a(this.f401631g, ii6Var.f401631g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f401628d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, this.f401629e);
            aVar.g(3, 8, this.f401630f);
            aVar.g(4, 8, this.f401631g);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f401628d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.g(2, 8, this.f401629e) + gl5.a.g(3, 8, this.f401630f) + gl5.a.g(4, 8, this.f401631g);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f401629e.clear();
            this.f401630f.clear();
            this.f401631g.clear();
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
        ii6 ii6Var = (ii6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ii6Var.f401628d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                t66 t66Var = new t66();
                if (bArr2 != null && bArr2.length > 0) {
                    t66Var.parseFrom(bArr2);
                }
                ii6Var.f401629e.add(t66Var);
            }
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                t66 t66Var2 = new t66();
                if (bArr3 != null && bArr3.length > 0) {
                    t66Var2.parseFrom(bArr3);
                }
                ii6Var.f401630f.add(t66Var2);
            }
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i19 = 0; i19 < size3; i19++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
            s20 s20Var = new s20();
            if (bArr4 != null && bArr4.length > 0) {
                s20Var.parseFrom(bArr4);
            }
            ii6Var.f401631g.add(s20Var);
        }
        return 0;
    }
}
