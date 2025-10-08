package wq4;

/* loaded from: classes4.dex */
public class pi4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f407385d;

    /* renamed from: e, reason: collision with root package name */
    public String f407386e;

    /* renamed from: f, reason: collision with root package name */
    public int f407387f;

    /* renamed from: g, reason: collision with root package name */
    public int f407388g;

    /* renamed from: h, reason: collision with root package name */
    public long f407389h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pi4)) {
            return false;
        }
        pi4 pi4Var = (pi4) fVar;
        return oy0.f.a(this.f407385d, pi4Var.f407385d) && oy0.f.a(this.f407386e, pi4Var.f407386e) && oy0.f.a(Integer.valueOf(this.f407387f), Integer.valueOf(pi4Var.f407387f)) && oy0.f.a(Integer.valueOf(this.f407388g), Integer.valueOf(pi4Var.f407388g)) && oy0.f.a(Long.valueOf(this.f407389h), Long.valueOf(pi4Var.f407389h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f407385d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f407386e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f407387f);
            aVar.e(4, this.f407388g);
            aVar.h(5, this.f407389h);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f407385d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f407386e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.e(3, this.f407387f) + gl5.a.e(4, this.f407388g) + gl5.a.h(5, this.f407389h);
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
        pi4 pi4Var = (pi4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            pi4Var.f407385d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            pi4Var.f407386e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            pi4Var.f407387f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            pi4Var.f407388g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        pi4Var.f407389h = aVar3.i(iIntValue);
        return 0;
    }
}
