package wq4;

/* loaded from: classes13.dex */
public class t46 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f410485d;

    /* renamed from: e, reason: collision with root package name */
    public String f410486e;

    /* renamed from: f, reason: collision with root package name */
    public String f410487f;

    /* renamed from: g, reason: collision with root package name */
    public String f410488g;

    /* renamed from: h, reason: collision with root package name */
    public String f410489h;

    /* renamed from: i, reason: collision with root package name */
    public String f410490i;

    /* renamed from: m, reason: collision with root package name */
    public String f410491m;

    /* renamed from: n, reason: collision with root package name */
    public String f410492n;

    /* renamed from: o, reason: collision with root package name */
    public String f410493o;

    /* renamed from: p, reason: collision with root package name */
    public String f410494p;

    /* renamed from: q, reason: collision with root package name */
    public String f410495q;

    /* renamed from: r, reason: collision with root package name */
    public String f410496r;

    /* renamed from: s, reason: collision with root package name */
    public String f410497s;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t46)) {
            return false;
        }
        t46 t46Var = (t46) fVar;
        return oy0.f.a(this.f410485d, t46Var.f410485d) && oy0.f.a(this.f410486e, t46Var.f410486e) && oy0.f.a(this.f410487f, t46Var.f410487f) && oy0.f.a(this.f410488g, t46Var.f410488g) && oy0.f.a(this.f410489h, t46Var.f410489h) && oy0.f.a(this.f410490i, t46Var.f410490i) && oy0.f.a(this.f410491m, t46Var.f410491m) && oy0.f.a(this.f410492n, t46Var.f410492n) && oy0.f.a(this.f410493o, t46Var.f410493o) && oy0.f.a(this.f410494p, t46Var.f410494p) && oy0.f.a(this.f410495q, t46Var.f410495q) && oy0.f.a(this.f410496r, t46Var.f410496r) && oy0.f.a(this.f410497s, t46Var.f410497s);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f410485d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f410486e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f410487f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f410488g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f410489h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f410490i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            String str7 = this.f410491m;
            if (str7 != null) {
                aVar.j(7, str7);
            }
            String str8 = this.f410492n;
            if (str8 != null) {
                aVar.j(8, str8);
            }
            String str9 = this.f410493o;
            if (str9 != null) {
                aVar.j(9, str9);
            }
            String str10 = this.f410494p;
            if (str10 != null) {
                aVar.j(10, str10);
            }
            String str11 = this.f410495q;
            if (str11 != null) {
                aVar.j(11, str11);
            }
            String str12 = this.f410496r;
            if (str12 != null) {
                aVar.j(12, str12);
            }
            String str13 = this.f410497s;
            if (str13 == null) {
                return 0;
            }
            aVar.j(13, str13);
            return 0;
        }
        if (i16 == 1) {
            String str14 = this.f410485d;
            int iJ = str14 != null ? 0 + gl5.a.j(1, str14) : 0;
            String str15 = this.f410486e;
            if (str15 != null) {
                iJ += gl5.a.j(2, str15);
            }
            String str16 = this.f410487f;
            if (str16 != null) {
                iJ += gl5.a.j(3, str16);
            }
            String str17 = this.f410488g;
            if (str17 != null) {
                iJ += gl5.a.j(4, str17);
            }
            String str18 = this.f410489h;
            if (str18 != null) {
                iJ += gl5.a.j(5, str18);
            }
            String str19 = this.f410490i;
            if (str19 != null) {
                iJ += gl5.a.j(6, str19);
            }
            String str20 = this.f410491m;
            if (str20 != null) {
                iJ += gl5.a.j(7, str20);
            }
            String str21 = this.f410492n;
            if (str21 != null) {
                iJ += gl5.a.j(8, str21);
            }
            String str22 = this.f410493o;
            if (str22 != null) {
                iJ += gl5.a.j(9, str22);
            }
            String str23 = this.f410494p;
            if (str23 != null) {
                iJ += gl5.a.j(10, str23);
            }
            String str24 = this.f410495q;
            if (str24 != null) {
                iJ += gl5.a.j(11, str24);
            }
            String str25 = this.f410496r;
            if (str25 != null) {
                iJ += gl5.a.j(12, str25);
            }
            String str26 = this.f410497s;
            return str26 != null ? iJ + gl5.a.j(13, str26) : iJ;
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
        t46 t46Var = (t46) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                t46Var.f410485d = aVar3.k(iIntValue);
                return 0;
            case 2:
                t46Var.f410486e = aVar3.k(iIntValue);
                return 0;
            case 3:
                t46Var.f410487f = aVar3.k(iIntValue);
                return 0;
            case 4:
                t46Var.f410488g = aVar3.k(iIntValue);
                return 0;
            case 5:
                t46Var.f410489h = aVar3.k(iIntValue);
                return 0;
            case 6:
                t46Var.f410490i = aVar3.k(iIntValue);
                return 0;
            case 7:
                t46Var.f410491m = aVar3.k(iIntValue);
                return 0;
            case 8:
                t46Var.f410492n = aVar3.k(iIntValue);
                return 0;
            case 9:
                t46Var.f410493o = aVar3.k(iIntValue);
                return 0;
            case 10:
                t46Var.f410494p = aVar3.k(iIntValue);
                return 0;
            case 11:
                t46Var.f410495q = aVar3.k(iIntValue);
                return 0;
            case 12:
                t46Var.f410496r = aVar3.k(iIntValue);
                return 0;
            case 13:
                t46Var.f410497s = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
