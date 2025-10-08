package wq4;

import org.json.JSONObject;

/* loaded from: classes7.dex */
public class gp3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f400134d;

    /* renamed from: e, reason: collision with root package name */
    public int f400135e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gp3)) {
            return false;
        }
        gp3 gp3Var = (gp3) fVar;
        return oy0.f.a(this.f400134d, gp3Var.f400134d) && oy0.f.a(Integer.valueOf(this.f400135e), Integer.valueOf(gp3Var.f400135e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f400134d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f400135e);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f400134d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f400135e);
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
        gp3 gp3Var = (gp3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            gp3Var.f400134d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        gp3Var.f400135e = aVar3.g(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f400134d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "ImgSourceUrl", str, false);
            eVar.d(jSONObject, "BizType", Integer.valueOf(this.f400135e), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
