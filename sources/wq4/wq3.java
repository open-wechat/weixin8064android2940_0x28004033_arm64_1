package wq4;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public class wq3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f413631d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f413632e;

    /* renamed from: f, reason: collision with root package name */
    public int f413633f;

    /* renamed from: g, reason: collision with root package name */
    public int f413634g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wq3)) {
            return false;
        }
        wq3 wq3Var = (wq3) fVar;
        return oy0.f.a(this.f413631d, wq3Var.f413631d) && oy0.f.a(Boolean.valueOf(this.f413632e), Boolean.valueOf(wq3Var.f413632e)) && oy0.f.a(Integer.valueOf(this.f413633f), Integer.valueOf(wq3Var.f413633f)) && oy0.f.a(Integer.valueOf(this.f413634g), Integer.valueOf(wq3Var.f413634g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f413631d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.a(2, this.f413632e);
            aVar.e(3, this.f413633f);
            aVar.e(4, this.f413634g);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f413631d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.a(2, this.f413632e) + gl5.a.e(3, this.f413633f) + gl5.a.e(4, this.f413634g);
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
        wq3 wq3Var = (wq3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            wq3Var.f413631d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            wq3Var.f413632e = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            wq3Var.f413633f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        wq3Var.f413634g = aVar3.g(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f413631d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "itemKey", str, false);
            eVar.d(jSONObject, "need_report", Boolean.valueOf(this.f413632e), false);
            eVar.d(jSONObject, "interval_ms", Integer.valueOf(this.f413633f), false);
            eVar.d(jSONObject, "middle_action_type", Integer.valueOf(this.f413634g), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
