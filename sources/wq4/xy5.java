package wq4;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public class xy5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f414738d;

    /* renamed from: e, reason: collision with root package name */
    public String f414739e;

    /* renamed from: f, reason: collision with root package name */
    public int f414740f;

    /* renamed from: g, reason: collision with root package name */
    public String f414741g;

    /* renamed from: h, reason: collision with root package name */
    public String f414742h;

    /* renamed from: i, reason: collision with root package name */
    public String f414743i;

    /* renamed from: m, reason: collision with root package name */
    public String f414744m;

    /* renamed from: n, reason: collision with root package name */
    public String f414745n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xy5)) {
            return false;
        }
        xy5 xy5Var = (xy5) fVar;
        return oy0.f.a(this.f414738d, xy5Var.f414738d) && oy0.f.a(this.f414739e, xy5Var.f414739e) && oy0.f.a(Integer.valueOf(this.f414740f), Integer.valueOf(xy5Var.f414740f)) && oy0.f.a(this.f414741g, xy5Var.f414741g) && oy0.f.a(this.f414742h, xy5Var.f414742h) && oy0.f.a(this.f414743i, xy5Var.f414743i) && oy0.f.a(this.f414744m, xy5Var.f414744m) && oy0.f.a(this.f414745n, xy5Var.f414745n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f414738d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f414739e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f414740f);
            String str3 = this.f414741g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f414742h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f414743i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f414744m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f414745n;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f414738d;
            int iJ = str8 != null ? 0 + gl5.a.j(1, str8) : 0;
            String str9 = this.f414739e;
            if (str9 != null) {
                iJ += gl5.a.j(2, str9);
            }
            int iE = iJ + gl5.a.e(3, this.f414740f);
            String str10 = this.f414741g;
            if (str10 != null) {
                iE += gl5.a.j(4, str10);
            }
            String str11 = this.f414742h;
            if (str11 != null) {
                iE += gl5.a.j(5, str11);
            }
            String str12 = this.f414743i;
            if (str12 != null) {
                iE += gl5.a.j(6, str12);
            }
            String str13 = this.f414744m;
            if (str13 != null) {
                iE += gl5.a.j(7, str13);
            }
            String str14 = this.f414745n;
            return str14 != null ? iE + gl5.a.j(8, str14) : iE;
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
        xy5 xy5Var = (xy5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                xy5Var.f414738d = aVar3.k(iIntValue);
                return 0;
            case 2:
                xy5Var.f414739e = aVar3.k(iIntValue);
                return 0;
            case 3:
                xy5Var.f414740f = aVar3.g(iIntValue);
                return 0;
            case 4:
                xy5Var.f414741g = aVar3.k(iIntValue);
                return 0;
            case 5:
                xy5Var.f414742h = aVar3.k(iIntValue);
                return 0;
            case 6:
                xy5Var.f414743i = aVar3.k(iIntValue);
                return 0;
            case 7:
                xy5Var.f414744m = aVar3.k(iIntValue);
                return 0;
            case 8:
                xy5Var.f414745n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f414738d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Signature", str, false);
            eVar.d(jSONObject, "BGurl", this.f414739e, false);
            eVar.d(jSONObject, "BGsize", Integer.valueOf(this.f414740f), false);
            eVar.d(jSONObject, "BGmd5sum", this.f414741g, false);
            eVar.d(jSONObject, "BGaeskey", this.f414742h, false);
            eVar.d(jSONObject, "BGauthkey", this.f414743i, false);
            eVar.d(jSONObject, "BGid", this.f414744m, false);
            eVar.d(jSONObject, "BGfileid", this.f414745n, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
