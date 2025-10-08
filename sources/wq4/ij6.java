package wq4;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ij6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f401653d;

    /* renamed from: e, reason: collision with root package name */
    public String f401654e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ij6)) {
            return false;
        }
        ij6 ij6Var = (ij6) fVar;
        return oy0.f.a(Integer.valueOf(this.f401653d), Integer.valueOf(ij6Var.f401653d)) && oy0.f.a(this.f401654e, ij6Var.f401654e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f401653d);
            String str = this.f401654e;
            if (str != null) {
                aVar.j(2, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f401653d) + 0;
            String str2 = this.f401654e;
            return str2 != null ? iE + gl5.a.j(2, str2) : iE;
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
        ij6 ij6Var = (ij6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ij6Var.f401653d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        ij6Var.f401654e = aVar3.k(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f401653d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "errCode", numValueOf, false);
            eVar.d(jSONObject, "errMsg", this.f401654e, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
