package me4;

/* loaded from: classes13.dex */
public class b1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f304486d;

    /* renamed from: e, reason: collision with root package name */
    public String f304487e;

    /* renamed from: f, reason: collision with root package name */
    public String f304488f;

    /* renamed from: g, reason: collision with root package name */
    public int f304489g;

    /* renamed from: h, reason: collision with root package name */
    public String f304490h;

    /* renamed from: i, reason: collision with root package name */
    public int f304491i;

    /* renamed from: m, reason: collision with root package name */
    public String f304492m;

    /* renamed from: n, reason: collision with root package name */
    public String f304493n;

    /* renamed from: o, reason: collision with root package name */
    public String f304494o = "0";

    /* renamed from: p, reason: collision with root package name */
    public String f304495p = "0";

    /* renamed from: q, reason: collision with root package name */
    public int f304496q = 0;

    /* renamed from: r, reason: collision with root package name */
    public String f304497r;

    /* renamed from: s, reason: collision with root package name */
    public String f304498s;

    /* renamed from: t, reason: collision with root package name */
    public int f304499t;

    /* renamed from: u, reason: collision with root package name */
    public String f304500u;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b1)) {
            return false;
        }
        b1 b1Var = (b1) fVar;
        return oy0.f.a(this.f304486d, b1Var.f304486d) && oy0.f.a(this.f304487e, b1Var.f304487e) && oy0.f.a(this.f304488f, b1Var.f304488f) && oy0.f.a(Integer.valueOf(this.f304489g), Integer.valueOf(b1Var.f304489g)) && oy0.f.a(this.f304490h, b1Var.f304490h) && oy0.f.a(Integer.valueOf(this.f304491i), Integer.valueOf(b1Var.f304491i)) && oy0.f.a(this.f304492m, b1Var.f304492m) && oy0.f.a(this.f304493n, b1Var.f304493n) && oy0.f.a(this.f304494o, b1Var.f304494o) && oy0.f.a(this.f304495p, b1Var.f304495p) && oy0.f.a(Integer.valueOf(this.f304496q), Integer.valueOf(b1Var.f304496q)) && oy0.f.a(this.f304497r, b1Var.f304497r) && oy0.f.a(this.f304498s, b1Var.f304498s) && oy0.f.a(Integer.valueOf(this.f304499t), Integer.valueOf(b1Var.f304499t)) && oy0.f.a(this.f304500u, b1Var.f304500u);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f304486d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f304487e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f304488f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f304489g);
            String str4 = this.f304490h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            aVar.e(6, this.f304491i);
            String str5 = this.f304492m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            String str6 = this.f304493n;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            String str7 = this.f304494o;
            if (str7 != null) {
                aVar.j(9, str7);
            }
            String str8 = this.f304495p;
            if (str8 != null) {
                aVar.j(10, str8);
            }
            aVar.e(11, this.f304496q);
            String str9 = this.f304497r;
            if (str9 != null) {
                aVar.j(12, str9);
            }
            String str10 = this.f304498s;
            if (str10 != null) {
                aVar.j(13, str10);
            }
            aVar.e(14, this.f304499t);
            String str11 = this.f304500u;
            if (str11 != null) {
                aVar.j(15, str11);
            }
            return 0;
        }
        if (i16 == 1) {
            String str12 = this.f304486d;
            int iJ = str12 != null ? gl5.a.j(1, str12) + 0 : 0;
            String str13 = this.f304487e;
            if (str13 != null) {
                iJ += gl5.a.j(2, str13);
            }
            String str14 = this.f304488f;
            if (str14 != null) {
                iJ += gl5.a.j(3, str14);
            }
            int iE = iJ + gl5.a.e(4, this.f304489g);
            String str15 = this.f304490h;
            if (str15 != null) {
                iE += gl5.a.j(5, str15);
            }
            int iE2 = iE + gl5.a.e(6, this.f304491i);
            String str16 = this.f304492m;
            if (str16 != null) {
                iE2 += gl5.a.j(7, str16);
            }
            String str17 = this.f304493n;
            if (str17 != null) {
                iE2 += gl5.a.j(8, str17);
            }
            String str18 = this.f304494o;
            if (str18 != null) {
                iE2 += gl5.a.j(9, str18);
            }
            String str19 = this.f304495p;
            if (str19 != null) {
                iE2 += gl5.a.j(10, str19);
            }
            int iE3 = iE2 + gl5.a.e(11, this.f304496q);
            String str20 = this.f304497r;
            if (str20 != null) {
                iE3 += gl5.a.j(12, str20);
            }
            String str21 = this.f304498s;
            if (str21 != null) {
                iE3 += gl5.a.j(13, str21);
            }
            int iE4 = iE3 + gl5.a.e(14, this.f304499t);
            String str22 = this.f304500u;
            return str22 != null ? iE4 + gl5.a.j(15, str22) : iE4;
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
        b1 b1Var = (b1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                b1Var.f304486d = aVar3.k(iIntValue);
                return 0;
            case 2:
                b1Var.f304487e = aVar3.k(iIntValue);
                return 0;
            case 3:
                b1Var.f304488f = aVar3.k(iIntValue);
                return 0;
            case 4:
                b1Var.f304489g = aVar3.g(iIntValue);
                return 0;
            case 5:
                b1Var.f304490h = aVar3.k(iIntValue);
                return 0;
            case 6:
                b1Var.f304491i = aVar3.g(iIntValue);
                return 0;
            case 7:
                b1Var.f304492m = aVar3.k(iIntValue);
                return 0;
            case 8:
                b1Var.f304493n = aVar3.k(iIntValue);
                return 0;
            case 9:
                b1Var.f304494o = aVar3.k(iIntValue);
                return 0;
            case 10:
                b1Var.f304495p = aVar3.k(iIntValue);
                return 0;
            case 11:
                b1Var.f304496q = aVar3.g(iIntValue);
                return 0;
            case 12:
                b1Var.f304497r = aVar3.k(iIntValue);
                return 0;
            case 13:
                b1Var.f304498s = aVar3.k(iIntValue);
                return 0;
            case 14:
                b1Var.f304499t = aVar3.g(iIntValue);
                return 0;
            case 15:
                b1Var.f304500u = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
