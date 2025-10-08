package wq4;

import org.json.JSONObject;

/* loaded from: classes7.dex */
public class cl5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f396542d;

    /* renamed from: e */
    public String f396543e;

    /* renamed from: f */
    public String f396544f;

    /* renamed from: g */
    public String f396545g;

    /* renamed from: h */
    public String f396546h;

    /* renamed from: i */
    public String f396547i;

    /* renamed from: m */
    public String f396548m;

    /* renamed from: n */
    public int f396549n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cl5)) {
            return false;
        }
        cl5 cl5Var = (cl5) fVar;
        return oy0.f.a(this.f396542d, cl5Var.f396542d) && oy0.f.a(this.f396543e, cl5Var.f396543e) && oy0.f.a(this.f396544f, cl5Var.f396544f) && oy0.f.a(this.f396545g, cl5Var.f396545g) && oy0.f.a(this.f396546h, cl5Var.f396546h) && oy0.f.a(this.f396547i, cl5Var.f396547i) && oy0.f.a(this.f396548m, cl5Var.f396548m) && oy0.f.a(Integer.valueOf(this.f396549n), Integer.valueOf(cl5Var.f396549n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f396542d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f396543e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f396544f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f396545g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f396546h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f396547i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            String str7 = this.f396548m;
            if (str7 != null) {
                aVar.j(7, str7);
            }
            aVar.e(8, this.f396549n);
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f396542d;
            int iJ = str8 != null ? 0 + gl5.a.j(1, str8) : 0;
            String str9 = this.f396543e;
            if (str9 != null) {
                iJ += gl5.a.j(2, str9);
            }
            String str10 = this.f396544f;
            if (str10 != null) {
                iJ += gl5.a.j(3, str10);
            }
            String str11 = this.f396545g;
            if (str11 != null) {
                iJ += gl5.a.j(4, str11);
            }
            String str12 = this.f396546h;
            if (str12 != null) {
                iJ += gl5.a.j(5, str12);
            }
            String str13 = this.f396547i;
            if (str13 != null) {
                iJ += gl5.a.j(6, str13);
            }
            String str14 = this.f396548m;
            if (str14 != null) {
                iJ += gl5.a.j(7, str14);
            }
            return iJ + gl5.a.e(8, this.f396549n);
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
        cl5 cl5Var = (cl5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                cl5Var.f396542d = aVar3.k(iIntValue);
                return 0;
            case 2:
                cl5Var.f396543e = aVar3.k(iIntValue);
                return 0;
            case 3:
                cl5Var.f396544f = aVar3.k(iIntValue);
                return 0;
            case 4:
                cl5Var.f396545g = aVar3.k(iIntValue);
                return 0;
            case 5:
                cl5Var.f396546h = aVar3.k(iIntValue);
                return 0;
            case 6:
                cl5Var.f396547i = aVar3.k(iIntValue);
                return 0;
            case 7:
                cl5Var.f396548m = aVar3.k(iIntValue);
                return 0;
            case 8:
                cl5Var.f396549n = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f396542d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Title", str, false);
            eVar.d(jSONObject, "Desc", this.f396543e, false);
            eVar.d(jSONObject, "ThumbUrl", this.f396544f, false);
            eVar.d(jSONObject, "AppID", this.f396545g, false);
            eVar.d(jSONObject, "UserName", this.f396546h, false);
            eVar.d(jSONObject, "Path", this.f396547i, false);
            eVar.d(jSONObject, "WeappIconUrl", this.f396548m, false);
            eVar.d(jSONObject, "Version", Integer.valueOf(this.f396549n), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
