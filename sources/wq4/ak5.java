package wq4;

import org.json.JSONObject;

/* loaded from: classes7.dex */
public class ak5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f394847d;

    /* renamed from: e */
    public String f394848e;

    /* renamed from: f */
    public String f394849f;

    /* renamed from: g */
    public String f394850g;

    /* renamed from: h */
    public String f394851h;

    /* renamed from: i */
    public String f394852i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ak5)) {
            return false;
        }
        ak5 ak5Var = (ak5) fVar;
        return oy0.f.a(this.f394847d, ak5Var.f394847d) && oy0.f.a(this.f394848e, ak5Var.f394848e) && oy0.f.a(this.f394849f, ak5Var.f394849f) && oy0.f.a(this.f394850g, ak5Var.f394850g) && oy0.f.a(this.f394851h, ak5Var.f394851h) && oy0.f.a(this.f394852i, ak5Var.f394852i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f394847d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f394848e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f394849f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f394850g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f394851h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f394852i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f394847d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f394848e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.f394849f;
            if (str9 != null) {
                iJ += gl5.a.j(3, str9);
            }
            String str10 = this.f394850g;
            if (str10 != null) {
                iJ += gl5.a.j(4, str10);
            }
            String str11 = this.f394851h;
            if (str11 != null) {
                iJ += gl5.a.j(5, str11);
            }
            String str12 = this.f394852i;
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
        ak5 ak5Var = (ak5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ak5Var.f394847d = aVar3.k(iIntValue);
                return 0;
            case 2:
                ak5Var.f394848e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ak5Var.f394849f = aVar3.k(iIntValue);
                return 0;
            case 4:
                ak5Var.f394850g = aVar3.k(iIntValue);
                return 0;
            case 5:
                ak5Var.f394851h = aVar3.k(iIntValue);
                return 0;
            case 6:
                ak5Var.f394852i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f394847d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Title", str, false);
            eVar.d(jSONObject, "UserName", this.f394848e, false);
            eVar.d(jSONObject, "HeadUrl", this.f394849f, false);
            eVar.d(jSONObject, "NickName", this.f394850g, false);
            eVar.d(jSONObject, "AuthJob", this.f394851h, false);
            eVar.d(jSONObject, "AuthIcon", this.f394852i, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
