package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class vm5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f412654d;

    /* renamed from: e, reason: collision with root package name */
    public String f412655e;

    /* renamed from: f, reason: collision with root package name */
    public int f412656f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f412657g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vm5)) {
            return false;
        }
        vm5 vm5Var = (vm5) fVar;
        return oy0.f.a(this.f412654d, vm5Var.f412654d) && oy0.f.a(this.f412655e, vm5Var.f412655e) && oy0.f.a(Integer.valueOf(this.f412656f), Integer.valueOf(vm5Var.f412656f)) && oy0.f.a(this.f412657g, vm5Var.f412657g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f412657g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f412654d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f412655e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f412656f);
            aVar.g(4, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f412654d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f412655e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.e(3, this.f412656f) + gl5.a.g(4, 8, linkedList);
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
        vm5 vm5Var = (vm5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            vm5Var.f412654d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            vm5Var.f412655e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            vm5Var.f412656f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            k85 k85Var = new k85();
            if (bArr2 != null && bArr2.length > 0) {
                k85Var.parseFrom(bArr2);
            }
            vm5Var.f412657g.add(k85Var);
        }
        return 0;
    }
}
