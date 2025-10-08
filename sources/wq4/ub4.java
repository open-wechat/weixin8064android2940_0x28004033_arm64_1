package wq4;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ub4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f411474d;

    /* renamed from: e, reason: collision with root package name */
    public String f411475e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ub4)) {
            return false;
        }
        ub4 ub4Var = (ub4) fVar;
        return oy0.f.a(this.f411474d, ub4Var.f411474d) && oy0.f.a(this.f411475e, ub4Var.f411475e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f411474d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f411475e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f411474d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f411475e;
            return str4 != null ? iJ + gl5.a.j(2, str4) : iJ;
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
        ub4 ub4Var = (ub4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ub4Var.f411474d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        ub4Var.f411475e = aVar3.k(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f411474d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "appid", str, false);
            eVar.d(jSONObject, "pagepath", this.f411475e, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
