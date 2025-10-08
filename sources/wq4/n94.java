package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class n94 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f405523d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public int f405524e;

    /* renamed from: f, reason: collision with root package name */
    public int f405525f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f405526g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n94)) {
            return false;
        }
        n94 n94Var = (n94) fVar;
        return oy0.f.a(this.f405523d, n94Var.f405523d) && oy0.f.a(Integer.valueOf(this.f405524e), Integer.valueOf(n94Var.f405524e)) && oy0.f.a(Integer.valueOf(this.f405525f), Integer.valueOf(n94Var.f405525f)) && oy0.f.a(this.f405526g, n94Var.f405526g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f405523d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            aVar.e(2, this.f405524e);
            aVar.e(3, this.f405525f);
            com.tencent.mm.protobuf.g gVar = this.f405526g;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0 + gl5.a.e(2, this.f405524e) + gl5.a.e(3, this.f405525f);
            com.tencent.mm.protobuf.g gVar2 = this.f405526g;
            return gVar2 != null ? iG + gl5.a.b(4, gVar2) : iG;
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
        n94 n94Var = (n94) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                n94Var.f405524e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                n94Var.f405525f = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            n94Var.f405526g = aVar3.d(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            ss0 ss0Var = new ss0();
            if (bArr2 != null && bArr2.length > 0) {
                ss0Var.parseFrom(bArr2);
            }
            n94Var.f405523d.add(ss0Var);
        }
        return 0;
    }
}
