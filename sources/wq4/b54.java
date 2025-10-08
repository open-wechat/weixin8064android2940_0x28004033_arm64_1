package wq4;

/* loaded from: classes2.dex */
public class b54 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f395318d;

    /* renamed from: e, reason: collision with root package name */
    public int f395319e;

    /* renamed from: f, reason: collision with root package name */
    public int f395320f;

    /* renamed from: g, reason: collision with root package name */
    public int f395321g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b54)) {
            return false;
        }
        b54 b54Var = (b54) fVar;
        return oy0.f.a(Integer.valueOf(this.f395318d), Integer.valueOf(b54Var.f395318d)) && oy0.f.a(Integer.valueOf(this.f395319e), Integer.valueOf(b54Var.f395319e)) && oy0.f.a(Integer.valueOf(this.f395320f), Integer.valueOf(b54Var.f395320f)) && oy0.f.a(Integer.valueOf(this.f395321g), Integer.valueOf(b54Var.f395321g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f395318d);
            aVar.e(2, this.f395319e);
            aVar.e(3, this.f395320f);
            aVar.e(4, this.f395321g);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f395318d) + 0 + gl5.a.e(2, this.f395319e) + gl5.a.e(3, this.f395320f) + gl5.a.e(4, this.f395321g);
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
        b54 b54Var = (b54) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            b54Var.f395318d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            b54Var.f395319e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            b54Var.f395320f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        b54Var.f395321g = aVar3.g(iIntValue);
        return 0;
    }
}
