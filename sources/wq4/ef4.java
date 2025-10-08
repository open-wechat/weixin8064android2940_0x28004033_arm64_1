package wq4;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public class ef4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f398166d;

    /* renamed from: e, reason: collision with root package name */
    public double f398167e;

    /* renamed from: f, reason: collision with root package name */
    public long f398168f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ef4)) {
            return false;
        }
        ef4 ef4Var = (ef4) fVar;
        return oy0.f.a(this.f398166d, ef4Var.f398166d) && oy0.f.a(Double.valueOf(this.f398167e), Double.valueOf(ef4Var.f398167e)) && oy0.f.a(Long.valueOf(this.f398168f), Long.valueOf(ef4Var.f398168f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f398166d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.c(2, this.f398167e);
            aVar.h(3, this.f398168f);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f398166d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.c(2, this.f398167e) + gl5.a.h(3, this.f398168f);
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
        ef4 ef4Var = (ef4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ef4Var.f398166d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            ef4Var.f398167e = aVar3.e(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        ef4Var.f398168f = aVar3.i(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f398166d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Username", str, false);
            eVar.d(jSONObject, "Score", Double.valueOf(this.f398167e), false);
            eVar.d(jSONObject, "LastUpdateTime", Long.valueOf(this.f398168f), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
