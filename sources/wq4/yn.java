package wq4;

import org.json.JSONObject;

/* loaded from: classes2.dex */
public class yn extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f415353d;

    /* renamed from: e, reason: collision with root package name */
    public String f415354e;

    /* renamed from: f, reason: collision with root package name */
    public String f415355f;

    /* renamed from: g, reason: collision with root package name */
    public String f415356g;

    /* renamed from: h, reason: collision with root package name */
    public int f415357h;

    /* renamed from: i, reason: collision with root package name */
    public String f415358i;

    /* renamed from: m, reason: collision with root package name */
    public int f415359m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yn)) {
            return false;
        }
        yn ynVar = (yn) fVar;
        return oy0.f.a(this.f415353d, ynVar.f415353d) && oy0.f.a(this.f415354e, ynVar.f415354e) && oy0.f.a(this.f415355f, ynVar.f415355f) && oy0.f.a(this.f415356g, ynVar.f415356g) && oy0.f.a(Integer.valueOf(this.f415357h), Integer.valueOf(ynVar.f415357h)) && oy0.f.a(this.f415358i, ynVar.f415358i) && oy0.f.a(Integer.valueOf(this.f415359m), Integer.valueOf(ynVar.f415359m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f415353d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f415354e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f415355f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f415356g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.e(5, this.f415357h);
            String str5 = this.f415358i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            aVar.e(7, this.f415359m);
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f415353d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f415354e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f415355f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f415356g;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            int iE = iJ + gl5.a.e(5, this.f415357h);
            String str10 = this.f415358i;
            if (str10 != null) {
                iE += gl5.a.j(6, str10);
            }
            return iE + gl5.a.e(7, this.f415359m);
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
        yn ynVar = (yn) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ynVar.f415353d = aVar3.k(iIntValue);
                return 0;
            case 2:
                ynVar.f415354e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ynVar.f415355f = aVar3.k(iIntValue);
                return 0;
            case 4:
                ynVar.f415356g = aVar3.k(iIntValue);
                return 0;
            case 5:
                ynVar.f415357h = aVar3.g(iIntValue);
                return 0;
            case 6:
                ynVar.f415358i = aVar3.k(iIntValue);
                return 0;
            case 7:
                ynVar.f415359m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f415353d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Title", str, false);
            eVar.d(jSONObject, "Url", this.f415354e, false);
            eVar.d(jSONObject, "Position", this.f415355f, false);
            eVar.d(jSONObject, "DetailInfo", this.f415356g, false);
            eVar.d(jSONObject, "StarLevel", Integer.valueOf(this.f415357h), false);
            eVar.d(jSONObject, "Average", this.f415358i, false);
            eVar.d(jSONObject, "PoiFlag", Integer.valueOf(this.f415359m), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
