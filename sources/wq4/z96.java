package wq4;

import org.json.JSONObject;

/* loaded from: classes9.dex */
public class z96 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f415861d;

    /* renamed from: e */
    public String f415862e;

    /* renamed from: f */
    public String f415863f;

    /* renamed from: g */
    public String f415864g;

    /* renamed from: h */
    public String f415865h;

    /* renamed from: i */
    public String f415866i;

    /* renamed from: m */
    public String f415867m;

    /* renamed from: n */
    public String f415868n;

    /* renamed from: o */
    public int f415869o;

    /* renamed from: p */
    public int f415870p;

    /* renamed from: q */
    public String f415871q;

    /* renamed from: r */
    public String f415872r;

    /* renamed from: s */
    public int f415873s;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof z96)) {
            return false;
        }
        z96 z96Var = (z96) fVar;
        return oy0.f.a(this.f415861d, z96Var.f415861d) && oy0.f.a(this.f415862e, z96Var.f415862e) && oy0.f.a(this.f415863f, z96Var.f415863f) && oy0.f.a(this.f415864g, z96Var.f415864g) && oy0.f.a(this.f415865h, z96Var.f415865h) && oy0.f.a(this.f415866i, z96Var.f415866i) && oy0.f.a(this.f415867m, z96Var.f415867m) && oy0.f.a(this.f415868n, z96Var.f415868n) && oy0.f.a(Integer.valueOf(this.f415869o), Integer.valueOf(z96Var.f415869o)) && oy0.f.a(Integer.valueOf(this.f415870p), Integer.valueOf(z96Var.f415870p)) && oy0.f.a(this.f415871q, z96Var.f415871q) && oy0.f.a(this.f415872r, z96Var.f415872r) && oy0.f.a(Integer.valueOf(this.f415873s), Integer.valueOf(z96Var.f415873s));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f415861d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f415862e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f415863f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f415864g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f415865h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f415866i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            String str7 = this.f415867m;
            if (str7 != null) {
                aVar.j(7, str7);
            }
            String str8 = this.f415868n;
            if (str8 != null) {
                aVar.j(8, str8);
            }
            aVar.e(9, this.f415869o);
            aVar.e(10, this.f415870p);
            String str9 = this.f415871q;
            if (str9 != null) {
                aVar.j(11, str9);
            }
            String str10 = this.f415872r;
            if (str10 != null) {
                aVar.j(12, str10);
            }
            aVar.e(13, this.f415873s);
            return 0;
        }
        if (i16 == 1) {
            String str11 = this.f415861d;
            int iJ = str11 != null ? 0 + gl5.a.j(1, str11) : 0;
            String str12 = this.f415862e;
            if (str12 != null) {
                iJ += gl5.a.j(2, str12);
            }
            String str13 = this.f415863f;
            if (str13 != null) {
                iJ += gl5.a.j(3, str13);
            }
            String str14 = this.f415864g;
            if (str14 != null) {
                iJ += gl5.a.j(4, str14);
            }
            String str15 = this.f415865h;
            if (str15 != null) {
                iJ += gl5.a.j(5, str15);
            }
            String str16 = this.f415866i;
            if (str16 != null) {
                iJ += gl5.a.j(6, str16);
            }
            String str17 = this.f415867m;
            if (str17 != null) {
                iJ += gl5.a.j(7, str17);
            }
            String str18 = this.f415868n;
            if (str18 != null) {
                iJ += gl5.a.j(8, str18);
            }
            int iE = iJ + gl5.a.e(9, this.f415869o) + gl5.a.e(10, this.f415870p);
            String str19 = this.f415871q;
            if (str19 != null) {
                iE += gl5.a.j(11, str19);
            }
            String str20 = this.f415872r;
            if (str20 != null) {
                iE += gl5.a.j(12, str20);
            }
            return iE + gl5.a.e(13, this.f415873s);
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
        z96 z96Var = (z96) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                z96Var.f415861d = aVar3.k(iIntValue);
                return 0;
            case 2:
                z96Var.f415862e = aVar3.k(iIntValue);
                return 0;
            case 3:
                z96Var.f415863f = aVar3.k(iIntValue);
                return 0;
            case 4:
                z96Var.f415864g = aVar3.k(iIntValue);
                return 0;
            case 5:
                z96Var.f415865h = aVar3.k(iIntValue);
                return 0;
            case 6:
                z96Var.f415866i = aVar3.k(iIntValue);
                return 0;
            case 7:
                z96Var.f415867m = aVar3.k(iIntValue);
                return 0;
            case 8:
                z96Var.f415868n = aVar3.k(iIntValue);
                return 0;
            case 9:
                z96Var.f415869o = aVar3.g(iIntValue);
                return 0;
            case 10:
                z96Var.f415870p = aVar3.g(iIntValue);
                return 0;
            case 11:
                z96Var.f415871q = aVar3.k(iIntValue);
                return 0;
            case 12:
                z96Var.f415872r = aVar3.k(iIntValue);
                return 0;
            case 13:
                z96Var.f415873s = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f415861d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "RequestId", str, false);
            eVar.d(jSONObject, "DocId", this.f415862e, false);
            eVar.d(jSONObject, "Content", this.f415863f, false);
            eVar.d(jSONObject, "ReplyId", this.f415864g, false);
            eVar.d(jSONObject, "SubReplyId", this.f415865h, false);
            eVar.d(jSONObject, "DocUrl", this.f415866i, false);
            eVar.d(jSONObject, "Title", this.f415867m, false);
            eVar.d(jSONObject, "SearchId", this.f415868n, false);
            eVar.d(jSONObject, "Scene", Integer.valueOf(this.f415869o), false);
            eVar.d(jSONObject, "SubScene", Integer.valueOf(this.f415870p), false);
            eVar.d(jSONObject, "ByPass", this.f415871q, false);
            eVar.d(jSONObject, "Vid", this.f415872r, false);
            eVar.d(jSONObject, "Source", Integer.valueOf(this.f415873s), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
