package wq4;

import org.json.JSONObject;

/* loaded from: classes9.dex */
public class s66 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f409645d;

    /* renamed from: e, reason: collision with root package name */
    public String f409646e;

    /* renamed from: f, reason: collision with root package name */
    public int f409647f;

    /* renamed from: g, reason: collision with root package name */
    public int f409648g;

    /* renamed from: h, reason: collision with root package name */
    public String f409649h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s66)) {
            return false;
        }
        s66 s66Var = (s66) fVar;
        return oy0.f.a(this.f409645d, s66Var.f409645d) && oy0.f.a(this.f409646e, s66Var.f409646e) && oy0.f.a(Integer.valueOf(this.f409647f), Integer.valueOf(s66Var.f409647f)) && oy0.f.a(Integer.valueOf(this.f409648g), Integer.valueOf(s66Var.f409648g)) && oy0.f.a(this.f409649h, s66Var.f409649h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f409645d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f409646e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f409647f);
            aVar.e(4, this.f409648g);
            String str3 = this.f409649h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f409645d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f409646e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            int iE = iJ + gl5.a.e(3, this.f409647f) + gl5.a.e(4, this.f409648g);
            String str6 = this.f409649h;
            return str6 != null ? iE + gl5.a.j(5, str6) : iE;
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
        s66 s66Var = (s66) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            s66Var.f409645d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            s66Var.f409646e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            s66Var.f409647f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            s66Var.f409648g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        s66Var.f409649h = aVar3.k(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f409645d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "PublishUsername", str, false);
            eVar.d(jSONObject, "CommentUserName", this.f409646e, false);
            eVar.d(jSONObject, "Source", Integer.valueOf(this.f409647f), false);
            eVar.d(jSONObject, "ContentType", Integer.valueOf(this.f409648g), false);
            eVar.d(jSONObject, "ContentID", this.f409649h, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
