package uq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class b extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f375079d;

    /* renamed from: e, reason: collision with root package name */
    public int f375080e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f375081f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public int f375082g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b)) {
            return false;
        }
        b bVar = (b) fVar;
        return oy0.f.a(Integer.valueOf(this.f375079d), Integer.valueOf(bVar.f375079d)) && oy0.f.a(Integer.valueOf(this.f375080e), Integer.valueOf(bVar.f375080e)) && oy0.f.a(this.f375081f, bVar.f375081f) && oy0.f.a(Integer.valueOf(this.f375082g), Integer.valueOf(bVar.f375082g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f375081f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f375079d);
            aVar.e(2, this.f375080e);
            aVar.g(3, 8, linkedList);
            aVar.e(4, this.f375082g);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f375079d) + 0 + gl5.a.e(2, this.f375080e) + gl5.a.g(3, 8, linkedList) + gl5.a.e(4, this.f375082g);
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
        b bVar = (b) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            bVar.f375079d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            bVar.f375080e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            bVar.f375082g = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            a aVar4 = new a();
            if (bArr2 != null && bArr2.length > 0) {
                aVar4.parseFrom(bArr2);
            }
            bVar.f375081f.add(aVar4);
        }
        return 0;
    }
}
