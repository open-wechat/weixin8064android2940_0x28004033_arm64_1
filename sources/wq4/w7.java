package wq4;

/* loaded from: classes8.dex */
public class w7 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f413199d;

    /* renamed from: e, reason: collision with root package name */
    public String f413200e;

    /* renamed from: f, reason: collision with root package name */
    public String f413201f;

    /* renamed from: g, reason: collision with root package name */
    public String f413202g;

    /* renamed from: h, reason: collision with root package name */
    public String f413203h;

    /* renamed from: i, reason: collision with root package name */
    public int f413204i;

    /* renamed from: m, reason: collision with root package name */
    public int f413205m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof w7)) {
            return false;
        }
        w7 w7Var = (w7) fVar;
        return oy0.f.a(this.f413199d, w7Var.f413199d) && oy0.f.a(this.f413200e, w7Var.f413200e) && oy0.f.a(this.f413201f, w7Var.f413201f) && oy0.f.a(this.f413202g, w7Var.f413202g) && oy0.f.a(this.f413203h, w7Var.f413203h) && oy0.f.a(Integer.valueOf(this.f413204i), Integer.valueOf(w7Var.f413204i)) && oy0.f.a(Integer.valueOf(this.f413205m), Integer.valueOf(w7Var.f413205m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f413199d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f413200e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f413201f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f413202g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f413203h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            aVar.e(6, this.f413204i);
            aVar.e(7, this.f413205m);
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f413199d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f413200e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f413201f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f413202g;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            String str10 = this.f413203h;
            if (str10 != null) {
                iJ += gl5.a.j(5, str10);
            }
            return iJ + gl5.a.e(6, this.f413204i) + gl5.a.e(7, this.f413205m);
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
        w7 w7Var = (w7) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                w7Var.f413199d = aVar3.k(iIntValue);
                return 0;
            case 2:
                w7Var.f413200e = aVar3.k(iIntValue);
                return 0;
            case 3:
                w7Var.f413201f = aVar3.k(iIntValue);
                return 0;
            case 4:
                w7Var.f413202g = aVar3.k(iIntValue);
                return 0;
            case 5:
                w7Var.f413203h = aVar3.k(iIntValue);
                return 0;
            case 6:
                w7Var.f413204i = aVar3.g(iIntValue);
                return 0;
            case 7:
                w7Var.f413205m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
