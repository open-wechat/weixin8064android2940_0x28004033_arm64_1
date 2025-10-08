package wq4;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public class x46 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f414009d;

    /* renamed from: e */
    public String f414010e;

    /* renamed from: f */
    public com.tencent.mm.protobuf.g f414011f;

    /* renamed from: g */
    public String f414012g;

    /* renamed from: h */
    public int f414013h;

    /* renamed from: i */
    public com.tencent.mm.protobuf.g f414014i;

    /* renamed from: m */
    public String f414015m;

    /* renamed from: n */
    public String f414016n;

    /* renamed from: o */
    public String f414017o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x46)) {
            return false;
        }
        x46 x46Var = (x46) fVar;
        return oy0.f.a(this.f414009d, x46Var.f414009d) && oy0.f.a(this.f414010e, x46Var.f414010e) && oy0.f.a(this.f414011f, x46Var.f414011f) && oy0.f.a(this.f414012g, x46Var.f414012g) && oy0.f.a(Integer.valueOf(this.f414013h), Integer.valueOf(x46Var.f414013h)) && oy0.f.a(this.f414014i, x46Var.f414014i) && oy0.f.a(this.f414015m, x46Var.f414015m) && oy0.f.a(this.f414016n, x46Var.f414016n) && oy0.f.a(this.f414017o, x46Var.f414017o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f414009d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f414010e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            com.tencent.mm.protobuf.g gVar = this.f414011f;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            String str3 = this.f414012g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f414013h);
            com.tencent.mm.protobuf.g gVar2 = this.f414014i;
            if (gVar2 != null) {
                aVar.b(6, gVar2);
            }
            String str4 = this.f414015m;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            String str5 = this.f414016n;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            String str6 = this.f414017o;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f414009d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f414010e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f414011f;
            if (gVar3 != null) {
                iJ += gl5.a.b(3, gVar3);
            }
            String str9 = this.f414012g;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            int iE = iJ + gl5.a.e(5, this.f414013h);
            com.tencent.mm.protobuf.g gVar4 = this.f414014i;
            if (gVar4 != null) {
                iE += gl5.a.b(6, gVar4);
            }
            String str10 = this.f414015m;
            if (str10 != null) {
                iE += gl5.a.j(7, str10);
            }
            String str11 = this.f414016n;
            if (str11 != null) {
                iE += gl5.a.j(8, str11);
            }
            String str12 = this.f414017o;
            return str12 != null ? iE + gl5.a.j(9, str12) : iE;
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
        x46 x46Var = (x46) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                x46Var.f414009d = aVar3.k(iIntValue);
                return 0;
            case 2:
                x46Var.f414010e = aVar3.k(iIntValue);
                return 0;
            case 3:
                x46Var.f414011f = aVar3.d(iIntValue);
                return 0;
            case 4:
                x46Var.f414012g = aVar3.k(iIntValue);
                return 0;
            case 5:
                x46Var.f414013h = aVar3.g(iIntValue);
                return 0;
            case 6:
                x46Var.f414014i = aVar3.d(iIntValue);
                return 0;
            case 7:
                x46Var.f414015m = aVar3.k(iIntValue);
                return 0;
            case 8:
                x46Var.f414016n = aVar3.k(iIntValue);
                return 0;
            case 9:
                x46Var.f414017o = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f414009d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Word", str, false);
            eVar.d(jSONObject, "DocId", this.f414010e, false);
            eVar.d(jSONObject, "DebugInfo", this.f414011f, false);
            eVar.d(jSONObject, "CacheJsonResult", this.f414012g, false);
            eVar.d(jSONObject, "JumpType", Integer.valueOf(this.f414013h), false);
            eVar.d(jSONObject, "JumpUrl", this.f414014i, false);
            eVar.d(jSONObject, "Label", this.f414015m, false);
            eVar.d(jSONObject, "ExtInfo", this.f414016n, false);
            eVar.d(jSONObject, "wordHighlight", this.f414017o, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
