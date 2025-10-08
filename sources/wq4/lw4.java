package wq4;

/* loaded from: classes8.dex */
public class lw4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f404478d;

    /* renamed from: e, reason: collision with root package name */
    public long f404479e;

    /* renamed from: f, reason: collision with root package name */
    public int f404480f;

    /* renamed from: g, reason: collision with root package name */
    public String f404481g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lw4)) {
            return false;
        }
        lw4 lw4Var = (lw4) fVar;
        return oy0.f.a(this.f404478d, lw4Var.f404478d) && oy0.f.a(Long.valueOf(this.f404479e), Long.valueOf(lw4Var.f404479e)) && oy0.f.a(Integer.valueOf(this.f404480f), Integer.valueOf(lw4Var.f404480f)) && oy0.f.a(this.f404481g, lw4Var.f404481g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f404478d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f404479e);
            aVar.e(3, this.f404480f);
            String str2 = this.f404481g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f404478d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.h(2, this.f404479e) + gl5.a.e(3, this.f404480f);
            String str4 = this.f404481g;
            return str4 != null ? iJ + gl5.a.j(4, str4) : iJ;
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
        lw4 lw4Var = (lw4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            lw4Var.f404478d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            lw4Var.f404479e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            lw4Var.f404480f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        lw4Var.f404481g = aVar3.k(iIntValue);
        return 0;
    }
}
