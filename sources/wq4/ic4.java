package wq4;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ic4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f401483d;

    /* renamed from: e, reason: collision with root package name */
    public int f401484e;

    /* renamed from: f, reason: collision with root package name */
    public int f401485f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ic4)) {
            return false;
        }
        ic4 ic4Var = (ic4) fVar;
        return oy0.f.a(this.f401483d, ic4Var.f401483d) && oy0.f.a(Integer.valueOf(this.f401484e), Integer.valueOf(ic4Var.f401484e)) && oy0.f.a(Integer.valueOf(this.f401485f), Integer.valueOf(ic4Var.f401485f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f401483d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f401484e);
            aVar.e(3, this.f401485f);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f401483d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f401484e) + gl5.a.e(3, this.f401485f);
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
        ic4 ic4Var = (ic4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ic4Var.f401483d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            ic4Var.f401484e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        ic4Var.f401485f = aVar3.g(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f401483d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "optScope", str, false);
            eVar.d(jSONObject, "optState", Integer.valueOf(this.f401484e), false);
            eVar.d(jSONObject, "optAvatarId", Integer.valueOf(this.f401485f), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
