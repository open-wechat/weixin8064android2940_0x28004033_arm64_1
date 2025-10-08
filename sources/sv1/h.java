package sv1;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class h extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public c f359338d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f359339e;

    /* renamed from: f, reason: collision with root package name */
    public int f359340f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h)) {
            return false;
        }
        h hVar = (h) fVar;
        return oy0.f.a(this.f359338d, hVar.f359338d) && oy0.f.a(this.f359339e, hVar.f359339e) && oy0.f.a(Integer.valueOf(this.f359340f), Integer.valueOf(hVar.f359340f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            c cVar = this.f359338d;
            if (cVar != null) {
                aVar.i(1, cVar.computeSize());
                this.f359338d.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f359339e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            aVar.e(3, this.f359340f);
            return 0;
        }
        if (i16 == 1) {
            c cVar2 = this.f359338d;
            int i17 = cVar2 != null ? 0 + gl5.a.i(1, cVar2.computeSize()) : 0;
            com.tencent.mm.protobuf.g gVar2 = this.f359339e;
            if (gVar2 != null) {
                i17 += gl5.a.b(2, gVar2);
            }
            return i17 + gl5.a.e(3, this.f359340f);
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
        h hVar = (h) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                hVar.f359339e = aVar3.d(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            hVar.f359340f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            c cVar3 = new c();
            if (bArr != null && bArr.length > 0) {
                cVar3.parseFrom(bArr);
            }
            hVar.f359338d = cVar3;
        }
        return 0;
    }
}
