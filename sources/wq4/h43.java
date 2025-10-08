package wq4;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public class h43 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f400510d;

    /* renamed from: e, reason: collision with root package name */
    public int f400511e;

    /* renamed from: f, reason: collision with root package name */
    public long f400512f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h43)) {
            return false;
        }
        h43 h43Var = (h43) fVar;
        return oy0.f.a(Integer.valueOf(this.f400510d), Integer.valueOf(h43Var.f400510d)) && oy0.f.a(Integer.valueOf(this.f400511e), Integer.valueOf(h43Var.f400511e)) && oy0.f.a(Long.valueOf(this.f400512f), Long.valueOf(h43Var.f400512f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f400510d);
            aVar.e(2, this.f400511e);
            aVar.h(3, this.f400512f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f400510d) + 0 + gl5.a.e(2, this.f400511e) + gl5.a.h(3, this.f400512f);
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
        h43 h43Var = (h43) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            h43Var.f400510d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            h43Var.f400511e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        h43Var.f400512f = aVar3.i(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f400510d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Type", numValueOf, false);
            eVar.d(jSONObject, "Offset", Integer.valueOf(this.f400511e), false);
            eVar.d(jSONObject, "Version", Long.valueOf(this.f400512f), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
