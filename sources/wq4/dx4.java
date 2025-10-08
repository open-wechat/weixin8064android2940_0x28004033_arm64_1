package wq4;

import org.json.JSONObject;

/* loaded from: classes9.dex */
public class dx4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f397721d;

    /* renamed from: e, reason: collision with root package name */
    public String f397722e;

    /* renamed from: f, reason: collision with root package name */
    public String f397723f;

    /* renamed from: g, reason: collision with root package name */
    public String f397724g;

    /* renamed from: h, reason: collision with root package name */
    public float f397725h;

    /* renamed from: i, reason: collision with root package name */
    public float f397726i;

    /* renamed from: m, reason: collision with root package name */
    public String f397727m;

    /* renamed from: n, reason: collision with root package name */
    public long f397728n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dx4)) {
            return false;
        }
        dx4 dx4Var = (dx4) fVar;
        return oy0.f.a(this.f397721d, dx4Var.f397721d) && oy0.f.a(this.f397722e, dx4Var.f397722e) && oy0.f.a(this.f397723f, dx4Var.f397723f) && oy0.f.a(this.f397724g, dx4Var.f397724g) && oy0.f.a(Float.valueOf(this.f397725h), Float.valueOf(dx4Var.f397725h)) && oy0.f.a(Float.valueOf(this.f397726i), Float.valueOf(dx4Var.f397726i)) && oy0.f.a(this.f397727m, dx4Var.f397727m) && oy0.f.a(Long.valueOf(this.f397728n), Long.valueOf(dx4Var.f397728n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f397721d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f397722e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f397723f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f397724g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.d(5, this.f397725h);
            aVar.d(6, this.f397726i);
            String str5 = this.f397727m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            aVar.h(8, this.f397728n);
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f397721d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f397722e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f397723f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f397724g;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            int iD = iJ + gl5.a.d(5, this.f397725h) + gl5.a.d(6, this.f397726i);
            String str10 = this.f397727m;
            if (str10 != null) {
                iD += gl5.a.j(7, str10);
            }
            return iD + gl5.a.h(8, this.f397728n);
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
        dx4 dx4Var = (dx4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                dx4Var.f397721d = aVar3.k(iIntValue);
                return 0;
            case 2:
                dx4Var.f397722e = aVar3.k(iIntValue);
                return 0;
            case 3:
                dx4Var.f397723f = aVar3.k(iIntValue);
                return 0;
            case 4:
                dx4Var.f397724g = aVar3.k(iIntValue);
                return 0;
            case 5:
                dx4Var.f397725h = aVar3.f(iIntValue);
                return 0;
            case 6:
                dx4Var.f397726i = aVar3.f(iIntValue);
                return 0;
            case 7:
                dx4Var.f397727m = aVar3.k(iIntValue);
                return 0;
            case 8:
                dx4Var.f397728n = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f397721d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "PoiID", str, false);
            eVar.d(jSONObject, "Country", this.f397722e, false);
            eVar.d(jSONObject, "City", this.f397723f, false);
            eVar.d(jSONObject, "PoiName", this.f397724g, false);
            eVar.d(jSONObject, "Latitude", Float.valueOf(this.f397725h), false);
            eVar.d(jSONObject, "Longitude", Float.valueOf(this.f397726i), false);
            eVar.d(jSONObject, "PoiQuery", this.f397727m, false);
            eVar.d(jSONObject, "SnsID", Long.valueOf(this.f397728n), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
