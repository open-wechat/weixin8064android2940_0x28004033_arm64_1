package wq4;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public class j70 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f402141d;

    /* renamed from: e, reason: collision with root package name */
    public String f402142e;

    /* renamed from: f, reason: collision with root package name */
    public String f402143f;

    /* renamed from: g, reason: collision with root package name */
    public String f402144g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j70)) {
            return false;
        }
        j70 j70Var = (j70) fVar;
        return oy0.f.a(Integer.valueOf(this.f402141d), Integer.valueOf(j70Var.f402141d)) && oy0.f.a(this.f402142e, j70Var.f402142e) && oy0.f.a(this.f402143f, j70Var.f402143f) && oy0.f.a(this.f402144g, j70Var.f402144g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f402141d);
            String str = this.f402142e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f402143f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f402144g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f402141d) + 0;
            String str4 = this.f402142e;
            if (str4 != null) {
                iE += gl5.a.j(2, str4);
            }
            String str5 = this.f402143f;
            if (str5 != null) {
                iE += gl5.a.j(3, str5);
            }
            String str6 = this.f402144g;
            return str6 != null ? iE + gl5.a.j(4, str6) : iE;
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
        j70 j70Var = (j70) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            j70Var.f402141d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            j70Var.f402142e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            j70Var.f402143f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        j70Var.f402144g = aVar3.k(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f402141d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "BrandFlag", numValueOf, false);
            eVar.d(jSONObject, "ExternalInfo", this.f402142e, false);
            eVar.d(jSONObject, "BrandInfo", this.f402143f, false);
            eVar.d(jSONObject, "BrandIconURL", this.f402144g, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
