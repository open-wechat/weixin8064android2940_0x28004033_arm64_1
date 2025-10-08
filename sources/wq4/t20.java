package wq4;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public class t20 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f410410d;

    /* renamed from: e, reason: collision with root package name */
    public long f410411e;

    /* renamed from: f, reason: collision with root package name */
    public String f410412f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t20)) {
            return false;
        }
        t20 t20Var = (t20) fVar;
        return oy0.f.a(this.f410410d, t20Var.f410410d) && oy0.f.a(Long.valueOf(this.f410411e), Long.valueOf(t20Var.f410411e)) && oy0.f.a(this.f410412f, t20Var.f410412f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f410410d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f410411e);
            String str2 = this.f410412f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f410410d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.h(2, this.f410411e);
            String str4 = this.f410412f;
            return str4 != null ? iJ + gl5.a.j(3, str4) : iJ;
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
        t20 t20Var = (t20) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            t20Var.f410410d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            t20Var.f410411e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        t20Var.f410412f = aVar3.k(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f410410d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "key", str, false);
            eVar.d(jSONObject, "uint_value", Long.valueOf(this.f410411e), false);
            eVar.d(jSONObject, "text_value", this.f410412f, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
