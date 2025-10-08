package vv2;

/* loaded from: classes4.dex */
public class w4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f386873d;

    /* renamed from: e, reason: collision with root package name */
    public long f386874e;

    /* renamed from: f, reason: collision with root package name */
    public int f386875f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof w4)) {
            return false;
        }
        w4 w4Var = (w4) fVar;
        return oy0.f.a(Long.valueOf(this.f386873d), Long.valueOf(w4Var.f386873d)) && oy0.f.a(Long.valueOf(this.f386874e), Long.valueOf(w4Var.f386874e)) && oy0.f.a(Integer.valueOf(this.f386875f), Integer.valueOf(w4Var.f386875f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f386873d);
            aVar.h(2, this.f386874e);
            aVar.e(3, this.f386875f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f386873d) + 0 + gl5.a.h(2, this.f386874e) + gl5.a.e(3, this.f386875f);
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
        w4 w4Var = (w4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            w4Var.f386873d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            w4Var.f386874e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        w4Var.f386875f = aVar3.g(iIntValue);
        return 0;
    }
}
