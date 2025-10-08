package wq4;

import org.json.JSONObject;

/* loaded from: classes7.dex */
public class q30 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f407969d;

    /* renamed from: e, reason: collision with root package name */
    public String f407970e;

    /* renamed from: f, reason: collision with root package name */
    public String f407971f;

    /* renamed from: g, reason: collision with root package name */
    public String f407972g;

    /* renamed from: h, reason: collision with root package name */
    public int f407973h;

    /* renamed from: i, reason: collision with root package name */
    public int f407974i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q30)) {
            return false;
        }
        q30 q30Var = (q30) fVar;
        return oy0.f.a(this.f407969d, q30Var.f407969d) && oy0.f.a(this.f407970e, q30Var.f407970e) && oy0.f.a(this.f407971f, q30Var.f407971f) && oy0.f.a(this.f407972g, q30Var.f407972g) && oy0.f.a(Integer.valueOf(this.f407973h), Integer.valueOf(q30Var.f407973h)) && oy0.f.a(Integer.valueOf(this.f407974i), Integer.valueOf(q30Var.f407974i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f407969d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f407970e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f407971f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f407972g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.e(5, this.f407973h);
            aVar.e(6, this.f407974i);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f407969d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f407970e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f407971f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f407972g;
            if (str8 != null) {
                iJ += gl5.a.j(4, str8);
            }
            return iJ + gl5.a.e(5, this.f407973h) + gl5.a.e(6, this.f407974i);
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
        q30 q30Var = (q30) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                q30Var.f407969d = aVar3.k(iIntValue);
                return 0;
            case 2:
                q30Var.f407970e = aVar3.k(iIntValue);
                return 0;
            case 3:
                q30Var.f407971f = aVar3.k(iIntValue);
                return 0;
            case 4:
                q30Var.f407972g = aVar3.k(iIntValue);
                return 0;
            case 5:
                q30Var.f407973h = aVar3.g(iIntValue);
                return 0;
            case 6:
                q30Var.f407974i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public JSONObject toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f407969d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Url", str, false);
            eVar.d(jSONObject, "AESKey", this.f407970e, false);
            eVar.d(jSONObject, "MD5", this.f407971f, false);
            eVar.d(jSONObject, "FileId", this.f407972g, false);
            eVar.d(jSONObject, "MidSize", Integer.valueOf(this.f407973h), false);
            eVar.d(jSONObject, "ThumbSize", Integer.valueOf(this.f407974i), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
