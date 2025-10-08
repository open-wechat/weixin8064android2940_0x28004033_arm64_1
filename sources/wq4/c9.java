package wq4;

/* loaded from: classes2.dex */
public class c9 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f396233d;

    /* renamed from: e, reason: collision with root package name */
    public long f396234e;

    /* renamed from: f, reason: collision with root package name */
    public String f396235f;

    /* renamed from: g, reason: collision with root package name */
    public int f396236g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c9)) {
            return false;
        }
        c9 c9Var = (c9) fVar;
        return oy0.f.a(this.f396233d, c9Var.f396233d) && oy0.f.a(Long.valueOf(this.f396234e), Long.valueOf(c9Var.f396234e)) && oy0.f.a(this.f396235f, c9Var.f396235f) && oy0.f.a(Integer.valueOf(this.f396236g), Integer.valueOf(c9Var.f396236g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f396233d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f396234e);
            String str2 = this.f396235f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f396236g);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f396233d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.h(2, this.f396234e);
            String str4 = this.f396235f;
            if (str4 != null) {
                iJ += gl5.a.j(3, str4);
            }
            return iJ + gl5.a.e(4, this.f396236g);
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
        c9 c9Var = (c9) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            c9Var.f396233d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            c9Var.f396234e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            c9Var.f396235f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        c9Var.f396236g = aVar3.g(iIntValue);
        return 0;
    }
}
