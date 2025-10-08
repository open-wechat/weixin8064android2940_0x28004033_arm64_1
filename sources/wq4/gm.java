package wq4;

import org.json.JSONObject;

/* loaded from: classes9.dex */
public class gm extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f400033d;

    /* renamed from: e */
    public int f400034e;

    /* renamed from: f */
    public int f400035f;

    /* renamed from: g */
    public String f400036g;

    /* renamed from: h */
    public int f400037h;

    /* renamed from: i */
    public String f400038i;

    /* renamed from: m */
    public int f400039m;

    /* renamed from: n */
    public int f400040n;

    /* renamed from: o */
    public int f400041o;

    /* renamed from: p */
    public String f400042p;

    /* renamed from: q */
    public int f400043q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gm)) {
            return false;
        }
        gm gmVar = (gm) fVar;
        return oy0.f.a(this.f400033d, gmVar.f400033d) && oy0.f.a(Integer.valueOf(this.f400034e), Integer.valueOf(gmVar.f400034e)) && oy0.f.a(Integer.valueOf(this.f400035f), Integer.valueOf(gmVar.f400035f)) && oy0.f.a(this.f400036g, gmVar.f400036g) && oy0.f.a(Integer.valueOf(this.f400037h), Integer.valueOf(gmVar.f400037h)) && oy0.f.a(this.f400038i, gmVar.f400038i) && oy0.f.a(Integer.valueOf(this.f400039m), Integer.valueOf(gmVar.f400039m)) && oy0.f.a(Integer.valueOf(this.f400040n), Integer.valueOf(gmVar.f400040n)) && oy0.f.a(Integer.valueOf(this.f400041o), Integer.valueOf(gmVar.f400041o)) && oy0.f.a(this.f400042p, gmVar.f400042p) && oy0.f.a(Integer.valueOf(this.f400043q), Integer.valueOf(gmVar.f400043q));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f400033d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f400034e);
            aVar.e(3, this.f400035f);
            String str2 = this.f400036g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.e(5, this.f400037h);
            String str3 = this.f400038i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            aVar.e(7, this.f400039m);
            aVar.e(8, this.f400040n);
            aVar.e(9, this.f400041o);
            String str4 = this.f400042p;
            if (str4 != null) {
                aVar.j(10, str4);
            }
            aVar.e(15, this.f400043q);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f400033d;
            int iJ = (str5 != null ? 0 + gl5.a.j(1, str5) : 0) + gl5.a.e(2, this.f400034e) + gl5.a.e(3, this.f400035f);
            String str6 = this.f400036g;
            if (str6 != null) {
                iJ += gl5.a.j(4, str6);
            }
            int iE = iJ + gl5.a.e(5, this.f400037h);
            String str7 = this.f400038i;
            if (str7 != null) {
                iE += gl5.a.j(6, str7);
            }
            int iE2 = iE + gl5.a.e(7, this.f400039m) + gl5.a.e(8, this.f400040n) + gl5.a.e(9, this.f400041o);
            String str8 = this.f400042p;
            if (str8 != null) {
                iE2 += gl5.a.j(10, str8);
            }
            return iE2 + gl5.a.e(15, this.f400043q);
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
        gm gmVar = (gm) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 15) {
            gmVar.f400043q = aVar3.g(iIntValue);
            return 0;
        }
        switch (iIntValue) {
            case 1:
                gmVar.f400033d = aVar3.k(iIntValue);
                return 0;
            case 2:
                gmVar.f400034e = aVar3.g(iIntValue);
                return 0;
            case 3:
                gmVar.f400035f = aVar3.g(iIntValue);
                return 0;
            case 4:
                gmVar.f400036g = aVar3.k(iIntValue);
                return 0;
            case 5:
                gmVar.f400037h = aVar3.g(iIntValue);
                return 0;
            case 6:
                gmVar.f400038i = aVar3.k(iIntValue);
                return 0;
            case 7:
                gmVar.f400039m = aVar3.g(iIntValue);
                return 0;
            case 8:
                gmVar.f400040n = aVar3.g(iIntValue);
                return 0;
            case 9:
                gmVar.f400041o = aVar3.g(iIntValue);
                return 0;
            case 10:
                gmVar.f400042p = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f400033d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "appid", str, false);
            eVar.d(jSONObject, "version_type", Integer.valueOf(this.f400034e), false);
            eVar.d(jSONObject, "app_version", Integer.valueOf(this.f400035f), false);
            eVar.d(jSONObject, "extinfo", this.f400036g, false);
            eVar.d(jSONObject, "appuin", Integer.valueOf(this.f400037h), false);
            eVar.d(jSONObject, "debugurl", this.f400038i, false);
            eVar.d(jSONObject, "isrefresh", Integer.valueOf(this.f400039m), false);
            eVar.d(jSONObject, "isdevtools", Integer.valueOf(this.f400040n), false);
            eVar.d(jSONObject, "isusing_cached_location", Integer.valueOf(this.f400041o), false);
            eVar.d(jSONObject, "from_url", this.f400042p, false);
            eVar.d(jSONObject, "screen_width", Integer.valueOf(this.f400043q), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
