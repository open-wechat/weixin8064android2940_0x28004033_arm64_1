package sv1;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class b extends j {

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f359319e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b)) {
            return false;
        }
        b bVar = (b) fVar;
        return oy0.f.a(this.f359342d, bVar.f359342d) && oy0.f.a(this.f359319e, bVar.f359319e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            e eVar = this.f359342d;
            if (eVar != null) {
                aVar.i(1, eVar.computeSize());
                this.f359342d.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f359319e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            e eVar2 = this.f359342d;
            int i17 = eVar2 != null ? 0 + gl5.a.i(1, eVar2.computeSize()) : 0;
            com.tencent.mm.protobuf.g gVar2 = this.f359319e;
            return gVar2 != null ? i17 + gl5.a.b(2, gVar2) : i17;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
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
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return -1;
            }
            bVar.f359319e = aVar3.d(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            e eVar3 = new e();
            if (bArr != null && bArr.length > 0) {
                eVar3.parseFrom(bArr);
            }
            bVar.f359342d = eVar3;
        }
        return 0;
    }
}
