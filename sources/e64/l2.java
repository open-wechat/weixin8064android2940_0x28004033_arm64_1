package e64;

import gl.d4;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class l2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f219221d;

    /* renamed from: e, reason: collision with root package name */
    public int f219222e;

    /* renamed from: f, reason: collision with root package name */
    public int f219223f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l2)) {
            return false;
        }
        l2 l2Var = (l2) fVar;
        return oy0.f.a(this.f219221d, l2Var.f219221d) && oy0.f.a(Integer.valueOf(this.f219222e), Integer.valueOf(l2Var.f219222e)) && oy0.f.a(Integer.valueOf(this.f219223f), Integer.valueOf(l2Var.f219223f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f219221d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f219222e);
            aVar.e(3, this.f219223f);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f219221d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f219222e) + gl5.a.e(3, this.f219223f);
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
        l2 l2Var = (l2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            l2Var.f219221d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            l2Var.f219222e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        l2Var.f219223f = aVar3.g(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f219221d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, d4.COL_USERNAME, str, false);
            eVar.d(jSONObject, "create_time", Integer.valueOf(this.f219222e), false);
            eVar.d(jSONObject, "show_type", Integer.valueOf(this.f219223f), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
