package wq4;

/* loaded from: classes8.dex */
public class ko3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f403308d;

    /* renamed from: e, reason: collision with root package name */
    public String f403309e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f403310f;

    /* renamed from: g, reason: collision with root package name */
    public int f403311g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ko3)) {
            return false;
        }
        ko3 ko3Var = (ko3) fVar;
        return oy0.f.a(Integer.valueOf(this.f403308d), Integer.valueOf(ko3Var.f403308d)) && oy0.f.a(this.f403309e, ko3Var.f403309e) && oy0.f.a(this.f403310f, ko3Var.f403310f) && oy0.f.a(Integer.valueOf(this.f403311g), Integer.valueOf(ko3Var.f403311g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f403308d);
            String str = this.f403309e;
            if (str != null) {
                aVar.j(2, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f403310f;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            aVar.e(4, this.f403311g);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f403308d) + 0;
            String str2 = this.f403309e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f403310f;
            if (gVar2 != null) {
                iE += gl5.a.b(3, gVar2);
            }
            return iE + gl5.a.e(4, this.f403311g);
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
        ko3 ko3Var = (ko3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ko3Var.f403308d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            ko3Var.f403309e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            ko3Var.f403310f = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        ko3Var.f403311g = aVar3.g(iIntValue);
        return 0;
    }
}
