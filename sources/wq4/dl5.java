package wq4;

import org.json.JSONObject;

/* loaded from: classes7.dex */
public class dl5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f397417d;

    /* renamed from: e */
    public String f397418e;

    /* renamed from: f */
    public String f397419f;

    /* renamed from: g */
    public String f397420g;

    /* renamed from: h */
    public int f397421h;

    /* renamed from: i */
    public int f397422i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dl5)) {
            return false;
        }
        dl5 dl5Var = (dl5) fVar;
        return oy0.f.a(this.f397417d, dl5Var.f397417d) && oy0.f.a(this.f397418e, dl5Var.f397418e) && oy0.f.a(this.f397419f, dl5Var.f397419f) && oy0.f.a(this.f397420g, dl5Var.f397420g) && oy0.f.a(Integer.valueOf(this.f397421h), Integer.valueOf(dl5Var.f397421h)) && oy0.f.a(Integer.valueOf(this.f397422i), Integer.valueOf(dl5Var.f397422i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f397417d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f397418e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f397419f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f397420g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.e(5, this.f397421h);
            aVar.e(6, this.f397422i);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f397417d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f397418e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f397419f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f397420g;
            if (str8 != null) {
                iJ += gl5.a.j(4, str8);
            }
            return iJ + gl5.a.e(5, this.f397421h) + gl5.a.e(6, this.f397422i);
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
        dl5 dl5Var = (dl5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                dl5Var.f397417d = aVar3.k(iIntValue);
                return 0;
            case 2:
                dl5Var.f397418e = aVar3.k(iIntValue);
                return 0;
            case 3:
                dl5Var.f397419f = aVar3.k(iIntValue);
                return 0;
            case 4:
                dl5Var.f397420g = aVar3.k(iIntValue);
                return 0;
            case 5:
                dl5Var.f397421h = aVar3.g(iIntValue);
                return 0;
            case 6:
                dl5Var.f397422i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f397417d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "UserName", str, false);
            eVar.d(jSONObject, "SourceDisplayName", this.f397418e, false);
            eVar.d(jSONObject, "ThumbUrl", this.f397419f, false);
            eVar.d(jSONObject, "AppID", this.f397420g, false);
            eVar.d(jSONObject, "TradingGuaranteeFlag", Integer.valueOf(this.f397421h), false);
            eVar.d(jSONObject, "BrandOfficialFlag", Integer.valueOf(this.f397422i), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
