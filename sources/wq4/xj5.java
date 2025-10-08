package wq4;

import org.json.JSONObject;

/* loaded from: classes7.dex */
public class xj5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f414387d;

    /* renamed from: e */
    public int f414388e;

    /* renamed from: f */
    public String f414389f;

    /* renamed from: g */
    public String f414390g;

    /* renamed from: h */
    public String f414391h;

    /* renamed from: i */
    public String f414392i;

    /* renamed from: m */
    public String f414393m;

    /* renamed from: n */
    public String f414394n;

    /* renamed from: o */
    public String f414395o;

    /* renamed from: p */
    public int f414396p;

    /* renamed from: q */
    public int f414397q;

    /* renamed from: r */
    public String f414398r;

    /* renamed from: s */
    public String f414399s;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xj5)) {
            return false;
        }
        xj5 xj5Var = (xj5) fVar;
        return oy0.f.a(this.f414387d, xj5Var.f414387d) && oy0.f.a(Integer.valueOf(this.f414388e), Integer.valueOf(xj5Var.f414388e)) && oy0.f.a(this.f414389f, xj5Var.f414389f) && oy0.f.a(this.f414390g, xj5Var.f414390g) && oy0.f.a(this.f414391h, xj5Var.f414391h) && oy0.f.a(this.f414392i, xj5Var.f414392i) && oy0.f.a(this.f414393m, xj5Var.f414393m) && oy0.f.a(this.f414394n, xj5Var.f414394n) && oy0.f.a(this.f414395o, xj5Var.f414395o) && oy0.f.a(Integer.valueOf(this.f414396p), Integer.valueOf(xj5Var.f414396p)) && oy0.f.a(Integer.valueOf(this.f414397q), Integer.valueOf(xj5Var.f414397q)) && oy0.f.a(this.f414398r, xj5Var.f414398r) && oy0.f.a(this.f414399s, xj5Var.f414399s);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f414387d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f414388e);
            String str2 = this.f414389f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f414390g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f414391h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f414392i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f414393m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f414394n;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            String str8 = this.f414395o;
            if (str8 != null) {
                aVar.j(9, str8);
            }
            aVar.e(10, this.f414396p);
            aVar.e(11, this.f414397q);
            String str9 = this.f414398r;
            if (str9 != null) {
                aVar.j(12, str9);
            }
            String str10 = this.f414399s;
            if (str10 == null) {
                return 0;
            }
            aVar.j(13, str10);
            return 0;
        }
        if (i16 == 1) {
            String str11 = this.f414387d;
            int iJ = (str11 != null ? 0 + gl5.a.j(1, str11) : 0) + gl5.a.e(2, this.f414388e);
            String str12 = this.f414389f;
            if (str12 != null) {
                iJ += gl5.a.j(3, str12);
            }
            String str13 = this.f414390g;
            if (str13 != null) {
                iJ += gl5.a.j(4, str13);
            }
            String str14 = this.f414391h;
            if (str14 != null) {
                iJ += gl5.a.j(5, str14);
            }
            String str15 = this.f414392i;
            if (str15 != null) {
                iJ += gl5.a.j(6, str15);
            }
            String str16 = this.f414393m;
            if (str16 != null) {
                iJ += gl5.a.j(7, str16);
            }
            String str17 = this.f414394n;
            if (str17 != null) {
                iJ += gl5.a.j(8, str17);
            }
            String str18 = this.f414395o;
            if (str18 != null) {
                iJ += gl5.a.j(9, str18);
            }
            int iE = iJ + gl5.a.e(10, this.f414396p) + gl5.a.e(11, this.f414397q);
            String str19 = this.f414398r;
            if (str19 != null) {
                iE += gl5.a.j(12, str19);
            }
            String str20 = this.f414399s;
            return str20 != null ? iE + gl5.a.j(13, str20) : iE;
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
        xj5 xj5Var = (xj5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                xj5Var.f414387d = aVar3.k(iIntValue);
                return 0;
            case 2:
                xj5Var.f414388e = aVar3.g(iIntValue);
                return 0;
            case 3:
                xj5Var.f414389f = aVar3.k(iIntValue);
                return 0;
            case 4:
                xj5Var.f414390g = aVar3.k(iIntValue);
                return 0;
            case 5:
                xj5Var.f414391h = aVar3.k(iIntValue);
                return 0;
            case 6:
                xj5Var.f414392i = aVar3.k(iIntValue);
                return 0;
            case 7:
                xj5Var.f414393m = aVar3.k(iIntValue);
                return 0;
            case 8:
                xj5Var.f414394n = aVar3.k(iIntValue);
                return 0;
            case 9:
                xj5Var.f414395o = aVar3.k(iIntValue);
                return 0;
            case 10:
                xj5Var.f414396p = aVar3.g(iIntValue);
                return 0;
            case 11:
                xj5Var.f414397q = aVar3.g(iIntValue);
                return 0;
            case 12:
                xj5Var.f414398r = aVar3.k(iIntValue);
                return 0;
            case 13:
                xj5Var.f414399s = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f414387d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "EmoticonMD5", str, false);
            eVar.d(jSONObject, "EmoticonType", Integer.valueOf(this.f414388e), false);
            eVar.d(jSONObject, "EmoticonProductId", this.f414389f, false);
            eVar.d(jSONObject, "ThumbImgUrl", this.f414390g, false);
            eVar.d(jSONObject, "DesignerId", this.f414391h, false);
            eVar.d(jSONObject, "ActivityId", this.f414392i, false);
            eVar.d(jSONObject, "AttachedText", this.f414393m, false);
            eVar.d(jSONObject, "AttachedTextColor", this.f414394n, false);
            eVar.d(jSONObject, "LensId", this.f414395o, false);
            eVar.d(jSONObject, "EmoticonWidth", Integer.valueOf(this.f414396p), false);
            eVar.d(jSONObject, "EmoticonHeight", Integer.valueOf(this.f414397q), false);
            eVar.d(jSONObject, "EncryptUrl", this.f414398r, false);
            eVar.d(jSONObject, "AesKey", this.f414399s, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
