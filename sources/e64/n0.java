package e64;

import org.json.JSONObject;

/* loaded from: classes9.dex */
public class n0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f219243d;

    /* renamed from: e, reason: collision with root package name */
    public String f219244e;

    /* renamed from: f, reason: collision with root package name */
    public String f219245f;

    /* renamed from: g, reason: collision with root package name */
    public long f219246g;

    /* renamed from: h, reason: collision with root package name */
    public String f219247h;

    /* renamed from: i, reason: collision with root package name */
    public int f219248i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) fVar;
        return oy0.f.a(Integer.valueOf(this.f219243d), Integer.valueOf(n0Var.f219243d)) && oy0.f.a(this.f219244e, n0Var.f219244e) && oy0.f.a(this.f219245f, n0Var.f219245f) && oy0.f.a(Long.valueOf(this.f219246g), Long.valueOf(n0Var.f219246g)) && oy0.f.a(this.f219247h, n0Var.f219247h) && oy0.f.a(Integer.valueOf(this.f219248i), Integer.valueOf(n0Var.f219248i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f219243d);
            String str = this.f219244e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f219245f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.h(4, this.f219246g);
            String str3 = this.f219247h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f219248i);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f219243d) + 0;
            String str4 = this.f219244e;
            if (str4 != null) {
                iE += gl5.a.j(2, str4);
            }
            String str5 = this.f219245f;
            if (str5 != null) {
                iE += gl5.a.j(3, str5);
            }
            int iH = iE + gl5.a.h(4, this.f219246g);
            String str6 = this.f219247h;
            if (str6 != null) {
                iH += gl5.a.j(5, str6);
            }
            return iH + gl5.a.e(6, this.f219248i);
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
        n0 n0Var = (n0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                n0Var.f219243d = aVar3.g(iIntValue);
                return 0;
            case 2:
                n0Var.f219244e = aVar3.k(iIntValue);
                return 0;
            case 3:
                n0Var.f219245f = aVar3.k(iIntValue);
                return 0;
            case 4:
                n0Var.f219246g = aVar3.i(iIntValue);
                return 0;
            case 5:
                n0Var.f219247h = aVar3.k(iIntValue);
                return 0;
            case 6:
                n0Var.f219248i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f219243d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "action", numValueOf, false);
            eVar.d(jSONObject, "tag", this.f219244e, false);
            eVar.d(jSONObject, "source_id", this.f219245f, false);
            eVar.d(jSONObject, "card_key", Long.valueOf(this.f219246g), false);
            eVar.d(jSONObject, "status_id", this.f219247h, false);
            eVar.d(jSONObject, "modify_count", Integer.valueOf(this.f219248i), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
