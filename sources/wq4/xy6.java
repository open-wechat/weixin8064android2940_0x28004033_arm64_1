package wq4;

import org.json.JSONObject;

/* loaded from: classes2.dex */
public class xy6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f414746d;

    /* renamed from: e, reason: collision with root package name */
    public String f414747e;

    /* renamed from: f, reason: collision with root package name */
    public String f414748f;

    /* renamed from: g, reason: collision with root package name */
    public String f414749g;

    /* renamed from: h, reason: collision with root package name */
    public int f414750h;

    /* renamed from: i, reason: collision with root package name */
    public String f414751i;

    /* renamed from: m, reason: collision with root package name */
    public String f414752m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xy6)) {
            return false;
        }
        xy6 xy6Var = (xy6) fVar;
        return oy0.f.a(this.f414746d, xy6Var.f414746d) && oy0.f.a(this.f414747e, xy6Var.f414747e) && oy0.f.a(this.f414748f, xy6Var.f414748f) && oy0.f.a(this.f414749g, xy6Var.f414749g) && oy0.f.a(Integer.valueOf(this.f414750h), Integer.valueOf(xy6Var.f414750h)) && oy0.f.a(this.f414751i, xy6Var.f414751i) && oy0.f.a(this.f414752m, xy6Var.f414752m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f414746d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f414747e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f414748f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f414749g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.e(5, this.f414750h);
            String str5 = this.f414751i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f414752m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f414746d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f414747e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.f414748f;
            if (str9 != null) {
                iJ += gl5.a.j(3, str9);
            }
            String str10 = this.f414749g;
            if (str10 != null) {
                iJ += gl5.a.j(4, str10);
            }
            int iE = iJ + gl5.a.e(5, this.f414750h);
            String str11 = this.f414751i;
            if (str11 != null) {
                iE += gl5.a.j(6, str11);
            }
            String str12 = this.f414752m;
            return str12 != null ? iE + gl5.a.j(7, str12) : iE;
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
        xy6 xy6Var = (xy6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                xy6Var.f414746d = aVar3.k(iIntValue);
                return 0;
            case 2:
                xy6Var.f414747e = aVar3.k(iIntValue);
                return 0;
            case 3:
                xy6Var.f414748f = aVar3.k(iIntValue);
                return 0;
            case 4:
                xy6Var.f414749g = aVar3.k(iIntValue);
                return 0;
            case 5:
                xy6Var.f414750h = aVar3.g(iIntValue);
                return 0;
            case 6:
                xy6Var.f414751i = aVar3.k(iIntValue);
                return 0;
            case 7:
                xy6Var.f414752m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f414746d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "DocId", str, false);
            eVar.d(jSONObject, "UserName", this.f414747e, false);
            eVar.d(jSONObject, "NickName", this.f414748f, false);
            eVar.d(jSONObject, "AppID", this.f414749g, false);
            eVar.d(jSONObject, "AppVersion", Integer.valueOf(this.f414750h), false);
            eVar.d(jSONObject, "BoxInfo", this.f414751i, false);
            eVar.d(jSONObject, "IconUrl", this.f414752m, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
