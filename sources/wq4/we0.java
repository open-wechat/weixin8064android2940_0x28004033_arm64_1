package wq4;

/* loaded from: classes4.dex */
public class we0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f413303d;

    /* renamed from: e, reason: collision with root package name */
    public int f413304e;

    /* renamed from: f, reason: collision with root package name */
    public float f413305f;

    /* renamed from: g, reason: collision with root package name */
    public float f413306g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof we0)) {
            return false;
        }
        we0 we0Var = (we0) fVar;
        return oy0.f.a(Integer.valueOf(this.f413303d), Integer.valueOf(we0Var.f413303d)) && oy0.f.a(Integer.valueOf(this.f413304e), Integer.valueOf(we0Var.f413304e)) && oy0.f.a(Float.valueOf(this.f413305f), Float.valueOf(we0Var.f413305f)) && oy0.f.a(Float.valueOf(this.f413306g), Float.valueOf(we0Var.f413306g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f413303d);
            aVar.e(2, this.f413304e);
            aVar.d(3, this.f413305f);
            aVar.d(4, this.f413306g);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f413303d) + 0 + gl5.a.e(2, this.f413304e) + gl5.a.d(3, this.f413305f) + gl5.a.d(4, this.f413306g);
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
        we0 we0Var = (we0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            we0Var.f413303d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            we0Var.f413304e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            we0Var.f413305f = aVar3.f(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        we0Var.f413306g = aVar3.f(iIntValue);
        return 0;
    }
}
