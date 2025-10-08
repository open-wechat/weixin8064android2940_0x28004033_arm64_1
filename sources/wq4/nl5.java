package wq4;

/* loaded from: classes8.dex */
public class nl5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f405744d;

    /* renamed from: e, reason: collision with root package name */
    public int f405745e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f405746f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nl5)) {
            return false;
        }
        nl5 nl5Var = (nl5) fVar;
        return oy0.f.a(Integer.valueOf(this.f405744d), Integer.valueOf(nl5Var.f405744d)) && oy0.f.a(Integer.valueOf(this.f405745e), Integer.valueOf(nl5Var.f405745e)) && oy0.f.a(this.f405746f, nl5Var.f405746f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f405744d);
            aVar.e(2, this.f405745e);
            com.tencent.mm.protobuf.g gVar = this.f405746f;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f405744d) + 0 + gl5.a.e(2, this.f405745e);
            com.tencent.mm.protobuf.g gVar2 = this.f405746f;
            return gVar2 != null ? iE + gl5.a.b(3, gVar2) : iE;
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
        nl5 nl5Var = (nl5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            nl5Var.f405744d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            nl5Var.f405745e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        nl5Var.f405746f = aVar3.d(iIntValue);
        return 0;
    }
}
