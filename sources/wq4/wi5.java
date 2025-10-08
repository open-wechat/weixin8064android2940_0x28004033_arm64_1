package wq4;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public class wi5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f413455d;

    /* renamed from: e */
    public String f413456e;

    /* renamed from: f */
    public int f413457f;

    /* renamed from: g */
    public String f413458g;

    /* renamed from: h */
    public String f413459h;

    /* renamed from: i */
    public String f413460i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wi5)) {
            return false;
        }
        wi5 wi5Var = (wi5) fVar;
        return oy0.f.a(this.f413455d, wi5Var.f413455d) && oy0.f.a(this.f413456e, wi5Var.f413456e) && oy0.f.a(Integer.valueOf(this.f413457f), Integer.valueOf(wi5Var.f413457f)) && oy0.f.a(this.f413458g, wi5Var.f413458g) && oy0.f.a(this.f413459h, wi5Var.f413459h) && oy0.f.a(this.f413460i, wi5Var.f413460i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f413455d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f413456e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f413457f);
            String str3 = this.f413458g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f413459h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f413460i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f413455d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f413456e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            int iE = iJ + gl5.a.e(3, this.f413457f);
            String str8 = this.f413458g;
            if (str8 != null) {
                iE += gl5.a.j(4, str8);
            }
            String str9 = this.f413459h;
            if (str9 != null) {
                iE += gl5.a.j(5, str9);
            }
            String str10 = this.f413460i;
            return str10 != null ? iE + gl5.a.j(6, str10) : iE;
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
        wi5 wi5Var = (wi5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                wi5Var.f413455d = aVar3.k(iIntValue);
                return 0;
            case 2:
                wi5Var.f413456e = aVar3.k(iIntValue);
                return 0;
            case 3:
                wi5Var.f413457f = aVar3.g(iIntValue);
                return 0;
            case 4:
                wi5Var.f413458g = aVar3.k(iIntValue);
                return 0;
            case 5:
                wi5Var.f413459h = aVar3.k(iIntValue);
                return 0;
            case 6:
                wi5Var.f413460i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public JSONObject toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f413455d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "scope", str, false);
            eVar.d(jSONObject, "desc", this.f413456e, false);
            eVar.d(jSONObject, "state", Integer.valueOf(this.f413457f), false);
            eVar.d(jSONObject, "icon_url", this.f413458g, false);
            eVar.d(jSONObject, "dark_mode_icon_url", this.f413459h, false);
            eVar.d(jSONObject, "sub_desc", this.f413460i, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
