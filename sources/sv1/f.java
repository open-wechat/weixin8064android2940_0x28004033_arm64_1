package sv1;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class f extends i {

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f359324e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f359325f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f)) {
            return false;
        }
        f fVar2 = (f) fVar;
        return oy0.f.a(this.f359341d, fVar2.f359341d) && oy0.f.a(this.f359324e, fVar2.f359324e) && oy0.f.a(this.f359325f, fVar2.f359325f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            d dVar = this.f359341d;
            if (dVar != null) {
                aVar.i(1, dVar.computeSize());
                this.f359341d.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f359324e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f359325f;
            if (gVar2 != null) {
                aVar.b(3, gVar2);
            }
            return 0;
        }
        if (i16 == 1) {
            d dVar2 = this.f359341d;
            int i17 = dVar2 != null ? 0 + gl5.a.i(1, dVar2.computeSize()) : 0;
            com.tencent.mm.protobuf.g gVar3 = this.f359324e;
            if (gVar3 != null) {
                i17 += gl5.a.b(2, gVar3);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f359325f;
            return gVar4 != null ? i17 + gl5.a.b(3, gVar4) : i17;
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
        f fVar = (f) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                fVar.f359324e = aVar3.d(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            fVar.f359325f = aVar3.d(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            d dVar3 = new d();
            if (bArr != null && bArr.length > 0) {
                dVar3.parseFrom(bArr);
            }
            fVar.f359341d = dVar3;
        }
        return 0;
    }
}
