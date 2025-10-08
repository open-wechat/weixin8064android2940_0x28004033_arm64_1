package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class nd6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f405602d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f405603e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f405604f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nd6)) {
            return false;
        }
        nd6 nd6Var = (nd6) fVar;
        return oy0.f.a(this.f405602d, nd6Var.f405602d) && oy0.f.a(this.f405603e, nd6Var.f405603e) && oy0.f.a(this.f405604f, nd6Var.f405604f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f405603e;
        LinkedList linkedList2 = this.f405602d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList2);
            aVar.g(2, 8, linkedList);
            com.tencent.mm.protobuf.g gVar = this.f405604f;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList2) + 0 + gl5.a.g(2, 8, linkedList);
            com.tencent.mm.protobuf.g gVar2 = this.f405604f;
            return gVar2 != null ? iG + gl5.a.b(3, gVar2) : iG;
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
        nd6 nd6Var = (nd6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                pd6 pd6Var = new pd6();
                if (bArr2 != null && bArr2.length > 0) {
                    pd6Var.parseFrom(bArr2);
                }
                nd6Var.f405602d.add(pd6Var);
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            nd6Var.f405604f = aVar3.d(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            md6 md6Var = new md6();
            if (bArr3 != null && bArr3.length > 0) {
                md6Var.parseFrom(bArr3);
            }
            nd6Var.f405603e.add(md6Var);
        }
        return 0;
    }
}
