package wq4;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public class ej6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f398238d;

    /* renamed from: e, reason: collision with root package name */
    public String f398239e;

    /* renamed from: f, reason: collision with root package name */
    public String f398240f;

    /* renamed from: g, reason: collision with root package name */
    public String f398241g;

    /* renamed from: h, reason: collision with root package name */
    public String f398242h;

    /* renamed from: i, reason: collision with root package name */
    public String f398243i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ej6)) {
            return false;
        }
        ej6 ej6Var = (ej6) fVar;
        return oy0.f.a(this.f398238d, ej6Var.f398238d) && oy0.f.a(this.f398239e, ej6Var.f398239e) && oy0.f.a(this.f398240f, ej6Var.f398240f) && oy0.f.a(this.f398241g, ej6Var.f398241g) && oy0.f.a(this.f398242h, ej6Var.f398242h) && oy0.f.a(this.f398243i, ej6Var.f398243i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f398238d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f398239e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f398240f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f398241g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f398242h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f398243i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f398238d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f398239e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.f398240f;
            if (str9 != null) {
                iJ += gl5.a.j(3, str9);
            }
            String str10 = this.f398241g;
            if (str10 != null) {
                iJ += gl5.a.j(4, str10);
            }
            String str11 = this.f398242h;
            if (str11 != null) {
                iJ += gl5.a.j(5, str11);
            }
            String str12 = this.f398243i;
            return str12 != null ? iJ + gl5.a.j(6, str12) : iJ;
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
        ej6 ej6Var = (ej6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ej6Var.f398238d = aVar3.k(iIntValue);
                return 0;
            case 2:
                ej6Var.f398239e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ej6Var.f398240f = aVar3.k(iIntValue);
                return 0;
            case 4:
                ej6Var.f398241g = aVar3.k(iIntValue);
                return 0;
            case 5:
                ej6Var.f398242h = aVar3.k(iIntValue);
                return 0;
            case 6:
                ej6Var.f398243i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f398238d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "UserName", str, false);
            eVar.d(jSONObject, "MatchWord", this.f398239e, false);
            eVar.d(jSONObject, "NickName", this.f398240f, false);
            eVar.d(jSONObject, "Remark", this.f398241g, false);
            eVar.d(jSONObject, "Alias", this.f398242h, false);
            eVar.d(jSONObject, "Description", this.f398243i, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
