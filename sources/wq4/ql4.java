package wq4;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public class ql4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f408381d;

    /* renamed from: e, reason: collision with root package name */
    public long f408382e;

    /* renamed from: f, reason: collision with root package name */
    public long f408383f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ql4)) {
            return false;
        }
        ql4 ql4Var = (ql4) fVar;
        return oy0.f.a(Integer.valueOf(this.f408381d), Integer.valueOf(ql4Var.f408381d)) && oy0.f.a(Long.valueOf(this.f408382e), Long.valueOf(ql4Var.f408382e)) && oy0.f.a(Long.valueOf(this.f408383f), Long.valueOf(ql4Var.f408383f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f408381d);
            aVar.h(2, this.f408382e);
            aVar.h(3, this.f408383f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f408381d) + 0 + gl5.a.h(2, this.f408382e) + gl5.a.h(3, this.f408383f);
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
        ql4 ql4Var = (ql4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ql4Var.f408381d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            ql4Var.f408382e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        ql4Var.f408383f = aVar3.i(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f408381d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "field", numValueOf, false);
            eVar.d(jSONObject, "from", Long.valueOf(this.f408382e), false);
            eVar.d(jSONObject, "to", Long.valueOf(this.f408383f), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
