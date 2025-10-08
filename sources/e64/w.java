package e64;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public class w extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f219361d;

    /* renamed from: e */
    public String f219362e;

    /* renamed from: f */
    public String f219363f;

    /* renamed from: g */
    public String f219364g;

    /* renamed from: h */
    public String f219365h;

    /* renamed from: i */
    public String f219366i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof w)) {
            return false;
        }
        w wVar = (w) fVar;
        return oy0.f.a(this.f219361d, wVar.f219361d) && oy0.f.a(this.f219362e, wVar.f219362e) && oy0.f.a(this.f219363f, wVar.f219363f) && oy0.f.a(this.f219364g, wVar.f219364g) && oy0.f.a(this.f219365h, wVar.f219365h) && oy0.f.a(this.f219366i, wVar.f219366i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f219361d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f219362e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f219363f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f219364g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f219365h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f219366i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f219361d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f219362e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.f219363f;
            if (str9 != null) {
                iJ += gl5.a.j(3, str9);
            }
            String str10 = this.f219364g;
            if (str10 != null) {
                iJ += gl5.a.j(4, str10);
            }
            String str11 = this.f219365h;
            if (str11 != null) {
                iJ += gl5.a.j(5, str11);
            }
            String str12 = this.f219366i;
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
        w wVar = (w) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                wVar.f219361d = aVar3.k(iIntValue);
                return 0;
            case 2:
                wVar.f219362e = aVar3.k(iIntValue);
                return 0;
            case 3:
                wVar.f219363f = aVar3.k(iIntValue);
                return 0;
            case 4:
                wVar.f219364g = aVar3.k(iIntValue);
                return 0;
            case 5:
                wVar.f219365h = aVar3.k(iIntValue);
                return 0;
            case 6:
                wVar.f219366i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f219361d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "statusDesc", str, false);
            eVar.d(jSONObject, "statusIconId", this.f219362e, false);
            eVar.d(jSONObject, "sourceJumpType", this.f219363f, false);
            eVar.d(jSONObject, "sourceWeAppUserName", this.f219364g, false);
            eVar.d(jSONObject, "sourceWeAppPagePath", this.f219365h, false);
            eVar.d(jSONObject, "sourceH5Url", this.f219366i, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
