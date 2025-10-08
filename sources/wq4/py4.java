package wq4;

/* loaded from: classes10.dex */
public class py4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public double f407788d;

    /* renamed from: e, reason: collision with root package name */
    public double f407789e;

    /* renamed from: f, reason: collision with root package name */
    public double f407790f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof py4)) {
            return false;
        }
        py4 py4Var = (py4) fVar;
        return oy0.f.a(Double.valueOf(this.f407788d), Double.valueOf(py4Var.f407788d)) && oy0.f.a(Double.valueOf(this.f407789e), Double.valueOf(py4Var.f407789e)) && oy0.f.a(Double.valueOf(this.f407790f), Double.valueOf(py4Var.f407790f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.c(1, this.f407788d);
            aVar.c(2, this.f407789e);
            aVar.c(3, this.f407790f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.c(1, this.f407788d) + 0 + gl5.a.c(2, this.f407789e) + gl5.a.c(3, this.f407790f);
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
        py4 py4Var = (py4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            py4Var.f407788d = aVar3.e(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            py4Var.f407789e = aVar3.e(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        py4Var.f407790f = aVar3.e(iIntValue);
        return 0;
    }
}
