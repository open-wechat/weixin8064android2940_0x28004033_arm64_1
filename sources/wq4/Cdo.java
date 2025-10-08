package wq4;

import org.json.JSONObject;

/* renamed from: wq4.do, reason: invalid class name */
/* loaded from: classes2.dex */
public class Cdo extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f397463d;

    /* renamed from: e, reason: collision with root package name */
    public String f397464e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof Cdo)) {
            return false;
        }
        Cdo cdo = (Cdo) fVar;
        return oy0.f.a(Long.valueOf(this.f397463d), Long.valueOf(cdo.f397463d)) && oy0.f.a(this.f397464e, cdo.f397464e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f397463d);
            String str = this.f397464e;
            if (str != null) {
                aVar.j(2, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f397463d) + 0;
            String str2 = this.f397464e;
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
        Cdo cdo = (Cdo) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            cdo.f397463d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        cdo.f397464e = aVar3.k(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Long lValueOf = Long.valueOf(this.f397463d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Id", lValueOf, false);
            eVar.d(jSONObject, "ObjectDesc", this.f397464e, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
