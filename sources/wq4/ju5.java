package wq4;

import org.json.JSONObject;

/* loaded from: classes7.dex */
public class ju5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f402700d;

    /* renamed from: e, reason: collision with root package name */
    public int f402701e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ju5)) {
            return false;
        }
        ju5 ju5Var = (ju5) fVar;
        return oy0.f.a(Integer.valueOf(this.f402700d), Integer.valueOf(ju5Var.f402700d)) && oy0.f.a(Integer.valueOf(this.f402701e), Integer.valueOf(ju5Var.f402701e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f402700d);
            aVar.e(2, this.f402701e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f402700d) + 0 + gl5.a.e(2, this.f402701e);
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
        ju5 ju5Var = (ju5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ju5Var.f402700d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        ju5Var.f402701e = aVar3.g(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f402700d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "checkCount", numValueOf, false);
            eVar.d(jSONObject, "isFinalCheck", Integer.valueOf(this.f402701e), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
