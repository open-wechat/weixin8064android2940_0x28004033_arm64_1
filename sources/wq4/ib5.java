package wq4;

import org.json.JSONObject;

/* loaded from: classes11.dex */
public class ib5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f401449d;

    /* renamed from: e, reason: collision with root package name */
    public String f401450e;

    /* renamed from: f, reason: collision with root package name */
    public String f401451f;

    /* renamed from: g, reason: collision with root package name */
    public String f401452g;

    /* renamed from: h, reason: collision with root package name */
    public String f401453h;

    /* renamed from: i, reason: collision with root package name */
    public String f401454i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ib5)) {
            return false;
        }
        ib5 ib5Var = (ib5) fVar;
        return oy0.f.a(this.f401449d, ib5Var.f401449d) && oy0.f.a(this.f401450e, ib5Var.f401450e) && oy0.f.a(this.f401451f, ib5Var.f401451f) && oy0.f.a(this.f401452g, ib5Var.f401452g) && oy0.f.a(this.f401453h, ib5Var.f401453h) && oy0.f.a(this.f401454i, ib5Var.f401454i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f401449d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f401450e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f401451f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f401452g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f401453h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f401454i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f401449d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f401450e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.f401451f;
            if (str9 != null) {
                iJ += gl5.a.j(3, str9);
            }
            String str10 = this.f401452g;
            if (str10 != null) {
                iJ += gl5.a.j(4, str10);
            }
            String str11 = this.f401453h;
            if (str11 != null) {
                iJ += gl5.a.j(5, str11);
            }
            String str12 = this.f401454i;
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
        ib5 ib5Var = (ib5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ib5Var.f401449d = aVar3.k(iIntValue);
                return 0;
            case 2:
                ib5Var.f401450e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ib5Var.f401451f = aVar3.k(iIntValue);
                return 0;
            case 4:
                ib5Var.f401452g = aVar3.k(iIntValue);
                return 0;
            case 5:
                ib5Var.f401453h = aVar3.k(iIntValue);
                return 0;
            case 6:
                ib5Var.f401454i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f401449d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "NickName", str, false);
            eVar.d(jSONObject, "PwdHash", this.f401450e, false);
            eVar.d(jSONObject, "HeadImgMd5", this.f401451f, false);
            eVar.d(jSONObject, "PhoneNumber", this.f401452g, false);
            eVar.d(jSONObject, "TimeZone", this.f401453h, false);
            eVar.d(jSONObject, "TimeZoneName", this.f401454i, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
