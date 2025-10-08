package wq4;

import org.json.JSONObject;

/* loaded from: classes2.dex */
public class lt4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f404389d;

    /* renamed from: e, reason: collision with root package name */
    public String f404390e;

    /* renamed from: f, reason: collision with root package name */
    public String f404391f;

    /* renamed from: g, reason: collision with root package name */
    public String f404392g;

    /* renamed from: h, reason: collision with root package name */
    public int f404393h;

    /* renamed from: i, reason: collision with root package name */
    public String f404394i;

    /* renamed from: m, reason: collision with root package name */
    public String f404395m;

    /* renamed from: n, reason: collision with root package name */
    public String f404396n;

    /* renamed from: o, reason: collision with root package name */
    public String f404397o;

    /* renamed from: p, reason: collision with root package name */
    public String f404398p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lt4)) {
            return false;
        }
        lt4 lt4Var = (lt4) fVar;
        return oy0.f.a(Integer.valueOf(this.f404389d), Integer.valueOf(lt4Var.f404389d)) && oy0.f.a(this.f404390e, lt4Var.f404390e) && oy0.f.a(this.f404391f, lt4Var.f404391f) && oy0.f.a(this.f404392g, lt4Var.f404392g) && oy0.f.a(Integer.valueOf(this.f404393h), Integer.valueOf(lt4Var.f404393h)) && oy0.f.a(this.f404394i, lt4Var.f404394i) && oy0.f.a(this.f404395m, lt4Var.f404395m) && oy0.f.a(this.f404396n, lt4Var.f404396n) && oy0.f.a(this.f404397o, lt4Var.f404397o) && oy0.f.a(this.f404398p, lt4Var.f404398p);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f404389d);
            String str = this.f404390e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f404391f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f404392g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f404393h);
            String str4 = this.f404394i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f404395m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            String str6 = this.f404396n;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            String str7 = this.f404397o;
            if (str7 != null) {
                aVar.j(100, str7);
            }
            String str8 = this.f404398p;
            if (str8 != null) {
                aVar.j(101, str8);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f404389d) + 0;
            String str9 = this.f404390e;
            if (str9 != null) {
                iE += gl5.a.j(2, str9);
            }
            String str10 = this.f404391f;
            if (str10 != null) {
                iE += gl5.a.j(3, str10);
            }
            String str11 = this.f404392g;
            if (str11 != null) {
                iE += gl5.a.j(4, str11);
            }
            int iE2 = iE + gl5.a.e(5, this.f404393h);
            String str12 = this.f404394i;
            if (str12 != null) {
                iE2 += gl5.a.j(6, str12);
            }
            String str13 = this.f404395m;
            if (str13 != null) {
                iE2 += gl5.a.j(7, str13);
            }
            String str14 = this.f404396n;
            if (str14 != null) {
                iE2 += gl5.a.j(8, str14);
            }
            String str15 = this.f404397o;
            if (str15 != null) {
                iE2 += gl5.a.j(100, str15);
            }
            String str16 = this.f404398p;
            return str16 != null ? iE2 + gl5.a.j(101, str16) : iE2;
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
        lt4 lt4Var = (lt4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 100) {
            lt4Var.f404397o = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 101) {
            lt4Var.f404398p = aVar3.k(iIntValue);
            return 0;
        }
        switch (iIntValue) {
            case 1:
                lt4Var.f404389d = aVar3.g(iIntValue);
                return 0;
            case 2:
                lt4Var.f404390e = aVar3.k(iIntValue);
                return 0;
            case 3:
                lt4Var.f404391f = aVar3.k(iIntValue);
                return 0;
            case 4:
                lt4Var.f404392g = aVar3.k(iIntValue);
                return 0;
            case 5:
                lt4Var.f404393h = aVar3.g(iIntValue);
                return 0;
            case 6:
                lt4Var.f404394i = aVar3.k(iIntValue);
                return 0;
            case 7:
                lt4Var.f404395m = aVar3.k(iIntValue);
                return 0;
            case 8:
                lt4Var.f404396n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f404389d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "ActionType", numValueOf, false);
            eVar.d(jSONObject, "JumpUrl", this.f404390e, false);
            eVar.d(jSONObject, "UserName", this.f404391f, false);
            eVar.d(jSONObject, "WeappPath", this.f404392g, false);
            eVar.d(jSONObject, "WeappVersion", Integer.valueOf(this.f404393h), false);
            eVar.d(jSONObject, "SceneNote", this.f404394i, false);
            eVar.d(jSONObject, "CtrlInfo", this.f404395m, false);
            eVar.d(jSONObject, "MusicObjectXmlDesc", this.f404396n, false);
            eVar.d(jSONObject, "query", this.f404397o, false);
            eVar.d(jSONObject, "extParamStr", this.f404398p, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
