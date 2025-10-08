package wq4;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public class h10 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f400452d;

    /* renamed from: e, reason: collision with root package name */
    public String f400453e;

    /* renamed from: f, reason: collision with root package name */
    public int f400454f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h10)) {
            return false;
        }
        h10 h10Var = (h10) fVar;
        return oy0.f.a(Boolean.valueOf(this.f400452d), Boolean.valueOf(h10Var.f400452d)) && oy0.f.a(this.f400453e, h10Var.f400453e) && oy0.f.a(Integer.valueOf(this.f400454f), Integer.valueOf(h10Var.f400454f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f400452d);
            String str = this.f400453e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f400454f);
            return 0;
        }
        if (i16 == 1) {
            int iA = gl5.a.a(1, this.f400452d) + 0;
            String str2 = this.f400453e;
            if (str2 != null) {
                iA += gl5.a.j(2, str2);
            }
            return iA + gl5.a.e(3, this.f400454f);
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
        h10 h10Var = (h10) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            h10Var.f400452d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            h10Var.f400453e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        h10Var.f400454f = aVar3.g(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Boolean boolValueOf = Boolean.valueOf(this.f400452d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "SugStickBottom", boolValueOf, false);
            eVar.d(jSONObject, "SugBlockTitle", this.f400453e, false);
            eVar.d(jSONObject, "RecommendNum", Integer.valueOf(this.f400454f), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
