package wq4;

/* loaded from: classes4.dex */
public class s37 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f409574d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f409575e;

    /* renamed from: f, reason: collision with root package name */
    public int f409576f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s37)) {
            return false;
        }
        s37 s37Var = (s37) fVar;
        return oy0.f.a(this.f409574d, s37Var.f409574d) && oy0.f.a(Boolean.valueOf(this.f409575e), Boolean.valueOf(s37Var.f409575e)) && oy0.f.a(Integer.valueOf(this.f409576f), Integer.valueOf(s37Var.f409576f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f409574d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.a(2, this.f409575e);
            aVar.e(3, this.f409576f);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f409574d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.a(2, this.f409575e) + gl5.a.e(3, this.f409576f);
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
        s37 s37Var = (s37) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            s37Var.f409574d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            s37Var.f409575e = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        s37Var.f409576f = aVar3.g(iIntValue);
        return 0;
    }
}
