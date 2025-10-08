package wq4;

import org.json.JSONObject;

/* loaded from: classes12.dex */
public class fe5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f399008d;

    /* renamed from: e */
    public String f399009e;

    /* renamed from: f */
    public String f399010f;

    /* renamed from: g */
    public String f399011g;

    /* renamed from: h */
    public String f399012h;

    /* renamed from: i */
    public String f399013i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fe5)) {
            return false;
        }
        fe5 fe5Var = (fe5) fVar;
        return oy0.f.a(Integer.valueOf(this.f399008d), Integer.valueOf(fe5Var.f399008d)) && oy0.f.a(this.f399009e, fe5Var.f399009e) && oy0.f.a(this.f399010f, fe5Var.f399010f) && oy0.f.a(this.f399011g, fe5Var.f399011g) && oy0.f.a(this.f399012h, fe5Var.f399012h) && oy0.f.a(this.f399013i, fe5Var.f399013i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f399008d);
            String str = this.f399009e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f399010f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f399011g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f399012h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f399013i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f399008d) + 0;
            String str6 = this.f399009e;
            if (str6 != null) {
                iE += gl5.a.j(2, str6);
            }
            String str7 = this.f399010f;
            if (str7 != null) {
                iE += gl5.a.j(3, str7);
            }
            String str8 = this.f399011g;
            if (str8 != null) {
                iE += gl5.a.j(4, str8);
            }
            String str9 = this.f399012h;
            if (str9 != null) {
                iE += gl5.a.j(5, str9);
            }
            String str10 = this.f399013i;
            return str10 != null ? iE + gl5.a.j(6, str10) : iE;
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
        fe5 fe5Var = (fe5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                fe5Var.f399008d = aVar3.g(iIntValue);
                return 0;
            case 2:
                fe5Var.f399009e = aVar3.k(iIntValue);
                return 0;
            case 3:
                fe5Var.f399010f = aVar3.k(iIntValue);
                return 0;
            case 4:
                fe5Var.f399011g = aVar3.k(iIntValue);
                return 0;
            case 5:
                fe5Var.f399012h = aVar3.k(iIntValue);
                return 0;
            case 6:
                fe5Var.f399013i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f399008d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "item_type", numValueOf, false);
            eVar.d(jSONObject, oa.b.ITEM_ID, this.f399009e, false);
            eVar.d(jSONObject, "curr_page_json", this.f399010f, false);
            eVar.d(jSONObject, "source_page_json", this.f399011g, false);
            eVar.d(jSONObject, "ref_page_json", this.f399012h, false);
            eVar.d(jSONObject, "sdk_session_id", this.f399013i, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
