package wq4;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public class wz5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f413865d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public int f413866e;

    /* renamed from: f, reason: collision with root package name */
    public int f413867f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f413868g;

    /* renamed from: h, reason: collision with root package name */
    public int f413869h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wz5)) {
            return false;
        }
        wz5 wz5Var = (wz5) fVar;
        return oy0.f.a(this.f413865d, wz5Var.f413865d) && oy0.f.a(Integer.valueOf(this.f413866e), Integer.valueOf(wz5Var.f413866e)) && oy0.f.a(Integer.valueOf(this.f413867f), Integer.valueOf(wz5Var.f413867f)) && oy0.f.a(this.f413868g, wz5Var.f413868g) && oy0.f.a(Integer.valueOf(this.f413869h), Integer.valueOf(wz5Var.f413869h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f413865d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            aVar.e(2, this.f413866e);
            aVar.e(3, this.f413867f);
            com.tencent.mm.protobuf.g gVar = this.f413868g;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            aVar.e(5, this.f413869h);
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0 + gl5.a.e(2, this.f413866e) + gl5.a.e(3, this.f413867f);
            com.tencent.mm.protobuf.g gVar2 = this.f413868g;
            if (gVar2 != null) {
                iG += gl5.a.b(4, gVar2);
            }
            return iG + gl5.a.e(5, this.f413869h);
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
        wz5 wz5Var = (wz5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                uz5 uz5Var = new uz5();
                if (bArr2 != null && bArr2.length > 0) {
                    uz5Var.parseFrom(bArr2);
                }
                wz5Var.f413865d.add(uz5Var);
            }
            return 0;
        }
        if (iIntValue == 2) {
            wz5Var.f413866e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            wz5Var.f413867f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            wz5Var.f413868g = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        wz5Var.f413869h = aVar3.g(iIntValue);
        return 0;
    }
}
