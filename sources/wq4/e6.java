package wq4;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public class e6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f397958d;

    /* renamed from: e */
    public int f397959e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e6)) {
            return false;
        }
        e6 e6Var = (e6) fVar;
        return oy0.f.a(Integer.valueOf(this.f397958d), Integer.valueOf(e6Var.f397958d)) && oy0.f.a(Integer.valueOf(this.f397959e), Integer.valueOf(e6Var.f397959e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f397958d);
            aVar.e(2, this.f397959e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f397958d) + 0 + gl5.a.e(2, this.f397959e);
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
        e6 e6Var = (e6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            e6Var.f397958d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        e6Var.f397959e = aVar3.g(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f397958d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Identifier", numValueOf, false);
            eVar.d(jSONObject, "Version", Integer.valueOf(this.f397959e), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
