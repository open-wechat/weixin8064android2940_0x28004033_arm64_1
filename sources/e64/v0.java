package e64;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public class v0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f219358d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f219359e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v0)) {
            return false;
        }
        v0 v0Var = (v0) fVar;
        return oy0.f.a(Integer.valueOf(this.f219358d), Integer.valueOf(v0Var.f219358d)) && oy0.f.a(this.f219359e, v0Var.f219359e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f219358d);
            com.tencent.mm.protobuf.g gVar = this.f219359e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f219358d) + 0;
            com.tencent.mm.protobuf.g gVar2 = this.f219359e;
            return gVar2 != null ? iE + gl5.a.b(2, gVar2) : iE;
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
        v0 v0Var = (v0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            v0Var.f219358d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        v0Var.f219359e = aVar3.d(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f219358d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "cmd_id", numValueOf, false);
            eVar.d(jSONObject, "cmd_buf", this.f219359e, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
