package wq4;

/* loaded from: classes7.dex */
public class t15 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f410392d;

    /* renamed from: e, reason: collision with root package name */
    public String f410393e;

    /* renamed from: f, reason: collision with root package name */
    public String f410394f;

    /* renamed from: g, reason: collision with root package name */
    public String f410395g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f410396h;

    /* renamed from: i, reason: collision with root package name */
    public String f410397i;

    /* renamed from: m, reason: collision with root package name */
    public String f410398m;

    /* renamed from: n, reason: collision with root package name */
    public String f410399n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f410400o;

    /* renamed from: p, reason: collision with root package name */
    public String f410401p;

    /* renamed from: q, reason: collision with root package name */
    public String f410402q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t15)) {
            return false;
        }
        t15 t15Var = (t15) fVar;
        return oy0.f.a(this.f410392d, t15Var.f410392d) && oy0.f.a(this.f410393e, t15Var.f410393e) && oy0.f.a(this.f410394f, t15Var.f410394f) && oy0.f.a(this.f410395g, t15Var.f410395g) && oy0.f.a(Boolean.valueOf(this.f410396h), Boolean.valueOf(t15Var.f410396h)) && oy0.f.a(this.f410397i, t15Var.f410397i) && oy0.f.a(this.f410398m, t15Var.f410398m) && oy0.f.a(this.f410399n, t15Var.f410399n) && oy0.f.a(Boolean.valueOf(this.f410400o), Boolean.valueOf(t15Var.f410400o)) && oy0.f.a(this.f410401p, t15Var.f410401p) && oy0.f.a(this.f410402q, t15Var.f410402q);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f410392d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f410393e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f410394f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f410395g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.a(5, this.f410396h);
            String str5 = this.f410397i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f410398m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f410399n;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            aVar.a(9, this.f410400o);
            String str8 = this.f410401p;
            if (str8 != null) {
                aVar.j(10, str8);
            }
            String str9 = this.f410402q;
            if (str9 != null) {
                aVar.j(11, str9);
            }
            return 0;
        }
        if (i16 == 1) {
            String str10 = this.f410392d;
            int iJ = str10 != null ? 0 + gl5.a.j(1, str10) : 0;
            String str11 = this.f410393e;
            if (str11 != null) {
                iJ += gl5.a.j(2, str11);
            }
            String str12 = this.f410394f;
            if (str12 != null) {
                iJ += gl5.a.j(3, str12);
            }
            String str13 = this.f410395g;
            if (str13 != null) {
                iJ += gl5.a.j(4, str13);
            }
            int iA = iJ + gl5.a.a(5, this.f410396h);
            String str14 = this.f410397i;
            if (str14 != null) {
                iA += gl5.a.j(6, str14);
            }
            String str15 = this.f410398m;
            if (str15 != null) {
                iA += gl5.a.j(7, str15);
            }
            String str16 = this.f410399n;
            if (str16 != null) {
                iA += gl5.a.j(8, str16);
            }
            int iA2 = iA + gl5.a.a(9, this.f410400o);
            String str17 = this.f410401p;
            if (str17 != null) {
                iA2 += gl5.a.j(10, str17);
            }
            String str18 = this.f410402q;
            return str18 != null ? iA2 + gl5.a.j(11, str18) : iA2;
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
        t15 t15Var = (t15) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                t15Var.f410392d = aVar3.k(iIntValue);
                return 0;
            case 2:
                t15Var.f410393e = aVar3.k(iIntValue);
                return 0;
            case 3:
                t15Var.f410394f = aVar3.k(iIntValue);
                return 0;
            case 4:
                t15Var.f410395g = aVar3.k(iIntValue);
                return 0;
            case 5:
                t15Var.f410396h = aVar3.c(iIntValue);
                return 0;
            case 6:
                t15Var.f410397i = aVar3.k(iIntValue);
                return 0;
            case 7:
                t15Var.f410398m = aVar3.k(iIntValue);
                return 0;
            case 8:
                t15Var.f410399n = aVar3.k(iIntValue);
                return 0;
            case 9:
                t15Var.f410400o = aVar3.c(iIntValue);
                return 0;
            case 10:
                t15Var.f410401p = aVar3.k(iIntValue);
                return 0;
            case 11:
                t15Var.f410402q = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
