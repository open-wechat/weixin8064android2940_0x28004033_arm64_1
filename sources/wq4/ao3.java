package wq4;

/* loaded from: classes8.dex */
public class ao3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f394936d;

    /* renamed from: e, reason: collision with root package name */
    public int f394937e;

    /* renamed from: f, reason: collision with root package name */
    public int f394938f;

    /* renamed from: g, reason: collision with root package name */
    public double f394939g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ao3)) {
            return false;
        }
        ao3 ao3Var = (ao3) fVar;
        return oy0.f.a(this.f394936d, ao3Var.f394936d) && oy0.f.a(Integer.valueOf(this.f394937e), Integer.valueOf(ao3Var.f394937e)) && oy0.f.a(Integer.valueOf(this.f394938f), Integer.valueOf(ao3Var.f394938f)) && oy0.f.a(Double.valueOf(this.f394939g), Double.valueOf(ao3Var.f394939g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f394936d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f394937e);
            aVar.e(3, this.f394938f);
            aVar.c(4, this.f394939g);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f394936d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f394937e) + gl5.a.e(3, this.f394938f) + gl5.a.c(4, this.f394939g);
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
        ao3 ao3Var = (ao3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ao3Var.f394936d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            ao3Var.f394937e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            ao3Var.f394938f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        ao3Var.f394939g = aVar3.e(iIntValue);
        return 0;
    }
}
