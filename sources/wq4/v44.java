package wq4;

/* loaded from: classes10.dex */
public class v44 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f412229d;

    /* renamed from: e, reason: collision with root package name */
    public String f412230e;

    /* renamed from: f, reason: collision with root package name */
    public int f412231f;

    /* renamed from: g, reason: collision with root package name */
    public String f412232g;

    /* renamed from: h, reason: collision with root package name */
    public String f412233h;

    /* renamed from: i, reason: collision with root package name */
    public String f412234i;

    /* renamed from: m, reason: collision with root package name */
    public String f412235m;

    /* renamed from: n, reason: collision with root package name */
    public String f412236n;

    /* renamed from: o, reason: collision with root package name */
    public String f412237o;

    /* renamed from: p, reason: collision with root package name */
    public int f412238p;

    /* renamed from: q, reason: collision with root package name */
    public String f412239q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v44)) {
            return false;
        }
        v44 v44Var = (v44) fVar;
        return oy0.f.a(this.f412229d, v44Var.f412229d) && oy0.f.a(this.f412230e, v44Var.f412230e) && oy0.f.a(Integer.valueOf(this.f412231f), Integer.valueOf(v44Var.f412231f)) && oy0.f.a(this.f412232g, v44Var.f412232g) && oy0.f.a(this.f412233h, v44Var.f412233h) && oy0.f.a(this.f412234i, v44Var.f412234i) && oy0.f.a(this.f412235m, v44Var.f412235m) && oy0.f.a(this.f412236n, v44Var.f412236n) && oy0.f.a(this.f412237o, v44Var.f412237o) && oy0.f.a(Integer.valueOf(this.f412238p), Integer.valueOf(v44Var.f412238p)) && oy0.f.a(this.f412239q, v44Var.f412239q);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f412229d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f412230e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f412231f);
            String str3 = this.f412232g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f412233h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f412234i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f412235m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f412236n;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            String str8 = this.f412237o;
            if (str8 != null) {
                aVar.j(9, str8);
            }
            aVar.e(10, this.f412238p);
            String str9 = this.f412239q;
            if (str9 != null) {
                aVar.j(11, str9);
            }
            return 0;
        }
        if (i16 == 1) {
            String str10 = this.f412229d;
            int iJ = str10 != null ? 0 + gl5.a.j(1, str10) : 0;
            String str11 = this.f412230e;
            if (str11 != null) {
                iJ += gl5.a.j(2, str11);
            }
            int iE = iJ + gl5.a.e(3, this.f412231f);
            String str12 = this.f412232g;
            if (str12 != null) {
                iE += gl5.a.j(4, str12);
            }
            String str13 = this.f412233h;
            if (str13 != null) {
                iE += gl5.a.j(5, str13);
            }
            String str14 = this.f412234i;
            if (str14 != null) {
                iE += gl5.a.j(6, str14);
            }
            String str15 = this.f412235m;
            if (str15 != null) {
                iE += gl5.a.j(7, str15);
            }
            String str16 = this.f412236n;
            if (str16 != null) {
                iE += gl5.a.j(8, str16);
            }
            String str17 = this.f412237o;
            if (str17 != null) {
                iE += gl5.a.j(9, str17);
            }
            int iE2 = iE + gl5.a.e(10, this.f412238p);
            String str18 = this.f412239q;
            return str18 != null ? iE2 + gl5.a.j(11, str18) : iE2;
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
        v44 v44Var = (v44) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                v44Var.f412229d = aVar3.k(iIntValue);
                return 0;
            case 2:
                v44Var.f412230e = aVar3.k(iIntValue);
                return 0;
            case 3:
                v44Var.f412231f = aVar3.g(iIntValue);
                return 0;
            case 4:
                v44Var.f412232g = aVar3.k(iIntValue);
                return 0;
            case 5:
                v44Var.f412233h = aVar3.k(iIntValue);
                return 0;
            case 6:
                v44Var.f412234i = aVar3.k(iIntValue);
                return 0;
            case 7:
                v44Var.f412235m = aVar3.k(iIntValue);
                return 0;
            case 8:
                v44Var.f412236n = aVar3.k(iIntValue);
                return 0;
            case 9:
                v44Var.f412237o = aVar3.k(iIntValue);
                return 0;
            case 10:
                v44Var.f412238p = aVar3.g(iIntValue);
                return 0;
            case 11:
                v44Var.f412239q = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
