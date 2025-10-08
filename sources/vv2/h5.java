package vv2;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class h5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f386467d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f386468e = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h5)) {
            return false;
        }
        h5 h5Var = (h5) fVar;
        return oy0.f.a(Integer.valueOf(this.f386467d), Integer.valueOf(h5Var.f386467d)) && oy0.f.a(this.f386468e, h5Var.f386468e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f386468e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f386467d);
            aVar.g(2, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f386467d) + 0 + gl5.a.g(2, 8, linkedList);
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
        h5 h5Var = (h5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            h5Var.f386467d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            z zVar = new z();
            if (bArr2 != null && bArr2.length > 0) {
                zVar.parseFrom(bArr2);
            }
            h5Var.f386468e.add(zVar);
        }
        return 0;
    }
}
