package com.tencent.wechat.mm.brand_service;

/* loaded from: classes7.dex */
public class v extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f204034d;

    /* renamed from: e */
    public String f204035e;

    /* renamed from: f */
    public long f204036f;

    /* renamed from: g */
    public u f204037g;

    /* renamed from: h */
    public String f204038h;

    /* renamed from: i */
    public String f204039i;

    /* renamed from: m */
    public String f204040m;

    /* renamed from: n */
    public String f204041n;

    /* renamed from: o */
    public String f204042o;

    /* renamed from: p */
    public int f204043p;

    /* renamed from: q */
    public String f204044q;

    /* renamed from: r */
    public String f204045r;

    /* renamed from: s */
    public String f204046s;

    /* renamed from: t */
    public String f204047t;

    /* renamed from: u */
    public String f204048u;

    /* renamed from: v */
    public String f204049v;

    static {
        new v();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public v parseFrom(byte[] bArr) {
        return (v) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v)) {
            return false;
        }
        v vVar = (v) fVar;
        return oy0.f.a(this.f204034d, vVar.f204034d) && oy0.f.a(this.f204035e, vVar.f204035e) && oy0.f.a(Long.valueOf(this.f204036f), Long.valueOf(vVar.f204036f)) && oy0.f.a(this.f204037g, vVar.f204037g) && oy0.f.a(this.f204038h, vVar.f204038h) && oy0.f.a(this.f204039i, vVar.f204039i) && oy0.f.a(this.f204040m, vVar.f204040m) && oy0.f.a(this.f204041n, vVar.f204041n) && oy0.f.a(this.f204042o, vVar.f204042o) && oy0.f.a(Integer.valueOf(this.f204043p), Integer.valueOf(vVar.f204043p)) && oy0.f.a(this.f204044q, vVar.f204044q) && oy0.f.a(this.f204045r, vVar.f204045r) && oy0.f.a(this.f204046s, vVar.f204046s) && oy0.f.a(this.f204047t, vVar.f204047t) && oy0.f.a(this.f204048u, vVar.f204048u) && oy0.f.a(this.f204049v, vVar.f204049v);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new v();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f204034d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f204035e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.h(3, this.f204036f);
            u uVar = this.f204037g;
            if (uVar != null) {
                aVar.e(4, uVar.f204031d);
            }
            String str3 = this.f204038h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f204039i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f204040m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            String str6 = this.f204041n;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            String str7 = this.f204042o;
            if (str7 != null) {
                aVar.j(9, str7);
            }
            aVar.e(10, this.f204043p);
            String str8 = this.f204044q;
            if (str8 != null) {
                aVar.j(11, str8);
            }
            String str9 = this.f204045r;
            if (str9 != null) {
                aVar.j(12, str9);
            }
            String str10 = this.f204046s;
            if (str10 != null) {
                aVar.j(13, str10);
            }
            String str11 = this.f204047t;
            if (str11 != null) {
                aVar.j(14, str11);
            }
            String str12 = this.f204048u;
            if (str12 != null) {
                aVar.j(15, str12);
            }
            String str13 = this.f204049v;
            if (str13 != null) {
                aVar.j(16, str13);
            }
            return 0;
        }
        if (i16 == 1) {
            String str14 = this.f204034d;
            int iJ = str14 != null ? gl5.a.j(1, str14) + 0 : 0;
            String str15 = this.f204035e;
            if (str15 != null) {
                iJ += gl5.a.j(2, str15);
            }
            int iH = iJ + gl5.a.h(3, this.f204036f);
            u uVar2 = this.f204037g;
            if (uVar2 != null) {
                iH += gl5.a.e(4, uVar2.f204031d);
            }
            String str16 = this.f204038h;
            if (str16 != null) {
                iH += gl5.a.j(5, str16);
            }
            String str17 = this.f204039i;
            if (str17 != null) {
                iH += gl5.a.j(6, str17);
            }
            String str18 = this.f204040m;
            if (str18 != null) {
                iH += gl5.a.j(7, str18);
            }
            String str19 = this.f204041n;
            if (str19 != null) {
                iH += gl5.a.j(8, str19);
            }
            String str20 = this.f204042o;
            if (str20 != null) {
                iH += gl5.a.j(9, str20);
            }
            int iE = iH + gl5.a.e(10, this.f204043p);
            String str21 = this.f204044q;
            if (str21 != null) {
                iE += gl5.a.j(11, str21);
            }
            String str22 = this.f204045r;
            if (str22 != null) {
                iE += gl5.a.j(12, str22);
            }
            String str23 = this.f204046s;
            if (str23 != null) {
                iE += gl5.a.j(13, str23);
            }
            String str24 = this.f204047t;
            if (str24 != null) {
                iE += gl5.a.j(14, str24);
            }
            String str25 = this.f204048u;
            if (str25 != null) {
                iE += gl5.a.j(15, str25);
            }
            String str26 = this.f204049v;
            return str26 != null ? iE + gl5.a.j(16, str26) : iE;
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.f204034d = aVar3.k(iIntValue);
                return 0;
            case 2:
                this.f204035e = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f204036f = aVar3.i(iIntValue);
                return 0;
            case 4:
                int iG = aVar3.g(iIntValue);
                this.f204037g = iG != 1 ? iG != 2 ? null : u.Click : u.Expose;
                return 0;
            case 5:
                this.f204038h = aVar3.k(iIntValue);
                return 0;
            case 6:
                this.f204039i = aVar3.k(iIntValue);
                return 0;
            case 7:
                this.f204040m = aVar3.k(iIntValue);
                return 0;
            case 8:
                this.f204041n = aVar3.k(iIntValue);
                return 0;
            case 9:
                this.f204042o = aVar3.k(iIntValue);
                return 0;
            case 10:
                this.f204043p = aVar3.g(iIntValue);
                return 0;
            case 11:
                this.f204044q = aVar3.k(iIntValue);
                return 0;
            case 12:
                this.f204045r = aVar3.k(iIntValue);
                return 0;
            case 13:
                this.f204046s = aVar3.k(iIntValue);
                return 0;
            case 14:
                this.f204047t = aVar3.k(iIntValue);
                return 0;
            case 15:
                this.f204048u = aVar3.k(iIntValue);
                return 0;
            case 16:
                this.f204049v = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
