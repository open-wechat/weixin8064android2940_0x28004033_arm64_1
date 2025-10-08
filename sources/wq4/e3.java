package wq4;

/* loaded from: classes4.dex */
public class e3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f397871d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f397872e;

    /* renamed from: f, reason: collision with root package name */
    public long f397873f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e3)) {
            return false;
        }
        e3 e3Var = (e3) fVar;
        return oy0.f.a(Integer.valueOf(this.f397871d), Integer.valueOf(e3Var.f397871d)) && oy0.f.a(this.f397872e, e3Var.f397872e) && oy0.f.a(Long.valueOf(this.f397873f), Long.valueOf(e3Var.f397873f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f397871d);
            com.tencent.mm.protobuf.g gVar = this.f397872e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            aVar.h(3, this.f397873f);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f397871d) + 0;
            com.tencent.mm.protobuf.g gVar2 = this.f397872e;
            if (gVar2 != null) {
                iE += gl5.a.b(2, gVar2);
            }
            return iE + gl5.a.h(3, this.f397873f);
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
        e3 e3Var = (e3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            e3Var.f397871d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            e3Var.f397872e = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        e3Var.f397873f = aVar3.i(iIntValue);
        return 0;
    }
}
