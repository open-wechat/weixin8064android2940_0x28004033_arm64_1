package wq4;

import org.json.JSONObject;

/* loaded from: classes7.dex */
public class fw extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f399434d;

    /* renamed from: e, reason: collision with root package name */
    public String f399435e;

    /* renamed from: f, reason: collision with root package name */
    public String f399436f;

    /* renamed from: g, reason: collision with root package name */
    public String f399437g;

    /* renamed from: h, reason: collision with root package name */
    public String f399438h;

    /* renamed from: i, reason: collision with root package name */
    public int f399439i;

    /* renamed from: m, reason: collision with root package name */
    public String f399440m;

    /* renamed from: n, reason: collision with root package name */
    public int f399441n;

    /* renamed from: o, reason: collision with root package name */
    public String f399442o;

    /* renamed from: p, reason: collision with root package name */
    public String f399443p;

    /* renamed from: q, reason: collision with root package name */
    public String f399444q;

    /* renamed from: r, reason: collision with root package name */
    public String f399445r;

    /* renamed from: s, reason: collision with root package name */
    public String f399446s;

    /* renamed from: t, reason: collision with root package name */
    public String f399447t;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fw)) {
            return false;
        }
        fw fwVar = (fw) fVar;
        return oy0.f.a(this.f399434d, fwVar.f399434d) && oy0.f.a(this.f399435e, fwVar.f399435e) && oy0.f.a(this.f399436f, fwVar.f399436f) && oy0.f.a(this.f399437g, fwVar.f399437g) && oy0.f.a(this.f399438h, fwVar.f399438h) && oy0.f.a(Integer.valueOf(this.f399439i), Integer.valueOf(fwVar.f399439i)) && oy0.f.a(this.f399440m, fwVar.f399440m) && oy0.f.a(Integer.valueOf(this.f399441n), Integer.valueOf(fwVar.f399441n)) && oy0.f.a(this.f399442o, fwVar.f399442o) && oy0.f.a(this.f399443p, fwVar.f399443p) && oy0.f.a(this.f399444q, fwVar.f399444q) && oy0.f.a(this.f399445r, fwVar.f399445r) && oy0.f.a(this.f399446s, fwVar.f399446s) && oy0.f.a(this.f399447t, fwVar.f399447t);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f399434d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f399435e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f399436f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f399437g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f399438h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            aVar.e(6, this.f399439i);
            String str6 = this.f399440m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            aVar.e(8, this.f399441n);
            String str7 = this.f399442o;
            if (str7 != null) {
                aVar.j(9, str7);
            }
            String str8 = this.f399443p;
            if (str8 != null) {
                aVar.j(10, str8);
            }
            String str9 = this.f399444q;
            if (str9 != null) {
                aVar.j(11, str9);
            }
            String str10 = this.f399445r;
            if (str10 != null) {
                aVar.j(17, str10);
            }
            String str11 = this.f399446s;
            if (str11 != null) {
                aVar.j(19, str11);
            }
            String str12 = this.f399447t;
            if (str12 != null) {
                aVar.j(20, str12);
            }
            return 0;
        }
        if (i16 == 1) {
            String str13 = this.f399434d;
            int iJ = str13 != null ? gl5.a.j(1, str13) + 0 : 0;
            String str14 = this.f399435e;
            if (str14 != null) {
                iJ += gl5.a.j(2, str14);
            }
            String str15 = this.f399436f;
            if (str15 != null) {
                iJ += gl5.a.j(3, str15);
            }
            String str16 = this.f399437g;
            if (str16 != null) {
                iJ += gl5.a.j(4, str16);
            }
            String str17 = this.f399438h;
            if (str17 != null) {
                iJ += gl5.a.j(5, str17);
            }
            int iE = iJ + gl5.a.e(6, this.f399439i);
            String str18 = this.f399440m;
            if (str18 != null) {
                iE += gl5.a.j(7, str18);
            }
            int iE2 = iE + gl5.a.e(8, this.f399441n);
            String str19 = this.f399442o;
            if (str19 != null) {
                iE2 += gl5.a.j(9, str19);
            }
            String str20 = this.f399443p;
            if (str20 != null) {
                iE2 += gl5.a.j(10, str20);
            }
            String str21 = this.f399444q;
            if (str21 != null) {
                iE2 += gl5.a.j(11, str21);
            }
            String str22 = this.f399445r;
            if (str22 != null) {
                iE2 += gl5.a.j(17, str22);
            }
            String str23 = this.f399446s;
            if (str23 != null) {
                iE2 += gl5.a.j(19, str23);
            }
            String str24 = this.f399447t;
            return str24 != null ? iE2 + gl5.a.j(20, str24) : iE2;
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
        fw fwVar = (fw) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 17) {
            fwVar.f399445r = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 19) {
            fwVar.f399446s = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 20) {
            fwVar.f399447t = aVar3.k(iIntValue);
            return 0;
        }
        switch (iIntValue) {
            case 1:
                fwVar.f399434d = aVar3.k(iIntValue);
                return 0;
            case 2:
                fwVar.f399435e = aVar3.k(iIntValue);
                return 0;
            case 3:
                fwVar.f399436f = aVar3.k(iIntValue);
                return 0;
            case 4:
                fwVar.f399437g = aVar3.k(iIntValue);
                return 0;
            case 5:
                fwVar.f399438h = aVar3.k(iIntValue);
                return 0;
            case 6:
                fwVar.f399439i = aVar3.g(iIntValue);
                return 0;
            case 7:
                fwVar.f399440m = aVar3.k(iIntValue);
                return 0;
            case 8:
                fwVar.f399441n = aVar3.g(iIntValue);
                return 0;
            case 9:
                fwVar.f399442o = aVar3.k(iIntValue);
                return 0;
            case 10:
                fwVar.f399443p = aVar3.k(iIntValue);
                return 0;
            case 11:
                fwVar.f399444q = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f399434d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "UserName", str, false);
            eVar.d(jSONObject, "NickName", this.f399435e, false);
            eVar.d(jSONObject, "DisplayName", this.f399436f, false);
            eVar.d(jSONObject, "BigHeadImgUrl", this.f399437g, false);
            eVar.d(jSONObject, "SmallHeadImgUrl", this.f399438h, false);
            eVar.d(jSONObject, "ChatroomMemberFlag", Integer.valueOf(this.f399439i), false);
            eVar.d(jSONObject, "InviterUserName", this.f399440m, false);
            eVar.d(jSONObject, "Status", Integer.valueOf(this.f399441n), false);
            eVar.d(jSONObject, "TextStatus", this.f399442o, false);
            eVar.d(jSONObject, "AssociateOpenIMAppId", this.f399443p, false);
            eVar.d(jSONObject, "AssociateOpenIMDescId", this.f399444q, false);
            eVar.d(jSONObject, "TextStatusID", this.f399445r, false);
            eVar.d(jSONObject, "TextStatusExtInfo", this.f399446s, false);
            eVar.d(jSONObject, "AddChatRoomSceneNewXML", this.f399447t, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
