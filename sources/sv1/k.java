package sv1;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class k extends i {

    /* renamed from: e */
    public com.tencent.mm.protobuf.g f359343e;

    /* renamed from: f */
    public int f359344f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k)) {
            return false;
        }
        k kVar = (k) fVar;
        return oy0.f.a(this.f359341d, kVar.f359341d) && oy0.f.a(this.f359343e, kVar.f359343e) && oy0.f.a(Integer.valueOf(this.f359344f), Integer.valueOf(kVar.f359344f));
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
            com.tencent.mm.protobuf.g gVar = this.f359343e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            aVar.e(3, this.f359344f);
            return 0;
        }
        if (i16 == 1) {
            d dVar2 = this.f359341d;
            int i17 = dVar2 != null ? 0 + gl5.a.i(1, dVar2.computeSize()) : 0;
            com.tencent.mm.protobuf.g gVar2 = this.f359343e;
            if (gVar2 != null) {
                i17 += gl5.a.b(2, gVar2);
            }
            return i17 + gl5.a.e(3, this.f359344f);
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
        k kVar = (k) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                kVar.f359343e = aVar3.d(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            kVar.f359344f = aVar3.g(iIntValue);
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
            kVar.f359341d = dVar3;
        }
        return 0;
    }
}
