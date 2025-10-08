package ug1;

/* loaded from: classes2.dex */
public class c extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f372782d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f372783e;

    /* renamed from: f, reason: collision with root package name */
    public long f372784f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c)) {
            return false;
        }
        c cVar = (c) fVar;
        return oy0.f.a(Long.valueOf(this.f372782d), Long.valueOf(cVar.f372782d)) && oy0.f.a(this.f372783e, cVar.f372783e) && oy0.f.a(Long.valueOf(this.f372784f), Long.valueOf(cVar.f372784f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f372782d);
            com.tencent.mm.protobuf.g gVar = this.f372783e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            aVar.h(3, this.f372784f);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f372782d) + 0;
            com.tencent.mm.protobuf.g gVar2 = this.f372783e;
            if (gVar2 != null) {
                iH += gl5.a.b(2, gVar2);
            }
            return iH + gl5.a.h(3, this.f372784f);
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
        c cVar = (c) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            cVar.f372782d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            cVar.f372783e = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        cVar.f372784f = aVar3.i(iIntValue);
        return 0;
    }
}
