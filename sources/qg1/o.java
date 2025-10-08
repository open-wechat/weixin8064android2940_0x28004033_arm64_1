package qg1;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class o extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public LinkedList f336811d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public int f336812e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o)) {
            return false;
        }
        o oVar = (o) fVar;
        return oy0.f.a(this.f336811d, oVar.f336811d) && oy0.f.a(Integer.valueOf(this.f336812e), Integer.valueOf(oVar.f336812e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, this.f336811d);
            aVar.e(2, this.f336812e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 8, this.f336811d) + 0 + gl5.a.e(2, this.f336812e);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f336811d.clear();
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
        o oVar = (o) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return -1;
            }
            oVar.f336812e = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            n nVar = new n();
            if (bArr2 != null && bArr2.length > 0) {
                nVar.parseFrom(bArr2);
            }
            oVar.f336811d.add(nVar);
        }
        return 0;
    }
}
