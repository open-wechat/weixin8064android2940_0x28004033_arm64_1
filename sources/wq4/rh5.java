package wq4;

import org.json.JSONObject;

/* loaded from: classes2.dex */
public class rh5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f409056d;

    /* renamed from: e, reason: collision with root package name */
    public String f409057e;

    /* renamed from: f, reason: collision with root package name */
    public String f409058f;

    /* renamed from: g, reason: collision with root package name */
    public int f409059g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rh5)) {
            return false;
        }
        rh5 rh5Var = (rh5) fVar;
        return oy0.f.a(this.f409056d, rh5Var.f409056d) && oy0.f.a(this.f409057e, rh5Var.f409057e) && oy0.f.a(this.f409058f, rh5Var.f409058f) && oy0.f.a(Integer.valueOf(this.f409059g), Integer.valueOf(rh5Var.f409059g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f409056d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f409057e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f409058f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f409059g);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f409056d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f409057e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f409058f;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            return iJ + gl5.a.e(4, this.f409059g);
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
        rh5 rh5Var = (rh5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            rh5Var.f409056d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            rh5Var.f409057e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            rh5Var.f409058f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        rh5Var.f409059g = aVar3.g(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f409056d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Name", str, false);
            eVar.d(jSONObject, "Uuid", this.f409057e, false);
            eVar.d(jSONObject, "DeviceType", this.f409058f, false);
            eVar.d(jSONObject, "CreateTime", Integer.valueOf(this.f409059g), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
