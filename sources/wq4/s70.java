package wq4;

import org.json.JSONObject;

/* loaded from: classes2.dex */
public class s70 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f409650d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f409651e = false;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s70)) {
            return false;
        }
        s70 s70Var = (s70) fVar;
        return oy0.f.a(Boolean.valueOf(this.f409650d), Boolean.valueOf(s70Var.f409650d)) && oy0.f.a(Boolean.valueOf(this.f409651e), Boolean.valueOf(s70Var.f409651e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f409650d);
            aVar.a(2, this.f409651e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.a(1, this.f409650d) + 0 + gl5.a.a(2, this.f409651e);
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
        s70 s70Var = (s70) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            s70Var.f409650d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        s70Var.f409651e = aVar3.c(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Boolean boolValueOf = Boolean.valueOf(this.f409650d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "ISDisplay", boolValueOf, false);
            eVar.d(jSONObject, "IsRdm", Boolean.valueOf(this.f409651e), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
