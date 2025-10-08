package wq4;

import org.json.JSONObject;

/* loaded from: classes2.dex */
public class mt4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f405141d;

    /* renamed from: e, reason: collision with root package name */
    public String f405142e;

    /* renamed from: f, reason: collision with root package name */
    public String f405143f;

    /* renamed from: g, reason: collision with root package name */
    public String f405144g;

    /* renamed from: h, reason: collision with root package name */
    public String f405145h;

    /* renamed from: i, reason: collision with root package name */
    public int f405146i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mt4)) {
            return false;
        }
        mt4 mt4Var = (mt4) fVar;
        return oy0.f.a(this.f405141d, mt4Var.f405141d) && oy0.f.a(this.f405142e, mt4Var.f405142e) && oy0.f.a(this.f405143f, mt4Var.f405143f) && oy0.f.a(this.f405144g, mt4Var.f405144g) && oy0.f.a(this.f405145h, mt4Var.f405145h) && oy0.f.a(Integer.valueOf(this.f405146i), Integer.valueOf(mt4Var.f405146i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f405141d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f405142e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f405143f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f405144g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f405145h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            aVar.e(6, this.f405146i);
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f405141d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f405142e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f405143f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f405144g;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            String str10 = this.f405145h;
            if (str10 != null) {
                iJ += gl5.a.j(5, str10);
            }
            return iJ + gl5.a.e(6, this.f405146i);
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
        mt4 mt4Var = (mt4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                mt4Var.f405141d = aVar3.k(iIntValue);
                return 0;
            case 2:
                mt4Var.f405142e = aVar3.k(iIntValue);
                return 0;
            case 3:
                mt4Var.f405143f = aVar3.k(iIntValue);
                return 0;
            case 4:
                mt4Var.f405144g = aVar3.k(iIntValue);
                return 0;
            case 5:
                mt4Var.f405145h = aVar3.k(iIntValue);
                return 0;
            case 6:
                mt4Var.f405146i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f405141d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "DocId", str, false);
            eVar.d(jSONObject, "Title", this.f405142e, false);
            eVar.d(jSONObject, "Desc", this.f405143f, false);
            eVar.d(jSONObject, "IconUrl", this.f405144g, false);
            eVar.d(jSONObject, "Source", this.f405145h, false);
            eVar.d(jSONObject, "Duration", Integer.valueOf(this.f405146i), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
