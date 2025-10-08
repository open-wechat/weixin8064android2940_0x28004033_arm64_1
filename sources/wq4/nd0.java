package wq4;

import org.json.JSONObject;

/* loaded from: classes2.dex */
public class nd0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f405595d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f405596e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nd0)) {
            return false;
        }
        nd0 nd0Var = (nd0) fVar;
        return oy0.f.a(Integer.valueOf(this.f405595d), Integer.valueOf(nd0Var.f405595d)) && oy0.f.a(Boolean.valueOf(this.f405596e), Boolean.valueOf(nd0Var.f405596e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f405595d);
            aVar.a(2, this.f405596e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f405595d) + 0 + gl5.a.a(2, this.f405596e);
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
        nd0 nd0Var = (nd0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            nd0Var.f405595d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        nd0Var.f405596e = aVar3.c(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f405595d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "display_switch", numValueOf, false);
            eVar.d(jSONObject, "hide_search_entrance", Boolean.valueOf(this.f405596e), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
