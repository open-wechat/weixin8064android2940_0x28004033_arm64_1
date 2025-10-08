package e64;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public class y0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f219391d;

    /* renamed from: e, reason: collision with root package name */
    public int f219392e;

    /* renamed from: f, reason: collision with root package name */
    public int f219393f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y0)) {
            return false;
        }
        y0 y0Var = (y0) fVar;
        return oy0.f.a(this.f219391d, y0Var.f219391d) && oy0.f.a(Integer.valueOf(this.f219392e), Integer.valueOf(y0Var.f219392e)) && oy0.f.a(Integer.valueOf(this.f219393f), Integer.valueOf(y0Var.f219393f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f219391d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f219392e);
            aVar.e(3, this.f219393f);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f219391d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f219392e) + gl5.a.e(3, this.f219393f);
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
        y0 y0Var = (y0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            y0Var.f219391d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            y0Var.f219392e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        y0Var.f219393f = aVar3.g(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f219391d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "icon_id", str, false);
            eVar.d(jSONObject, "begin_time", Integer.valueOf(this.f219392e), false);
            eVar.d(jSONObject, "end_time", Integer.valueOf(this.f219393f), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
