package sv1;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class n extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public c f359348d;

    /* renamed from: e, reason: collision with root package name */
    public int f359349e;

    /* renamed from: f, reason: collision with root package name */
    public int f359350f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n)) {
            return false;
        }
        n nVar = (n) fVar;
        return oy0.f.a(this.f359348d, nVar.f359348d) && oy0.f.a(Integer.valueOf(this.f359349e), Integer.valueOf(nVar.f359349e)) && oy0.f.a(Integer.valueOf(this.f359350f), Integer.valueOf(nVar.f359350f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            c cVar = this.f359348d;
            if (cVar != null) {
                aVar.i(1, cVar.computeSize());
                this.f359348d.writeFields(aVar);
            }
            aVar.e(2, this.f359349e);
            aVar.e(3, this.f359350f);
            return 0;
        }
        if (i16 == 1) {
            c cVar2 = this.f359348d;
            return (cVar2 != null ? 0 + gl5.a.i(1, cVar2.computeSize()) : 0) + gl5.a.e(2, this.f359349e) + gl5.a.e(3, this.f359350f);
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
        n nVar = (n) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                nVar.f359349e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            nVar.f359350f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            c cVar3 = new c();
            if (bArr != null && bArr.length > 0) {
                cVar3.parseFrom(bArr);
            }
            nVar.f359348d = cVar3;
        }
        return 0;
    }
}
