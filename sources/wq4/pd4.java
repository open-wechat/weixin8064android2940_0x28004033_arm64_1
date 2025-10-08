package wq4;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public class pd4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f407295d;

    /* renamed from: e, reason: collision with root package name */
    public long f407296e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pd4)) {
            return false;
        }
        pd4 pd4Var = (pd4) fVar;
        return oy0.f.a(Long.valueOf(this.f407295d), Long.valueOf(pd4Var.f407295d)) && oy0.f.a(Long.valueOf(this.f407296e), Long.valueOf(pd4Var.f407296e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f407295d);
            aVar.h(2, this.f407296e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f407295d) + 0 + gl5.a.h(2, this.f407296e);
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
        pd4 pd4Var = (pd4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            pd4Var.f407295d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        pd4Var.f407296e = aVar3.i(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Long lValueOf = Long.valueOf(this.f407295d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "set_bitmask", lValueOf, false);
            eVar.d(jSONObject, "clear_bitmask", Long.valueOf(this.f407296e), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
