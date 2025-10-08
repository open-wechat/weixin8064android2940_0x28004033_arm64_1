package wq4;

/* loaded from: classes4.dex */
public class jy5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f402744d;

    /* renamed from: e, reason: collision with root package name */
    public int f402745e;

    /* renamed from: f, reason: collision with root package name */
    public int f402746f;

    /* renamed from: g, reason: collision with root package name */
    public int f402747g;

    /* renamed from: h, reason: collision with root package name */
    public int f402748h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jy5)) {
            return false;
        }
        jy5 jy5Var = (jy5) fVar;
        return oy0.f.a(Integer.valueOf(this.f402744d), Integer.valueOf(jy5Var.f402744d)) && oy0.f.a(Integer.valueOf(this.f402745e), Integer.valueOf(jy5Var.f402745e)) && oy0.f.a(Integer.valueOf(this.f402746f), Integer.valueOf(jy5Var.f402746f)) && oy0.f.a(Integer.valueOf(this.f402747g), Integer.valueOf(jy5Var.f402747g)) && oy0.f.a(Integer.valueOf(this.f402748h), Integer.valueOf(jy5Var.f402748h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f402744d);
            aVar.e(2, this.f402745e);
            aVar.e(3, this.f402746f);
            aVar.e(4, this.f402747g);
            aVar.e(5, this.f402748h);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f402744d) + 0 + gl5.a.e(2, this.f402745e) + gl5.a.e(3, this.f402746f) + gl5.a.e(4, this.f402747g) + gl5.a.e(5, this.f402748h);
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
        jy5 jy5Var = (jy5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            jy5Var.f402744d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            jy5Var.f402745e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            jy5Var.f402746f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            jy5Var.f402747g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        jy5Var.f402748h = aVar3.g(iIntValue);
        return 0;
    }
}
