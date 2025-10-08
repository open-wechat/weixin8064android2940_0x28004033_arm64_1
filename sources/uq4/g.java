package uq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class g extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f375114d;

    /* renamed from: e, reason: collision with root package name */
    public int f375115e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f375116f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f375117g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g)) {
            return false;
        }
        g gVar = (g) fVar;
        return oy0.f.a(Integer.valueOf(this.f375114d), Integer.valueOf(gVar.f375114d)) && oy0.f.a(Integer.valueOf(this.f375115e), Integer.valueOf(gVar.f375115e)) && oy0.f.a(this.f375116f, gVar.f375116f) && oy0.f.a(this.f375117g, gVar.f375117g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f375116f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f375114d);
            aVar.e(2, this.f375115e);
            aVar.g(3, 8, linkedList);
            com.tencent.mm.protobuf.g gVar = this.f375117g;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f375114d) + 0 + gl5.a.e(2, this.f375115e) + gl5.a.g(3, 8, linkedList);
            com.tencent.mm.protobuf.g gVar2 = this.f375117g;
            return gVar2 != null ? iE + gl5.a.b(4, gVar2) : iE;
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
        g gVar3 = (g) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            gVar3.f375114d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            gVar3.f375115e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            gVar3.f375117g = aVar3.d(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            b bVar = new b();
            if (bArr2 != null && bArr2.length > 0) {
                bVar.parseFrom(bArr2);
            }
            gVar3.f375116f.add(bVar);
        }
        return 0;
    }
}
