package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class zb extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f415908d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f415909e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public int f415910f;

    /* renamed from: g, reason: collision with root package name */
    public int f415911g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zb)) {
            return false;
        }
        zb zbVar = (zb) fVar;
        return oy0.f.a(Integer.valueOf(this.f415908d), Integer.valueOf(zbVar.f415908d)) && oy0.f.a(this.f415909e, zbVar.f415909e) && oy0.f.a(Integer.valueOf(this.f415910f), Integer.valueOf(zbVar.f415910f)) && oy0.f.a(Integer.valueOf(this.f415911g), Integer.valueOf(zbVar.f415911g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f415909e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f415908d);
            aVar.g(2, 8, linkedList);
            aVar.e(3, this.f415910f);
            aVar.e(4, this.f415911g);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f415908d) + 0 + gl5.a.g(2, 8, linkedList) + gl5.a.e(3, this.f415910f) + gl5.a.e(4, this.f415911g);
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
        zb zbVar = (zb) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            zbVar.f415908d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                zbVar.f415910f = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            zbVar.f415911g = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            yb ybVar = new yb();
            if (bArr2 != null && bArr2.length > 0) {
                ybVar.parseFrom(bArr2);
            }
            zbVar.f415909e.add(ybVar);
        }
        return 0;
    }
}
