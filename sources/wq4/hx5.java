package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class hx5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f401132d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f401133e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public int f401134f;

    /* renamed from: g, reason: collision with root package name */
    public int f401135g;

    /* renamed from: h, reason: collision with root package name */
    public int f401136h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hx5)) {
            return false;
        }
        hx5 hx5Var = (hx5) fVar;
        return oy0.f.a(Integer.valueOf(this.f401132d), Integer.valueOf(hx5Var.f401132d)) && oy0.f.a(this.f401133e, hx5Var.f401133e) && oy0.f.a(Integer.valueOf(this.f401134f), Integer.valueOf(hx5Var.f401134f)) && oy0.f.a(Integer.valueOf(this.f401135g), Integer.valueOf(hx5Var.f401135g)) && oy0.f.a(Integer.valueOf(this.f401136h), Integer.valueOf(hx5Var.f401136h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f401133e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f401132d);
            aVar.g(2, 8, linkedList);
            aVar.e(3, this.f401134f);
            aVar.e(4, this.f401135g);
            aVar.e(5, this.f401136h);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f401132d) + 0 + gl5.a.g(2, 8, linkedList) + gl5.a.e(3, this.f401134f) + gl5.a.e(4, this.f401135g) + gl5.a.e(5, this.f401136h);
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
        hx5 hx5Var = (hx5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            hx5Var.f401132d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                hx5Var.f401134f = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue == 4) {
                hx5Var.f401135g = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            hx5Var.f401136h = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            hw5 hw5Var = new hw5();
            if (bArr2 != null && bArr2.length > 0) {
                hw5Var.parseFrom(bArr2);
            }
            hx5Var.f401133e.add(hw5Var);
        }
        return 0;
    }
}
