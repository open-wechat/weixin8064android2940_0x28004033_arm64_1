package wq4;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public class di6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f397374d;

    /* renamed from: e, reason: collision with root package name */
    public int f397375e;

    /* renamed from: f, reason: collision with root package name */
    public long f397376f;

    /* renamed from: g, reason: collision with root package name */
    public int f397377g;

    /* renamed from: h, reason: collision with root package name */
    public int f397378h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof di6)) {
            return false;
        }
        di6 di6Var = (di6) fVar;
        return oy0.f.a(this.f397374d, di6Var.f397374d) && oy0.f.a(Integer.valueOf(this.f397375e), Integer.valueOf(di6Var.f397375e)) && oy0.f.a(Long.valueOf(this.f397376f), Long.valueOf(di6Var.f397376f)) && oy0.f.a(Integer.valueOf(this.f397377g), Integer.valueOf(di6Var.f397377g)) && oy0.f.a(Integer.valueOf(this.f397378h), Integer.valueOf(di6Var.f397378h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            com.tencent.mm.protobuf.g gVar = this.f397374d;
            if (gVar != null) {
                aVar.b(1, gVar);
            }
            aVar.e(2, this.f397375e);
            aVar.h(3, this.f397376f);
            aVar.e(4, this.f397377g);
            aVar.e(5, this.f397378h);
            return 0;
        }
        if (i16 == 1) {
            com.tencent.mm.protobuf.g gVar2 = this.f397374d;
            return (gVar2 != null ? 0 + gl5.a.b(1, gVar2) : 0) + gl5.a.e(2, this.f397375e) + gl5.a.h(3, this.f397376f) + gl5.a.e(4, this.f397377g) + gl5.a.e(5, this.f397378h);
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
        di6 di6Var = (di6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            di6Var.f397374d = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            di6Var.f397375e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            di6Var.f397376f = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            di6Var.f397377g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        di6Var.f397378h = aVar3.g(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            com.tencent.mm.protobuf.g gVar = this.f397374d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Url", gVar, false);
            eVar.d(jSONObject, "DurationMs", Integer.valueOf(this.f397375e), false);
            eVar.d(jSONObject, "Filesize", Long.valueOf(this.f397376f), false);
            eVar.d(jSONObject, "Width", Integer.valueOf(this.f397377g), false);
            eVar.d(jSONObject, "Height", Integer.valueOf(this.f397378h), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
