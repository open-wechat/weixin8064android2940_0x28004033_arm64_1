package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class oq4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f406739d;

    /* renamed from: e */
    public LinkedList f406740e = new LinkedList();

    /* renamed from: f */
    public final LinkedList f406741f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof oq4)) {
            return false;
        }
        oq4 oq4Var = (oq4) fVar;
        return oy0.f.a(Integer.valueOf(this.f406739d), Integer.valueOf(oq4Var.f406739d)) && oy0.f.a(this.f406740e, oq4Var.f406740e) && oy0.f.a(this.f406741f, oq4Var.f406741f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f406741f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f406739d);
            aVar.k(2, 2, this.f406740e);
            aVar.g(3, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f406739d) + 0 + gl5.a.k(2, 2, this.f406740e) + gl5.a.g(3, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f406740e.clear();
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
        oq4 oq4Var = (oq4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            oq4Var.f406739d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            byte[] bArr2 = aVar3.d(iIntValue).f181696a;
            jl5.a aVar4 = new jl5.a(bArr2, 0, bArr2.length);
            LinkedList linkedList2 = new LinkedList();
            while (aVar4.f280927c < aVar4.f280926b) {
                linkedList2.add(Integer.valueOf(aVar4.f()));
            }
            oq4Var.f406740e = linkedList2;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr3 = (byte[]) linkedListJ.get(i17);
            lq4 lq4Var = new lq4();
            if (bArr3 != null && bArr3.length > 0) {
                lq4Var.parseFrom(bArr3);
            }
            oq4Var.f406741f.add(lq4Var);
        }
        return 0;
    }
}
