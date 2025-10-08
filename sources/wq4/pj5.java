package wq4;

import org.json.JSONObject;

/* loaded from: classes2.dex */
public class pj5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f407402d;

    /* renamed from: e, reason: collision with root package name */
    public int f407403e;

    /* renamed from: f, reason: collision with root package name */
    public int f407404f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pj5)) {
            return false;
        }
        pj5 pj5Var = (pj5) fVar;
        return oy0.f.a(Integer.valueOf(this.f407402d), Integer.valueOf(pj5Var.f407402d)) && oy0.f.a(Integer.valueOf(this.f407403e), Integer.valueOf(pj5Var.f407403e)) && oy0.f.a(Integer.valueOf(this.f407404f), Integer.valueOf(pj5Var.f407404f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f407402d);
            aVar.e(2, this.f407403e);
            aVar.e(3, this.f407404f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f407402d) + 0 + gl5.a.e(2, this.f407403e) + gl5.a.e(3, this.f407404f);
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
        pj5 pj5Var = (pj5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            pj5Var.f407402d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            pj5Var.f407403e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        pj5Var.f407404f = aVar3.g(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f407402d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Entry", numValueOf, false);
            eVar.d(jSONObject, "Timestamp", Integer.valueOf(this.f407403e), false);
            eVar.d(jSONObject, "OpType", Integer.valueOf(this.f407404f), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
