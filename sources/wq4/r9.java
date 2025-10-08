package wq4;

/* loaded from: classes9.dex */
public class r9 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f408880d;

    /* renamed from: e, reason: collision with root package name */
    public int f408881e;

    /* renamed from: f, reason: collision with root package name */
    public int f408882f;

    /* renamed from: g, reason: collision with root package name */
    public int f408883g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r9)) {
            return false;
        }
        r9 r9Var = (r9) fVar;
        return oy0.f.a(Integer.valueOf(this.f408880d), Integer.valueOf(r9Var.f408880d)) && oy0.f.a(Integer.valueOf(this.f408881e), Integer.valueOf(r9Var.f408881e)) && oy0.f.a(Integer.valueOf(this.f408882f), Integer.valueOf(r9Var.f408882f)) && oy0.f.a(Integer.valueOf(this.f408883g), Integer.valueOf(r9Var.f408883g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f408880d);
            aVar.e(2, this.f408881e);
            aVar.e(3, this.f408882f);
            aVar.e(4, this.f408883g);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f408880d) + 0 + gl5.a.e(2, this.f408881e) + gl5.a.e(3, this.f408882f) + gl5.a.e(4, this.f408883g);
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
        r9 r9Var = (r9) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            r9Var.f408880d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            r9Var.f408881e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            r9Var.f408882f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        r9Var.f408883g = aVar3.g(iIntValue);
        return 0;
    }
}
