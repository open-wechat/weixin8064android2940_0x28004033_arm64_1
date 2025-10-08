package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class iv5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public hv5 f401909d;

    /* renamed from: e, reason: collision with root package name */
    public int f401910e;

    /* renamed from: f, reason: collision with root package name */
    public int f401911f;

    /* renamed from: h, reason: collision with root package name */
    public int f401913h;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f401912g = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f401914i = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof iv5)) {
            return false;
        }
        iv5 iv5Var = (iv5) fVar;
        return oy0.f.a(this.f401909d, iv5Var.f401909d) && oy0.f.a(Integer.valueOf(this.f401910e), Integer.valueOf(iv5Var.f401910e)) && oy0.f.a(Integer.valueOf(this.f401911f), Integer.valueOf(iv5Var.f401911f)) && oy0.f.a(this.f401912g, iv5Var.f401912g) && oy0.f.a(Integer.valueOf(this.f401913h), Integer.valueOf(iv5Var.f401913h)) && oy0.f.a(this.f401914i, iv5Var.f401914i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f401914i;
        LinkedList linkedList2 = this.f401912g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            hv5 hv5Var = this.f401909d;
            if (hv5Var != null) {
                aVar.i(1, hv5Var.computeSize());
                this.f401909d.writeFields(aVar);
            }
            aVar.e(2, this.f401910e);
            aVar.e(3, this.f401911f);
            aVar.g(4, 8, linkedList2);
            aVar.e(5, this.f401913h);
            aVar.g(6, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            hv5 hv5Var2 = this.f401909d;
            return (hv5Var2 != null ? 0 + gl5.a.i(1, hv5Var2.computeSize()) : 0) + gl5.a.e(2, this.f401910e) + gl5.a.e(3, this.f401911f) + gl5.a.g(4, 8, linkedList2) + gl5.a.e(5, this.f401913h) + gl5.a.g(6, 8, linkedList);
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
        iv5 iv5Var = (iv5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    hv5 hv5Var3 = new hv5();
                    if (bArr2 != null && bArr2.length > 0) {
                        hv5Var3.parseFrom(bArr2);
                    }
                    iv5Var.f401909d = hv5Var3;
                }
                return 0;
            case 2:
                iv5Var.f401910e = aVar3.g(iIntValue);
                return 0;
            case 3:
                iv5Var.f401911f = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    tv5 tv5Var = new tv5();
                    if (bArr3 != null && bArr3.length > 0) {
                        tv5Var.parseFrom(bArr3);
                    }
                    iv5Var.f401912g.add(tv5Var);
                }
                return 0;
            case 5:
                iv5Var.f401913h = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    lv5 lv5Var = new lv5();
                    if (bArr4 != null && bArr4.length > 0) {
                        lv5Var.parseFrom(bArr4);
                    }
                    iv5Var.f401914i.add(lv5Var);
                }
                return 0;
            default:
                return -1;
        }
    }
}
