package e64;

import org.json.JSONObject;

/* loaded from: classes2.dex */
public class b2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f219038d;

    /* renamed from: e, reason: collision with root package name */
    public String f219039e;

    /* renamed from: f, reason: collision with root package name */
    public String f219040f;

    /* renamed from: g, reason: collision with root package name */
    public int f219041g;

    /* renamed from: h, reason: collision with root package name */
    public int f219042h;

    /* renamed from: i, reason: collision with root package name */
    public long f219043i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b2)) {
            return false;
        }
        b2 b2Var = (b2) fVar;
        return oy0.f.a(this.f219038d, b2Var.f219038d) && oy0.f.a(this.f219039e, b2Var.f219039e) && oy0.f.a(this.f219040f, b2Var.f219040f) && oy0.f.a(Integer.valueOf(this.f219041g), Integer.valueOf(b2Var.f219041g)) && oy0.f.a(Integer.valueOf(this.f219042h), Integer.valueOf(b2Var.f219042h)) && oy0.f.a(Long.valueOf(this.f219043i), Long.valueOf(b2Var.f219043i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f219038d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f219039e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f219040f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f219041g);
            aVar.e(5, this.f219042h);
            aVar.h(6, this.f219043i);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f219038d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f219039e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f219040f;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            return iJ + gl5.a.e(4, this.f219041g) + gl5.a.e(5, this.f219042h) + gl5.a.h(6, this.f219043i);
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
        b2 b2Var = (b2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                b2Var.f219038d = aVar3.k(iIntValue);
                return 0;
            case 2:
                b2Var.f219039e = aVar3.k(iIntValue);
                return 0;
            case 3:
                b2Var.f219040f = aVar3.k(iIntValue);
                return 0;
            case 4:
                b2Var.f219041g = aVar3.g(iIntValue);
                return 0;
            case 5:
                b2Var.f219042h = aVar3.g(iIntValue);
                return 0;
            case 6:
                b2Var.f219043i = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f219038d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "nickname", str, false);
            eVar.d(jSONObject, "head_img_url", this.f219039e, false);
            eVar.d(jSONObject, "hash_username", this.f219040f, false);
            eVar.d(jSONObject, "type", Integer.valueOf(this.f219041g), false);
            eVar.d(jSONObject, "create_time", Integer.valueOf(this.f219042h), false);
            eVar.d(jSONObject, "like_id", Long.valueOf(this.f219043i), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
