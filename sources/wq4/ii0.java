package wq4;

/* loaded from: classes8.dex */
public class ii0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f401602d;

    /* renamed from: e, reason: collision with root package name */
    public int f401603e;

    /* renamed from: f, reason: collision with root package name */
    public int f401604f;

    /* renamed from: g, reason: collision with root package name */
    public int f401605g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ii0)) {
            return false;
        }
        ii0 ii0Var = (ii0) fVar;
        return oy0.f.a(Integer.valueOf(this.f401602d), Integer.valueOf(ii0Var.f401602d)) && oy0.f.a(Integer.valueOf(this.f401603e), Integer.valueOf(ii0Var.f401603e)) && oy0.f.a(Integer.valueOf(this.f401604f), Integer.valueOf(ii0Var.f401604f)) && oy0.f.a(Integer.valueOf(this.f401605g), Integer.valueOf(ii0Var.f401605g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f401602d);
            aVar.e(2, this.f401603e);
            aVar.e(3, this.f401604f);
            aVar.e(4, this.f401605g);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f401602d) + 0 + gl5.a.e(2, this.f401603e) + gl5.a.e(3, this.f401604f) + gl5.a.e(4, this.f401605g);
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
        ii0 ii0Var = (ii0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ii0Var.f401602d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            ii0Var.f401603e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            ii0Var.f401604f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        ii0Var.f401605g = aVar3.g(iIntValue);
        return 0;
    }
}
