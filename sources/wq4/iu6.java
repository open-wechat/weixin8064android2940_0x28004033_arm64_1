package wq4;

/* loaded from: classes2.dex */
public class iu6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f401886d;

    /* renamed from: e, reason: collision with root package name */
    public String f401887e;

    /* renamed from: f, reason: collision with root package name */
    public String f401888f;

    /* renamed from: g, reason: collision with root package name */
    public String f401889g;

    /* renamed from: h, reason: collision with root package name */
    public int f401890h;

    /* renamed from: i, reason: collision with root package name */
    public String f401891i;

    /* renamed from: m, reason: collision with root package name */
    public String f401892m;

    /* renamed from: n, reason: collision with root package name */
    public String f401893n;

    /* renamed from: o, reason: collision with root package name */
    public int f401894o;

    /* renamed from: p, reason: collision with root package name */
    public String f401895p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof iu6)) {
            return false;
        }
        iu6 iu6Var = (iu6) fVar;
        return oy0.f.a(this.f401886d, iu6Var.f401886d) && oy0.f.a(this.f401887e, iu6Var.f401887e) && oy0.f.a(this.f401888f, iu6Var.f401888f) && oy0.f.a(this.f401889g, iu6Var.f401889g) && oy0.f.a(Integer.valueOf(this.f401890h), Integer.valueOf(iu6Var.f401890h)) && oy0.f.a(this.f401891i, iu6Var.f401891i) && oy0.f.a(this.f401892m, iu6Var.f401892m) && oy0.f.a(this.f401893n, iu6Var.f401893n) && oy0.f.a(Integer.valueOf(this.f401894o), Integer.valueOf(iu6Var.f401894o)) && oy0.f.a(this.f401895p, iu6Var.f401895p);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f401886d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f401887e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f401888f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f401889g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.e(5, this.f401890h);
            String str5 = this.f401891i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f401892m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f401893n;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            aVar.e(9, this.f401894o);
            String str8 = this.f401895p;
            if (str8 != null) {
                aVar.j(19, str8);
            }
            return 0;
        }
        if (i16 == 1) {
            String str9 = this.f401886d;
            int iJ = str9 != null ? 0 + gl5.a.j(1, str9) : 0;
            String str10 = this.f401887e;
            if (str10 != null) {
                iJ += gl5.a.j(2, str10);
            }
            String str11 = this.f401888f;
            if (str11 != null) {
                iJ += gl5.a.j(3, str11);
            }
            String str12 = this.f401889g;
            if (str12 != null) {
                iJ += gl5.a.j(4, str12);
            }
            int iE = iJ + gl5.a.e(5, this.f401890h);
            String str13 = this.f401891i;
            if (str13 != null) {
                iE += gl5.a.j(6, str13);
            }
            String str14 = this.f401892m;
            if (str14 != null) {
                iE += gl5.a.j(7, str14);
            }
            String str15 = this.f401893n;
            if (str15 != null) {
                iE += gl5.a.j(8, str15);
            }
            int iE2 = iE + gl5.a.e(9, this.f401894o);
            String str16 = this.f401895p;
            return str16 != null ? iE2 + gl5.a.j(19, str16) : iE2;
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
        iu6 iu6Var = (iu6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 19) {
            iu6Var.f401895p = aVar3.k(iIntValue);
            return 0;
        }
        switch (iIntValue) {
            case 1:
                iu6Var.f401886d = aVar3.k(iIntValue);
                return 0;
            case 2:
                iu6Var.f401887e = aVar3.k(iIntValue);
                return 0;
            case 3:
                iu6Var.f401888f = aVar3.k(iIntValue);
                return 0;
            case 4:
                iu6Var.f401889g = aVar3.k(iIntValue);
                return 0;
            case 5:
                iu6Var.f401890h = aVar3.g(iIntValue);
                return 0;
            case 6:
                iu6Var.f401891i = aVar3.k(iIntValue);
                return 0;
            case 7:
                iu6Var.f401892m = aVar3.k(iIntValue);
                return 0;
            case 8:
                iu6Var.f401893n = aVar3.k(iIntValue);
                return 0;
            case 9:
                iu6Var.f401894o = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
