package wq4;

import org.json.JSONObject;

/* loaded from: classes7.dex */
public class lk5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f404178d;

    /* renamed from: e */
    public String f404179e;

    /* renamed from: f */
    public String f404180f;

    /* renamed from: g */
    public int f404181g;

    /* renamed from: h */
    public String f404182h;

    /* renamed from: i */
    public String f404183i;

    /* renamed from: m */
    public String f404184m;

    /* renamed from: n */
    public String f404185n;

    /* renamed from: o */
    public String f404186o;

    /* renamed from: p */
    public String f404187p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lk5)) {
            return false;
        }
        lk5 lk5Var = (lk5) fVar;
        return oy0.f.a(this.f404178d, lk5Var.f404178d) && oy0.f.a(this.f404179e, lk5Var.f404179e) && oy0.f.a(this.f404180f, lk5Var.f404180f) && oy0.f.a(Integer.valueOf(this.f404181g), Integer.valueOf(lk5Var.f404181g)) && oy0.f.a(this.f404182h, lk5Var.f404182h) && oy0.f.a(this.f404183i, lk5Var.f404183i) && oy0.f.a(this.f404184m, lk5Var.f404184m) && oy0.f.a(this.f404185n, lk5Var.f404185n) && oy0.f.a(this.f404186o, lk5Var.f404186o) && oy0.f.a(this.f404187p, lk5Var.f404187p);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f404178d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f404179e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f404180f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f404181g);
            String str4 = this.f404182h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f404183i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f404184m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f404185n;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            String str8 = this.f404186o;
            if (str8 != null) {
                aVar.j(9, str8);
            }
            String str9 = this.f404187p;
            if (str9 != null) {
                aVar.j(10, str9);
            }
            return 0;
        }
        if (i16 == 1) {
            String str10 = this.f404178d;
            int iJ = str10 != null ? 0 + gl5.a.j(1, str10) : 0;
            String str11 = this.f404179e;
            if (str11 != null) {
                iJ += gl5.a.j(2, str11);
            }
            String str12 = this.f404180f;
            if (str12 != null) {
                iJ += gl5.a.j(3, str12);
            }
            int iE = iJ + gl5.a.e(4, this.f404181g);
            String str13 = this.f404182h;
            if (str13 != null) {
                iE += gl5.a.j(5, str13);
            }
            String str14 = this.f404183i;
            if (str14 != null) {
                iE += gl5.a.j(6, str14);
            }
            String str15 = this.f404184m;
            if (str15 != null) {
                iE += gl5.a.j(7, str15);
            }
            String str16 = this.f404185n;
            if (str16 != null) {
                iE += gl5.a.j(8, str16);
            }
            String str17 = this.f404186o;
            if (str17 != null) {
                iE += gl5.a.j(9, str17);
            }
            String str18 = this.f404187p;
            return str18 != null ? iE + gl5.a.j(10, str18) : iE;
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
        lk5 lk5Var = (lk5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                lk5Var.f404178d = aVar3.k(iIntValue);
                return 0;
            case 2:
                lk5Var.f404179e = aVar3.k(iIntValue);
                return 0;
            case 3:
                lk5Var.f404180f = aVar3.k(iIntValue);
                return 0;
            case 4:
                lk5Var.f404181g = aVar3.g(iIntValue);
                return 0;
            case 5:
                lk5Var.f404182h = aVar3.k(iIntValue);
                return 0;
            case 6:
                lk5Var.f404183i = aVar3.k(iIntValue);
                return 0;
            case 7:
                lk5Var.f404184m = aVar3.k(iIntValue);
                return 0;
            case 8:
                lk5Var.f404185n = aVar3.k(iIntValue);
                return 0;
            case 9:
                lk5Var.f404186o = aVar3.k(iIntValue);
                return 0;
            case 10:
                lk5Var.f404187p = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f404178d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "AppId", str, false);
            eVar.d(jSONObject, "Page", this.f404179e, false);
            eVar.d(jSONObject, "Query", this.f404180f, false);
            eVar.d(jSONObject, "SourceType", Integer.valueOf(this.f404181g), false);
            eVar.d(jSONObject, "MinVersion", this.f404182h, false);
            eVar.d(jSONObject, "Title", this.f404183i, false);
            eVar.d(jSONObject, "Desc", this.f404184m, false);
            eVar.d(jSONObject, "ThumbUrl", this.f404185n, false);
            eVar.d(jSONObject, "SrcId", this.f404186o, false);
            eVar.d(jSONObject, "NsLink", this.f404187p, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
