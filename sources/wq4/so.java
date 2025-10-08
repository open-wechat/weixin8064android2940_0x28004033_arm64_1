package wq4;

/* loaded from: classes8.dex */
public class so extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f410048d;

    /* renamed from: e */
    public com.tencent.mm.protobuf.g f410049e;

    /* renamed from: f */
    public long f410050f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof so)) {
            return false;
        }
        so soVar = (so) fVar;
        return oy0.f.a(Integer.valueOf(this.f410048d), Integer.valueOf(soVar.f410048d)) && oy0.f.a(this.f410049e, soVar.f410049e) && oy0.f.a(Long.valueOf(this.f410050f), Long.valueOf(soVar.f410050f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f410048d);
            com.tencent.mm.protobuf.g gVar = this.f410049e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            aVar.h(3, this.f410050f);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f410048d) + 0;
            com.tencent.mm.protobuf.g gVar2 = this.f410049e;
            if (gVar2 != null) {
                iE += gl5.a.b(2, gVar2);
            }
            return iE + gl5.a.h(3, this.f410050f);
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
        so soVar = (so) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            soVar.f410048d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            soVar.f410049e = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        soVar.f410050f = aVar3.i(iIntValue);
        return 0;
    }
}
