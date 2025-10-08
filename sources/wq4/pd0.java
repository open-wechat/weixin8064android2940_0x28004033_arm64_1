package wq4;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public class pd0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f407291d;

    /* renamed from: e, reason: collision with root package name */
    public String f407292e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f407293f;

    /* renamed from: g, reason: collision with root package name */
    public String f407294g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pd0)) {
            return false;
        }
        pd0 pd0Var = (pd0) fVar;
        return oy0.f.a(Integer.valueOf(this.f407291d), Integer.valueOf(pd0Var.f407291d)) && oy0.f.a(this.f407292e, pd0Var.f407292e) && oy0.f.a(Boolean.valueOf(this.f407293f), Boolean.valueOf(pd0Var.f407293f)) && oy0.f.a(this.f407294g, pd0Var.f407294g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f407291d);
            String str = this.f407292e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.a(3, this.f407293f);
            String str2 = this.f407294g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f407291d) + 0;
            String str3 = this.f407292e;
            if (str3 != null) {
                iE += gl5.a.j(2, str3);
            }
            int iA = iE + gl5.a.a(3, this.f407293f);
            String str4 = this.f407294g;
            return str4 != null ? iA + gl5.a.j(4, str4) : iA;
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
        pd0 pd0Var = (pd0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            pd0Var.f407291d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            pd0Var.f407292e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            pd0Var.f407293f = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        pd0Var.f407294g = aVar3.k(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f407291d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "live_status", numValueOf, false);
            eVar.d(jSONObject, "description", this.f407292e, false);
            eVar.d(jSONObject, "is_violation", Boolean.valueOf(this.f407293f), false);
            eVar.d(jSONObject, "export_id", this.f407294g, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
