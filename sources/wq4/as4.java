package wq4;

/* loaded from: classes4.dex */
public class as4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f395084d;

    /* renamed from: e, reason: collision with root package name */
    public String f395085e;

    /* renamed from: f, reason: collision with root package name */
    public int f395086f;

    /* renamed from: g, reason: collision with root package name */
    public int f395087g;

    /* renamed from: h, reason: collision with root package name */
    public String f395088h;

    /* renamed from: i, reason: collision with root package name */
    public String f395089i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f395090m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f395091n;

    /* renamed from: o, reason: collision with root package name */
    public int f395092o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof as4)) {
            return false;
        }
        as4 as4Var = (as4) fVar;
        return oy0.f.a(this.f395084d, as4Var.f395084d) && oy0.f.a(this.f395085e, as4Var.f395085e) && oy0.f.a(Integer.valueOf(this.f395086f), Integer.valueOf(as4Var.f395086f)) && oy0.f.a(Integer.valueOf(this.f395087g), Integer.valueOf(as4Var.f395087g)) && oy0.f.a(this.f395088h, as4Var.f395088h) && oy0.f.a(this.f395089i, as4Var.f395089i) && oy0.f.a(Boolean.valueOf(this.f395090m), Boolean.valueOf(as4Var.f395090m)) && oy0.f.a(Boolean.valueOf(this.f395091n), Boolean.valueOf(as4Var.f395091n)) && oy0.f.a(Integer.valueOf(this.f395092o), Integer.valueOf(as4Var.f395092o));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f395084d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f395085e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f395086f);
            aVar.e(4, this.f395087g);
            String str3 = this.f395088h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f395089i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            aVar.a(20, this.f395090m);
            aVar.a(21, this.f395091n);
            aVar.e(22, this.f395092o);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f395084d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f395085e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            int iE = iJ + gl5.a.e(3, this.f395086f) + gl5.a.e(4, this.f395087g);
            String str7 = this.f395088h;
            if (str7 != null) {
                iE += gl5.a.j(5, str7);
            }
            String str8 = this.f395089i;
            if (str8 != null) {
                iE += gl5.a.j(6, str8);
            }
            return iE + gl5.a.a(20, this.f395090m) + gl5.a.a(21, this.f395091n) + gl5.a.e(22, this.f395092o);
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
        as4 as4Var = (as4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                as4Var.f395084d = aVar3.k(iIntValue);
                return 0;
            case 2:
                as4Var.f395085e = aVar3.k(iIntValue);
                return 0;
            case 3:
                as4Var.f395086f = aVar3.g(iIntValue);
                return 0;
            case 4:
                as4Var.f395087g = aVar3.g(iIntValue);
                return 0;
            case 5:
                as4Var.f395088h = aVar3.k(iIntValue);
                return 0;
            case 6:
                as4Var.f395089i = aVar3.k(iIntValue);
                return 0;
            default:
                switch (iIntValue) {
                    case 20:
                        as4Var.f395090m = aVar3.c(iIntValue);
                        return 0;
                    case 21:
                        as4Var.f395091n = aVar3.c(iIntValue);
                        return 0;
                    case 22:
                        as4Var.f395092o = aVar3.g(iIntValue);
                        return 0;
                    default:
                        return -1;
                }
        }
    }
}
