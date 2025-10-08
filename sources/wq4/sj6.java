package wq4;

import org.json.JSONObject;

/* loaded from: classes2.dex */
public class sj6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f409927d;

    /* renamed from: e, reason: collision with root package name */
    public long f409928e;

    /* renamed from: f, reason: collision with root package name */
    public String f409929f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sj6)) {
            return false;
        }
        sj6 sj6Var = (sj6) fVar;
        return oy0.f.a(this.f409927d, sj6Var.f409927d) && oy0.f.a(Long.valueOf(this.f409928e), Long.valueOf(sj6Var.f409928e)) && oy0.f.a(this.f409929f, sj6Var.f409929f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f409927d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f409928e);
            String str2 = this.f409929f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f409927d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.h(2, this.f409928e);
            String str4 = this.f409929f;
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
        sj6 sj6Var = (sj6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            sj6Var.f409927d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            sj6Var.f409928e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        sj6Var.f409929f = aVar3.k(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f409927d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "key", str, false);
            eVar.d(jSONObject, "uint_value", Long.valueOf(this.f409928e), false);
            eVar.d(jSONObject, "text_value", this.f409929f, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
