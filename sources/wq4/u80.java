package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class u80 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public oh5 f411396d;

    /* renamed from: e, reason: collision with root package name */
    public int f411397e;

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f411398f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u80)) {
            return false;
        }
        u80 u80Var = (u80) fVar;
        return oy0.f.a(this.f411396d, u80Var.f411396d) && oy0.f.a(Integer.valueOf(this.f411397e), Integer.valueOf(u80Var.f411397e)) && oy0.f.a(this.f411398f, u80Var.f411398f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            oh5 oh5Var = this.f411396d;
            if (oh5Var != null) {
                aVar.i(1, oh5Var.computeSize());
                this.f411396d.writeFields(aVar);
            }
            aVar.e(2, this.f411397e);
            aVar.k(3, 2, this.f411398f);
            return 0;
        }
        if (i16 == 1) {
            oh5 oh5Var2 = this.f411396d;
            return (oh5Var2 != null ? 0 + gl5.a.i(1, oh5Var2.computeSize()) : 0) + gl5.a.e(2, this.f411397e) + gl5.a.k(3, 2, this.f411398f);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f411398f.clear();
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
        u80 u80Var = (u80) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                u80Var.f411397e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            byte[] bArr2 = aVar3.d(iIntValue).f181696a;
            jl5.a aVar4 = new jl5.a(bArr2, 0, bArr2.length);
            LinkedList linkedList = new LinkedList();
            while (aVar4.f280927c < aVar4.f280926b) {
                linkedList.add(Integer.valueOf(aVar4.f()));
            }
            u80Var.f411398f = linkedList;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr3 = (byte[]) linkedListJ.get(i17);
            oh5 oh5Var3 = new oh5();
            if (bArr3 != null && bArr3.length > 0) {
                oh5Var3.b(bArr3);
            }
            u80Var.f411396d = oh5Var3;
        }
        return 0;
    }
}
