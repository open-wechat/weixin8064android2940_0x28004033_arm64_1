package wq4;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ml4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public long f405006d;

    /* renamed from: e */
    public long f405007e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ml4)) {
            return false;
        }
        ml4 ml4Var = (ml4) fVar;
        return oy0.f.a(Long.valueOf(this.f405006d), Long.valueOf(ml4Var.f405006d)) && oy0.f.a(Long.valueOf(this.f405007e), Long.valueOf(ml4Var.f405007e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f405006d);
            aVar.h(2, this.f405007e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f405006d) + 0 + gl5.a.h(2, this.f405007e);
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
        ml4 ml4Var = (ml4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ml4Var.f405006d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        ml4Var.f405007e = aVar3.i(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Long lValueOf = Long.valueOf(this.f405006d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "syncNum", lValueOf, false);
            eVar.d(jSONObject, "rcvTime", Long.valueOf(this.f405007e), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
