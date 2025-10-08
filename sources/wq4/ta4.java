package wq4;

/* loaded from: classes3.dex */
public class ta4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f410609d;

    /* renamed from: e, reason: collision with root package name */
    public String f410610e;

    /* renamed from: f, reason: collision with root package name */
    public String f410611f;

    /* renamed from: g, reason: collision with root package name */
    public String f410612g;

    /* renamed from: h, reason: collision with root package name */
    public int f410613h;

    /* renamed from: i, reason: collision with root package name */
    public String f410614i;

    /* renamed from: m, reason: collision with root package name */
    public int f410615m;

    /* renamed from: n, reason: collision with root package name */
    public String f410616n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ta4)) {
            return false;
        }
        ta4 ta4Var = (ta4) fVar;
        return oy0.f.a(this.f410609d, ta4Var.f410609d) && oy0.f.a(this.f410610e, ta4Var.f410610e) && oy0.f.a(this.f410611f, ta4Var.f410611f) && oy0.f.a(this.f410612g, ta4Var.f410612g) && oy0.f.a(Integer.valueOf(this.f410613h), Integer.valueOf(ta4Var.f410613h)) && oy0.f.a(this.f410614i, ta4Var.f410614i) && oy0.f.a(Integer.valueOf(this.f410615m), Integer.valueOf(ta4Var.f410615m)) && oy0.f.a(this.f410616n, ta4Var.f410616n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f410609d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f410610e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f410611f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f410612g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.e(5, this.f410613h);
            String str5 = this.f410614i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            aVar.e(7, this.f410615m);
            String str6 = this.f410616n;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f410609d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f410610e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.f410611f;
            if (str9 != null) {
                iJ += gl5.a.j(3, str9);
            }
            String str10 = this.f410612g;
            if (str10 != null) {
                iJ += gl5.a.j(4, str10);
            }
            int iE = iJ + gl5.a.e(5, this.f410613h);
            String str11 = this.f410614i;
            if (str11 != null) {
                iE += gl5.a.j(6, str11);
            }
            int iE2 = iE + gl5.a.e(7, this.f410615m);
            String str12 = this.f410616n;
            return str12 != null ? iE2 + gl5.a.j(8, str12) : iE2;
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
        ta4 ta4Var = (ta4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ta4Var.f410609d = aVar3.k(iIntValue);
                return 0;
            case 2:
                ta4Var.f410610e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ta4Var.f410611f = aVar3.k(iIntValue);
                return 0;
            case 4:
                ta4Var.f410612g = aVar3.k(iIntValue);
                return 0;
            case 5:
                ta4Var.f410613h = aVar3.g(iIntValue);
                return 0;
            case 6:
                ta4Var.f410614i = aVar3.k(iIntValue);
                return 0;
            case 7:
                ta4Var.f410615m = aVar3.g(iIntValue);
                return 0;
            case 8:
                ta4Var.f410616n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
