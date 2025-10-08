package wq4;

import org.json.JSONObject;

/* loaded from: classes7.dex */
public class hp3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f400946d;

    /* renamed from: e, reason: collision with root package name */
    public String f400947e;

    /* renamed from: f, reason: collision with root package name */
    public String f400948f;

    /* renamed from: g, reason: collision with root package name */
    public String f400949g;

    /* renamed from: h, reason: collision with root package name */
    public String f400950h;

    /* renamed from: i, reason: collision with root package name */
    public String f400951i;

    /* renamed from: m, reason: collision with root package name */
    public int f400952m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hp3)) {
            return false;
        }
        hp3 hp3Var = (hp3) fVar;
        return oy0.f.a(this.f400946d, hp3Var.f400946d) && oy0.f.a(this.f400947e, hp3Var.f400947e) && oy0.f.a(this.f400948f, hp3Var.f400948f) && oy0.f.a(this.f400949g, hp3Var.f400949g) && oy0.f.a(this.f400950h, hp3Var.f400950h) && oy0.f.a(this.f400951i, hp3Var.f400951i) && oy0.f.a(Integer.valueOf(this.f400952m), Integer.valueOf(hp3Var.f400952m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f400946d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f400947e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f400948f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f400949g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f400950h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f400951i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            aVar.e(7, this.f400952m);
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f400946d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f400947e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.f400948f;
            if (str9 != null) {
                iJ += gl5.a.j(3, str9);
            }
            String str10 = this.f400949g;
            if (str10 != null) {
                iJ += gl5.a.j(4, str10);
            }
            String str11 = this.f400950h;
            if (str11 != null) {
                iJ += gl5.a.j(5, str11);
            }
            String str12 = this.f400951i;
            if (str12 != null) {
                iJ += gl5.a.j(6, str12);
            }
            return iJ + gl5.a.e(7, this.f400952m);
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
        hp3 hp3Var = (hp3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                hp3Var.f400946d = aVar3.k(iIntValue);
                return 0;
            case 2:
                hp3Var.f400947e = aVar3.k(iIntValue);
                return 0;
            case 3:
                hp3Var.f400948f = aVar3.k(iIntValue);
                return 0;
            case 4:
                hp3Var.f400949g = aVar3.k(iIntValue);
                return 0;
            case 5:
                hp3Var.f400950h = aVar3.k(iIntValue);
                return 0;
            case 6:
                hp3Var.f400951i = aVar3.k(iIntValue);
                return 0;
            case 7:
                hp3Var.f400952m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f400946d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "AppId", str, false);
            eVar.d(jSONObject, "Nickname", this.f400947e, false);
            eVar.d(jSONObject, "IconUrl", this.f400948f, false);
            eVar.d(jSONObject, "EnterPath", this.f400949g, false);
            eVar.d(jSONObject, "ForwardSceneNote", this.f400950h, false);
            eVar.d(jSONObject, "ShowSourceView", this.f400951i, false);
            eVar.d(jSONObject, "VersionType", Integer.valueOf(this.f400952m), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
