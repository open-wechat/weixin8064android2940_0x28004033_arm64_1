package e64;

import gl.d4;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class h0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f219121d;

    /* renamed from: e, reason: collision with root package name */
    public long f219122e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) fVar;
        return oy0.f.a(this.f219121d, h0Var.f219121d) && oy0.f.a(Long.valueOf(this.f219122e), Long.valueOf(h0Var.f219122e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f219121d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f219122e);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f219121d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.h(2, this.f219122e);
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
        h0 h0Var = (h0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            h0Var.f219121d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        h0Var.f219122e = aVar3.i(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f219121d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, d4.COL_ID, str, false);
            eVar.d(jSONObject, "key", Long.valueOf(this.f219122e), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
