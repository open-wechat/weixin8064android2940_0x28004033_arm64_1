package wq4;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public class y46 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f414931d;

    /* renamed from: e, reason: collision with root package name */
    public long f414932e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y46)) {
            return false;
        }
        y46 y46Var = (y46) fVar;
        return oy0.f.a(this.f414931d, y46Var.f414931d) && oy0.f.a(Long.valueOf(this.f414932e), Long.valueOf(y46Var.f414932e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f414931d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f414932e);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f414931d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.h(2, this.f414932e);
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
        y46 y46Var = (y46) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            y46Var.f414931d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        y46Var.f414932e = aVar3.i(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f414931d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Prefix", str, false);
            eVar.d(jSONObject, "TimestampMs", Long.valueOf(this.f414932e), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
