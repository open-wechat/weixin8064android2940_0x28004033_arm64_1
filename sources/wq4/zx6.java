package wq4;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public class zx6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f416463d;

    /* renamed from: e, reason: collision with root package name */
    public String f416464e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zx6)) {
            return false;
        }
        zx6 zx6Var = (zx6) fVar;
        return oy0.f.a(Integer.valueOf(this.f416463d), Integer.valueOf(zx6Var.f416463d)) && oy0.f.a(this.f416464e, zx6Var.f416464e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f416463d);
            String str = this.f416464e;
            if (str != null) {
                aVar.j(2, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f416463d) + 0;
            String str2 = this.f416464e;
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
        zx6 zx6Var = (zx6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            zx6Var.f416463d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        zx6Var.f416464e = aVar3.k(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f416463d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "fromscene", numValueOf, false);
            eVar.d(jSONObject, "refer_username", this.f416464e, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
