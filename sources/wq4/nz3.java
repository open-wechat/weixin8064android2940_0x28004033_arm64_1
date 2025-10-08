package wq4;

/* loaded from: classes3.dex */
public class nz3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f406155d;

    /* renamed from: e, reason: collision with root package name */
    public int f406156e;

    /* renamed from: f, reason: collision with root package name */
    public int f406157f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f406158g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nz3)) {
            return false;
        }
        nz3 nz3Var = (nz3) fVar;
        return oy0.f.a(Integer.valueOf(this.f406155d), Integer.valueOf(nz3Var.f406155d)) && oy0.f.a(Integer.valueOf(this.f406156e), Integer.valueOf(nz3Var.f406156e)) && oy0.f.a(Integer.valueOf(this.f406157f), Integer.valueOf(nz3Var.f406157f)) && oy0.f.a(Boolean.valueOf(this.f406158g), Boolean.valueOf(nz3Var.f406158g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f406155d);
            aVar.e(2, this.f406156e);
            aVar.e(3, this.f406157f);
            aVar.a(4, this.f406158g);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f406155d) + 0 + gl5.a.e(2, this.f406156e) + gl5.a.e(3, this.f406157f) + gl5.a.a(4, this.f406158g);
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
        nz3 nz3Var = (nz3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            nz3Var.f406155d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            nz3Var.f406156e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            nz3Var.f406157f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        nz3Var.f406158g = aVar3.c(iIntValue);
        return 0;
    }
}
