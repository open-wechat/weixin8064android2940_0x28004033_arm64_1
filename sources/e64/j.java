package e64;

import org.json.JSONObject;

/* loaded from: classes9.dex */
public class j extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f219175d;

    /* renamed from: e, reason: collision with root package name */
    public String f219176e;

    /* renamed from: f, reason: collision with root package name */
    public String f219177f;

    /* renamed from: g, reason: collision with root package name */
    public String f219178g;

    /* renamed from: h, reason: collision with root package name */
    public int f219179h;

    /* renamed from: i, reason: collision with root package name */
    public String f219180i;

    /* renamed from: m, reason: collision with root package name */
    public String f219181m;

    /* renamed from: n, reason: collision with root package name */
    public String f219182n;

    /* renamed from: o, reason: collision with root package name */
    public String f219183o;

    /* renamed from: p, reason: collision with root package name */
    public String f219184p;

    /* renamed from: q, reason: collision with root package name */
    public String f219185q;

    /* renamed from: r, reason: collision with root package name */
    public String f219186r;

    /* renamed from: s, reason: collision with root package name */
    public String f219187s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f219188t;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j)) {
            return false;
        }
        j jVar = (j) fVar;
        return oy0.f.a(Integer.valueOf(this.f219175d), Integer.valueOf(jVar.f219175d)) && oy0.f.a(this.f219176e, jVar.f219176e) && oy0.f.a(this.f219177f, jVar.f219177f) && oy0.f.a(this.f219178g, jVar.f219178g) && oy0.f.a(Integer.valueOf(this.f219179h), Integer.valueOf(jVar.f219179h)) && oy0.f.a(this.f219180i, jVar.f219180i) && oy0.f.a(this.f219181m, jVar.f219181m) && oy0.f.a(this.f219182n, jVar.f219182n) && oy0.f.a(this.f219183o, jVar.f219183o) && oy0.f.a(this.f219184p, jVar.f219184p) && oy0.f.a(this.f219185q, jVar.f219185q) && oy0.f.a(this.f219186r, jVar.f219186r) && oy0.f.a(this.f219187s, jVar.f219187s) && oy0.f.a(Boolean.valueOf(this.f219188t), Boolean.valueOf(jVar.f219188t));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f219175d);
            String str = this.f219176e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f219177f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f219178g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f219179h);
            String str4 = this.f219180i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f219181m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            String str6 = this.f219182n;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            String str7 = this.f219183o;
            if (str7 != null) {
                aVar.j(9, str7);
            }
            String str8 = this.f219184p;
            if (str8 != null) {
                aVar.j(10, str8);
            }
            String str9 = this.f219185q;
            if (str9 != null) {
                aVar.j(11, str9);
            }
            String str10 = this.f219186r;
            if (str10 != null) {
                aVar.j(12, str10);
            }
            String str11 = this.f219187s;
            if (str11 != null) {
                aVar.j(13, str11);
            }
            aVar.a(14, this.f219188t);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f219175d) + 0;
            String str12 = this.f219176e;
            if (str12 != null) {
                iE += gl5.a.j(2, str12);
            }
            String str13 = this.f219177f;
            if (str13 != null) {
                iE += gl5.a.j(3, str13);
            }
            String str14 = this.f219178g;
            if (str14 != null) {
                iE += gl5.a.j(4, str14);
            }
            int iE2 = iE + gl5.a.e(5, this.f219179h);
            String str15 = this.f219180i;
            if (str15 != null) {
                iE2 += gl5.a.j(6, str15);
            }
            String str16 = this.f219181m;
            if (str16 != null) {
                iE2 += gl5.a.j(7, str16);
            }
            String str17 = this.f219182n;
            if (str17 != null) {
                iE2 += gl5.a.j(8, str17);
            }
            String str18 = this.f219183o;
            if (str18 != null) {
                iE2 += gl5.a.j(9, str18);
            }
            String str19 = this.f219184p;
            if (str19 != null) {
                iE2 += gl5.a.j(10, str19);
            }
            String str20 = this.f219185q;
            if (str20 != null) {
                iE2 += gl5.a.j(11, str20);
            }
            String str21 = this.f219186r;
            if (str21 != null) {
                iE2 += gl5.a.j(12, str21);
            }
            String str22 = this.f219187s;
            if (str22 != null) {
                iE2 += gl5.a.j(13, str22);
            }
            return iE2 + gl5.a.a(14, this.f219188t);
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
        j jVar = (j) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                jVar.f219175d = aVar3.g(iIntValue);
                return 0;
            case 2:
                jVar.f219176e = aVar3.k(iIntValue);
                return 0;
            case 3:
                jVar.f219177f = aVar3.k(iIntValue);
                return 0;
            case 4:
                jVar.f219178g = aVar3.k(iIntValue);
                return 0;
            case 5:
                jVar.f219179h = aVar3.g(iIntValue);
                return 0;
            case 6:
                jVar.f219180i = aVar3.k(iIntValue);
                return 0;
            case 7:
                jVar.f219181m = aVar3.k(iIntValue);
                return 0;
            case 8:
                jVar.f219182n = aVar3.k(iIntValue);
                return 0;
            case 9:
                jVar.f219183o = aVar3.k(iIntValue);
                return 0;
            case 10:
                jVar.f219184p = aVar3.k(iIntValue);
                return 0;
            case 11:
                jVar.f219185q = aVar3.k(iIntValue);
                return 0;
            case 12:
                jVar.f219186r = aVar3.k(iIntValue);
                return 0;
            case 13:
                jVar.f219187s = aVar3.k(iIntValue);
                return 0;
            case 14:
                jVar.f219188t = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f219175d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "ret", numValueOf, false);
            eVar.d(jSONObject, "err_msg", this.f219176e, false);
            eVar.d(jSONObject, "enc_username", this.f219177f, false);
            eVar.d(jSONObject, "nickname", this.f219178g, false);
            eVar.d(jSONObject, "sex", Integer.valueOf(this.f219179h), false);
            eVar.d(jSONObject, "province", this.f219180i, false);
            eVar.d(jSONObject, "city", this.f219181m, false);
            eVar.d(jSONObject, "signature", this.f219182n, false);
            eVar.d(jSONObject, "big_head_img_url", this.f219183o, false);
            eVar.d(jSONObject, "small_head_img_url", this.f219184p, false);
            eVar.d(jSONObject, "text_status_ext_info", this.f219185q, false);
            eVar.d(jSONObject, "country", this.f219186r, false);
            eVar.d(jSONObject, "text_status_id", this.f219187s, false);
            eVar.d(jSONObject, "block", Boolean.valueOf(this.f219188t), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
