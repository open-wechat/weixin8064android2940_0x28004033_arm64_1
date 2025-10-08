package wq4;

/* loaded from: classes8.dex */
public class rz5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f409459d;

    /* renamed from: e, reason: collision with root package name */
    public int f409460e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f409461f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rz5)) {
            return false;
        }
        rz5 rz5Var = (rz5) fVar;
        return oy0.f.a(this.f409459d, rz5Var.f409459d) && oy0.f.a(Integer.valueOf(this.f409460e), Integer.valueOf(rz5Var.f409460e)) && oy0.f.a(Boolean.valueOf(this.f409461f), Boolean.valueOf(rz5Var.f409461f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f409459d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f409460e);
            aVar.a(3, this.f409461f);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f409459d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f409460e) + gl5.a.a(3, this.f409461f);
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
        rz5 rz5Var = (rz5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            rz5Var.f409459d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            rz5Var.f409460e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        rz5Var.f409461f = aVar3.c(iIntValue);
        return 0;
    }
}
