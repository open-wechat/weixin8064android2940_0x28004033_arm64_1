package e64;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public class m0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f219225d;

    /* renamed from: e, reason: collision with root package name */
    public int f219226e;

    /* renamed from: f, reason: collision with root package name */
    public String f219227f;

    /* renamed from: g, reason: collision with root package name */
    public String f219228g;

    /* renamed from: h, reason: collision with root package name */
    public String f219229h;

    /* renamed from: i, reason: collision with root package name */
    public String f219230i;

    /* renamed from: m, reason: collision with root package name */
    public long f219231m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) fVar;
        return oy0.f.a(this.f219225d, m0Var.f219225d) && oy0.f.a(Integer.valueOf(this.f219226e), Integer.valueOf(m0Var.f219226e)) && oy0.f.a(this.f219227f, m0Var.f219227f) && oy0.f.a(this.f219228g, m0Var.f219228g) && oy0.f.a(this.f219229h, m0Var.f219229h) && oy0.f.a(this.f219230i, m0Var.f219230i) && oy0.f.a(Long.valueOf(this.f219231m), Long.valueOf(m0Var.f219231m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f219225d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f219226e);
            String str2 = this.f219227f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f219228g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f219229h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f219230i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            aVar.h(7, this.f219231m);
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f219225d;
            int iJ = (str6 != null ? 0 + gl5.a.j(1, str6) : 0) + gl5.a.e(2, this.f219226e);
            String str7 = this.f219227f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f219228g;
            if (str8 != null) {
                iJ += gl5.a.j(4, str8);
            }
            String str9 = this.f219229h;
            if (str9 != null) {
                iJ += gl5.a.j(5, str9);
            }
            String str10 = this.f219230i;
            if (str10 != null) {
                iJ += gl5.a.j(6, str10);
            }
            return iJ + gl5.a.h(7, this.f219231m);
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
        m0 m0Var = (m0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                m0Var.f219225d = aVar3.k(iIntValue);
                return 0;
            case 2:
                m0Var.f219226e = aVar3.g(iIntValue);
                return 0;
            case 3:
                m0Var.f219227f = aVar3.k(iIntValue);
                return 0;
            case 4:
                m0Var.f219228g = aVar3.k(iIntValue);
                return 0;
            case 5:
                m0Var.f219229h = aVar3.k(iIntValue);
                return 0;
            case 6:
                m0Var.f219230i = aVar3.k(iIntValue);
                return 0;
            case 7:
                m0Var.f219231m = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f219225d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "media_name", str, false);
            eVar.d(jSONObject, "media_type", Integer.valueOf(this.f219226e), false);
            eVar.d(jSONObject, "media_url", this.f219227f, false);
            eVar.d(jSONObject, "media_aes_key", this.f219228g, false);
            eVar.d(jSONObject, "media_thumb_url", this.f219229h, false);
            eVar.d(jSONObject, "media_thumb_aes_key", this.f219230i, false);
            eVar.d(jSONObject, "media_duration_ms", Long.valueOf(this.f219231m), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
