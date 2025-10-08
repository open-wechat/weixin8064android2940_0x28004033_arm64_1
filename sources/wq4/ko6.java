package wq4;

/* loaded from: classes4.dex */
public class ko6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f403319d;

    /* renamed from: e, reason: collision with root package name */
    public int f403320e;

    /* renamed from: f, reason: collision with root package name */
    public String f403321f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ko6)) {
            return false;
        }
        ko6 ko6Var = (ko6) fVar;
        return oy0.f.a(Integer.valueOf(this.f403319d), Integer.valueOf(ko6Var.f403319d)) && oy0.f.a(Integer.valueOf(this.f403320e), Integer.valueOf(ko6Var.f403320e)) && oy0.f.a(this.f403321f, ko6Var.f403321f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f403319d);
            aVar.e(2, this.f403320e);
            String str = this.f403321f;
            if (str != null) {
                aVar.j(3, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f403319d) + 0 + gl5.a.e(2, this.f403320e);
            String str2 = this.f403321f;
            return str2 != null ? iE + gl5.a.j(3, str2) : iE;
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
        ko6 ko6Var = (ko6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ko6Var.f403319d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            ko6Var.f403320e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        ko6Var.f403321f = aVar3.k(iIntValue);
        return 0;
    }
}
