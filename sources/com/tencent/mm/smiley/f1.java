package com.tencent.mm.smiley;

/* loaded from: classes10.dex */
public class f1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f182767d;

    /* renamed from: e, reason: collision with root package name */
    public int f182768e;

    /* renamed from: f, reason: collision with root package name */
    public int f182769f;

    /* renamed from: g, reason: collision with root package name */
    public int f182770g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f1)) {
            return false;
        }
        f1 f1Var = (f1) fVar;
        return oy0.f.a(Integer.valueOf(this.f182767d), Integer.valueOf(f1Var.f182767d)) && oy0.f.a(Integer.valueOf(this.f182768e), Integer.valueOf(f1Var.f182768e)) && oy0.f.a(Integer.valueOf(this.f182769f), Integer.valueOf(f1Var.f182769f)) && oy0.f.a(Integer.valueOf(this.f182770g), Integer.valueOf(f1Var.f182770g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f182767d);
            aVar.e(2, this.f182768e);
            aVar.e(3, this.f182769f);
            aVar.e(4, this.f182770g);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f182767d) + 0 + gl5.a.e(2, this.f182768e) + gl5.a.e(3, this.f182769f) + gl5.a.e(4, this.f182770g);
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
        f1 f1Var = (f1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            f1Var.f182767d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            f1Var.f182768e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            f1Var.f182769f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        f1Var.f182770g = aVar3.g(iIntValue);
        return 0;
    }
}
