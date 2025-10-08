package wq4;

/* loaded from: classes7.dex */
public class f24 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f398722d;

    /* renamed from: e, reason: collision with root package name */
    public int f398723e;

    /* renamed from: f, reason: collision with root package name */
    public int f398724f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f24)) {
            return false;
        }
        f24 f24Var = (f24) fVar;
        return oy0.f.a(this.f398722d, f24Var.f398722d) && oy0.f.a(Integer.valueOf(this.f398723e), Integer.valueOf(f24Var.f398723e)) && oy0.f.a(Integer.valueOf(this.f398724f), Integer.valueOf(f24Var.f398724f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f398722d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f398723e);
            aVar.e(3, this.f398724f);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f398722d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f398723e) + gl5.a.e(3, this.f398724f);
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
        f24 f24Var = (f24) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            f24Var.f398722d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            f24Var.f398723e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        f24Var.f398724f = aVar3.g(iIntValue);
        return 0;
    }
}
