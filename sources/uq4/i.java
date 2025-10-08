package uq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class i extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f375126d;

    /* renamed from: e, reason: collision with root package name */
    public int f375127e;

    /* renamed from: f, reason: collision with root package name */
    public int f375128f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f375129g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f375130h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i)) {
            return false;
        }
        i iVar = (i) fVar;
        return oy0.f.a(Integer.valueOf(this.f375126d), Integer.valueOf(iVar.f375126d)) && oy0.f.a(Integer.valueOf(this.f375127e), Integer.valueOf(iVar.f375127e)) && oy0.f.a(Integer.valueOf(this.f375128f), Integer.valueOf(iVar.f375128f)) && oy0.f.a(this.f375129g, iVar.f375129g) && oy0.f.a(this.f375130h, iVar.f375130h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f375129g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f375126d);
            aVar.e(2, this.f375127e);
            aVar.e(3, this.f375128f);
            aVar.g(4, 8, linkedList);
            com.tencent.mm.protobuf.g gVar = this.f375130h;
            if (gVar != null) {
                aVar.b(5, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f375126d) + 0 + gl5.a.e(2, this.f375127e) + gl5.a.e(3, this.f375128f) + gl5.a.g(4, 8, linkedList);
            com.tencent.mm.protobuf.g gVar2 = this.f375130h;
            return gVar2 != null ? iE + gl5.a.b(5, gVar2) : iE;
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
        i iVar = (i) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            iVar.f375126d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            iVar.f375127e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            iVar.f375128f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            iVar.f375130h = aVar3.d(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            e eVar = new e();
            if (bArr2 != null && bArr2.length > 0) {
                eVar.parseFrom(bArr2);
            }
            iVar.f375129g.add(eVar);
        }
        return 0;
    }
}
