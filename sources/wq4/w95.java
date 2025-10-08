package wq4;

/* loaded from: classes4.dex */
public class w95 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f413220d;

    /* renamed from: e, reason: collision with root package name */
    public long f413221e;

    /* renamed from: f, reason: collision with root package name */
    public int f413222f;

    /* renamed from: g, reason: collision with root package name */
    public String f413223g;

    /* renamed from: h, reason: collision with root package name */
    public int f413224h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof w95)) {
            return false;
        }
        w95 w95Var = (w95) fVar;
        return oy0.f.a(this.f413220d, w95Var.f413220d) && oy0.f.a(Long.valueOf(this.f413221e), Long.valueOf(w95Var.f413221e)) && oy0.f.a(Integer.valueOf(this.f413222f), Integer.valueOf(w95Var.f413222f)) && oy0.f.a(this.f413223g, w95Var.f413223g) && oy0.f.a(Integer.valueOf(this.f413224h), Integer.valueOf(w95Var.f413224h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f413220d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f413221e);
            aVar.e(3, this.f413222f);
            String str2 = this.f413223g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.e(5, this.f413224h);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f413220d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.h(2, this.f413221e) + gl5.a.e(3, this.f413222f);
            String str4 = this.f413223g;
            if (str4 != null) {
                iJ += gl5.a.j(4, str4);
            }
            return iJ + gl5.a.e(5, this.f413224h);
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
        w95 w95Var = (w95) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            w95Var.f413220d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            w95Var.f413221e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            w95Var.f413222f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            w95Var.f413223g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        w95Var.f413224h = aVar3.g(iIntValue);
        return 0;
    }
}
