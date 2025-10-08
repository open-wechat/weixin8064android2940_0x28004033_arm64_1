package wq4;

/* loaded from: classes4.dex */
public class sr6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f410136d;

    /* renamed from: e, reason: collision with root package name */
    public int f410137e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sr6)) {
            return false;
        }
        sr6 sr6Var = (sr6) fVar;
        return oy0.f.a(Long.valueOf(this.f410136d), Long.valueOf(sr6Var.f410136d)) && oy0.f.a(Integer.valueOf(this.f410137e), Integer.valueOf(sr6Var.f410137e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f410136d);
            aVar.e(2, this.f410137e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f410136d) + 0 + gl5.a.e(2, this.f410137e);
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
        sr6 sr6Var = (sr6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            sr6Var.f410136d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        sr6Var.f410137e = aVar3.g(iIntValue);
        return 0;
    }
}
