package wq4;

import org.json.JSONObject;

/* loaded from: classes9.dex */
public class xk5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f414430d;

    /* renamed from: e */
    public String f414431e;

    /* renamed from: f */
    public String f414432f;

    /* renamed from: g */
    public int f414433g;

    /* renamed from: h */
    public int f414434h;

    /* renamed from: i */
    public String f414435i;

    /* renamed from: m */
    public com.tencent.mm.protobuf.g f414436m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xk5)) {
            return false;
        }
        xk5 xk5Var = (xk5) fVar;
        return oy0.f.a(this.f414430d, xk5Var.f414430d) && oy0.f.a(this.f414431e, xk5Var.f414431e) && oy0.f.a(this.f414432f, xk5Var.f414432f) && oy0.f.a(Integer.valueOf(this.f414433g), Integer.valueOf(xk5Var.f414433g)) && oy0.f.a(Integer.valueOf(this.f414434h), Integer.valueOf(xk5Var.f414434h)) && oy0.f.a(this.f414435i, xk5Var.f414435i) && oy0.f.a(this.f414436m, xk5Var.f414436m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f414430d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f414431e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f414432f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f414433g);
            aVar.e(5, this.f414434h);
            String str4 = this.f414435i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            com.tencent.mm.protobuf.g gVar = this.f414436m;
            if (gVar != null) {
                aVar.b(7, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f414430d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f414431e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f414432f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            int iE = iJ + gl5.a.e(4, this.f414433g) + gl5.a.e(5, this.f414434h);
            String str8 = this.f414435i;
            if (str8 != null) {
                iE += gl5.a.j(6, str8);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f414436m;
            return gVar2 != null ? iE + gl5.a.b(7, gVar2) : iE;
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
        xk5 xk5Var = (xk5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                xk5Var.f414430d = aVar3.k(iIntValue);
                return 0;
            case 2:
                xk5Var.f414431e = aVar3.k(iIntValue);
                return 0;
            case 3:
                xk5Var.f414432f = aVar3.k(iIntValue);
                return 0;
            case 4:
                xk5Var.f414433g = aVar3.g(iIntValue);
                return 0;
            case 5:
                xk5Var.f414434h = aVar3.g(iIntValue);
                return 0;
            case 6:
                xk5Var.f414435i = aVar3.k(iIntValue);
                return 0;
            case 7:
                xk5Var.f414436m = aVar3.d(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f414430d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "SessionId", str, false);
            eVar.d(jSONObject, "SearchId", this.f414431e, false);
            eVar.d(jSONObject, "RequestId", this.f414432f, false);
            eVar.d(jSONObject, "BusinessType", Integer.valueOf(this.f414433g), false);
            eVar.d(jSONObject, "SubType", Integer.valueOf(this.f414434h), false);
            eVar.d(jSONObject, "DocID", this.f414435i, false);
            eVar.d(jSONObject, "ExtendInfo", this.f414436m, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
