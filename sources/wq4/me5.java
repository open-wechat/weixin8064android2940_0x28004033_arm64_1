package wq4;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public class me5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public long f404871d;

    /* renamed from: e */
    public long f404872e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof me5)) {
            return false;
        }
        me5 me5Var = (me5) fVar;
        return oy0.f.a(Long.valueOf(this.f404871d), Long.valueOf(me5Var.f404871d)) && oy0.f.a(Long.valueOf(this.f404872e), Long.valueOf(me5Var.f404872e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f404871d);
            aVar.h(2, this.f404872e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f404871d) + 0 + gl5.a.h(2, this.f404872e);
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
        me5 me5Var = (me5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            me5Var.f404871d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        me5Var.f404872e = aVar3.i(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Long lValueOf = Long.valueOf(this.f404871d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "cli_time_ms", lValueOf, false);
            eVar.d(jSONObject, "svr_time_ms", Long.valueOf(this.f404872e), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
