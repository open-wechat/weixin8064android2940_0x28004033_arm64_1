package e64;

import org.json.JSONObject;

/* loaded from: classes9.dex */
public class s1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f219336d;

    /* renamed from: e, reason: collision with root package name */
    public String f219337e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s1)) {
            return false;
        }
        s1 s1Var = (s1) fVar;
        return oy0.f.a(Long.valueOf(this.f219336d), Long.valueOf(s1Var.f219336d)) && oy0.f.a(this.f219337e, s1Var.f219337e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f219336d);
            String str = this.f219337e;
            if (str != null) {
                aVar.j(2, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f219336d) + 0;
            String str2 = this.f219337e;
            return str2 != null ? iH + gl5.a.j(2, str2) : iH;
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
        s1 s1Var = (s1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            s1Var.f219336d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        s1Var.f219337e = aVar3.k(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Long lValueOf = Long.valueOf(this.f219336d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "feed_id", lValueOf, false);
            eVar.d(jSONObject, "nonce_id", this.f219337e, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
