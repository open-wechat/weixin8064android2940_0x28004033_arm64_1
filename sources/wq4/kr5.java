package wq4;

/* loaded from: classes2.dex */
public class kr5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f403395d;

    /* renamed from: e, reason: collision with root package name */
    public String f403396e;

    /* renamed from: f, reason: collision with root package name */
    public String f403397f;

    /* renamed from: g, reason: collision with root package name */
    public String f403398g;

    /* renamed from: h, reason: collision with root package name */
    public String f403399h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kr5)) {
            return false;
        }
        kr5 kr5Var = (kr5) fVar;
        return oy0.f.a(this.f403395d, kr5Var.f403395d) && oy0.f.a(this.f403396e, kr5Var.f403396e) && oy0.f.a(this.f403397f, kr5Var.f403397f) && oy0.f.a(this.f403398g, kr5Var.f403398g) && oy0.f.a(this.f403399h, kr5Var.f403399h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f403395d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f403396e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f403397f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f403398g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f403399h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f403395d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f403396e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f403397f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f403398g;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            String str10 = this.f403399h;
            return str10 != null ? iJ + gl5.a.j(5, str10) : iJ;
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
        kr5 kr5Var = (kr5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            kr5Var.f403395d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            kr5Var.f403396e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            kr5Var.f403397f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            kr5Var.f403398g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        kr5Var.f403399h = aVar3.k(iIntValue);
        return 0;
    }
}
