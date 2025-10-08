package wq4;

import org.json.JSONObject;

/* loaded from: classes7.dex */
public class mj5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f404938d;

    /* renamed from: e */
    public String f404939e;

    /* renamed from: f */
    public String f404940f;

    /* renamed from: g */
    public String f404941g;

    /* renamed from: h */
    public String f404942h;

    /* renamed from: i */
    public String f404943i;

    /* renamed from: m */
    public String f404944m;

    /* renamed from: n */
    public String f404945n;

    /* renamed from: o */
    public int f404946o;

    /* renamed from: p */
    public int f404947p;

    /* renamed from: q */
    public com.tencent.mm.protobuf.g f404948q;

    /* renamed from: r */
    public String f404949r;

    /* renamed from: s */
    public com.tencent.mm.protobuf.g f404950s;

    /* renamed from: t */
    public com.tencent.mm.protobuf.g f404951t;

    /* renamed from: u */
    public int f404952u;

    /* renamed from: v */
    public String f404953v;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mj5)) {
            return false;
        }
        mj5 mj5Var = (mj5) fVar;
        return oy0.f.a(this.f404938d, mj5Var.f404938d) && oy0.f.a(this.f404939e, mj5Var.f404939e) && oy0.f.a(this.f404940f, mj5Var.f404940f) && oy0.f.a(this.f404941g, mj5Var.f404941g) && oy0.f.a(this.f404942h, mj5Var.f404942h) && oy0.f.a(this.f404943i, mj5Var.f404943i) && oy0.f.a(this.f404944m, mj5Var.f404944m) && oy0.f.a(this.f404945n, mj5Var.f404945n) && oy0.f.a(Integer.valueOf(this.f404946o), Integer.valueOf(mj5Var.f404946o)) && oy0.f.a(Integer.valueOf(this.f404947p), Integer.valueOf(mj5Var.f404947p)) && oy0.f.a(this.f404948q, mj5Var.f404948q) && oy0.f.a(this.f404949r, mj5Var.f404949r) && oy0.f.a(this.f404950s, mj5Var.f404950s) && oy0.f.a(this.f404951t, mj5Var.f404951t) && oy0.f.a(Integer.valueOf(this.f404952u), Integer.valueOf(mj5Var.f404952u)) && oy0.f.a(this.f404953v, mj5Var.f404953v);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f404938d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f404939e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f404940f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f404941g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f404942h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f404943i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            String str7 = this.f404944m;
            if (str7 != null) {
                aVar.j(7, str7);
            }
            String str8 = this.f404945n;
            if (str8 != null) {
                aVar.j(8, str8);
            }
            aVar.e(9, this.f404946o);
            aVar.e(10, this.f404947p);
            com.tencent.mm.protobuf.g gVar = this.f404948q;
            if (gVar != null) {
                aVar.b(11, gVar);
            }
            String str9 = this.f404949r;
            if (str9 != null) {
                aVar.j(12, str9);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f404950s;
            if (gVar2 != null) {
                aVar.b(13, gVar2);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f404951t;
            if (gVar3 != null) {
                aVar.b(14, gVar3);
            }
            aVar.e(15, this.f404952u);
            String str10 = this.f404953v;
            if (str10 != null) {
                aVar.j(16, str10);
            }
            return 0;
        }
        if (i16 == 1) {
            String str11 = this.f404938d;
            int iJ = str11 != null ? gl5.a.j(1, str11) + 0 : 0;
            String str12 = this.f404939e;
            if (str12 != null) {
                iJ += gl5.a.j(2, str12);
            }
            String str13 = this.f404940f;
            if (str13 != null) {
                iJ += gl5.a.j(3, str13);
            }
            String str14 = this.f404941g;
            if (str14 != null) {
                iJ += gl5.a.j(4, str14);
            }
            String str15 = this.f404942h;
            if (str15 != null) {
                iJ += gl5.a.j(5, str15);
            }
            String str16 = this.f404943i;
            if (str16 != null) {
                iJ += gl5.a.j(6, str16);
            }
            String str17 = this.f404944m;
            if (str17 != null) {
                iJ += gl5.a.j(7, str17);
            }
            String str18 = this.f404945n;
            if (str18 != null) {
                iJ += gl5.a.j(8, str18);
            }
            int iE = iJ + gl5.a.e(9, this.f404946o) + gl5.a.e(10, this.f404947p);
            com.tencent.mm.protobuf.g gVar4 = this.f404948q;
            if (gVar4 != null) {
                iE += gl5.a.b(11, gVar4);
            }
            String str19 = this.f404949r;
            if (str19 != null) {
                iE += gl5.a.j(12, str19);
            }
            com.tencent.mm.protobuf.g gVar5 = this.f404950s;
            if (gVar5 != null) {
                iE += gl5.a.b(13, gVar5);
            }
            com.tencent.mm.protobuf.g gVar6 = this.f404951t;
            if (gVar6 != null) {
                iE += gl5.a.b(14, gVar6);
            }
            int iE2 = iE + gl5.a.e(15, this.f404952u);
            String str20 = this.f404953v;
            return str20 != null ? iE2 + gl5.a.j(16, str20) : iE2;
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
        mj5 mj5Var = (mj5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                mj5Var.f404938d = aVar3.k(iIntValue);
                return 0;
            case 2:
                mj5Var.f404939e = aVar3.k(iIntValue);
                return 0;
            case 3:
                mj5Var.f404940f = aVar3.k(iIntValue);
                return 0;
            case 4:
                mj5Var.f404941g = aVar3.k(iIntValue);
                return 0;
            case 5:
                mj5Var.f404942h = aVar3.k(iIntValue);
                return 0;
            case 6:
                mj5Var.f404943i = aVar3.k(iIntValue);
                return 0;
            case 7:
                mj5Var.f404944m = aVar3.k(iIntValue);
                return 0;
            case 8:
                mj5Var.f404945n = aVar3.k(iIntValue);
                return 0;
            case 9:
                mj5Var.f404946o = aVar3.g(iIntValue);
                return 0;
            case 10:
                mj5Var.f404947p = aVar3.g(iIntValue);
                return 0;
            case 11:
                mj5Var.f404948q = aVar3.d(iIntValue);
                return 0;
            case 12:
                mj5Var.f404949r = aVar3.k(iIntValue);
                return 0;
            case 13:
                mj5Var.f404950s = aVar3.d(iIntValue);
                return 0;
            case 14:
                mj5Var.f404951t = aVar3.d(iIntValue);
                return 0;
            case 15:
                mj5Var.f404952u = aVar3.g(iIntValue);
                return 0;
            case 16:
                mj5Var.f404953v = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f404938d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Username", str, false);
            eVar.d(jSONObject, "NickName", this.f404939e, false);
            eVar.d(jSONObject, "Fullpy", this.f404940f, false);
            eVar.d(jSONObject, "AliasName", this.f404941g, false);
            eVar.d(jSONObject, "Country", this.f404942h, false);
            eVar.d(jSONObject, "Province", this.f404943i, false);
            eVar.d(jSONObject, "City", this.f404944m, false);
            eVar.d(jSONObject, "Signature", this.f404945n, false);
            eVar.d(jSONObject, "Sex", Integer.valueOf(this.f404946o), false);
            eVar.d(jSONObject, "VerifyFlag", Integer.valueOf(this.f404947p), false);
            eVar.d(jSONObject, "CertInfo", this.f404948q, false);
            eVar.d(jSONObject, "BrandIconUrl", this.f404949r, false);
            eVar.d(jSONObject, "ExternalInfo", this.f404950s, false);
            eVar.d(jSONObject, "BrandInfo", this.f404951t, false);
            eVar.d(jSONObject, "BrandFlag", Integer.valueOf(this.f404952u), false);
            eVar.d(jSONObject, "HeadImgUrl", this.f404953v, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
