package wq4;

import org.json.JSONObject;

/* loaded from: classes2.dex */
public class ak3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f394844d;

    /* renamed from: e, reason: collision with root package name */
    public int f394845e;

    /* renamed from: f, reason: collision with root package name */
    public int f394846f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ak3)) {
            return false;
        }
        ak3 ak3Var = (ak3) fVar;
        return oy0.f.a(this.f394844d, ak3Var.f394844d) && oy0.f.a(Integer.valueOf(this.f394845e), Integer.valueOf(ak3Var.f394845e)) && oy0.f.a(Integer.valueOf(this.f394846f), Integer.valueOf(ak3Var.f394846f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f394844d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f394845e);
            aVar.e(3, this.f394846f);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f394844d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f394845e) + gl5.a.e(3, this.f394846f);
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
        ak3 ak3Var = (ak3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ak3Var.f394844d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            ak3Var.f394845e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        ak3Var.f394846f = aVar3.g(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f394844d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "GmailAcct", str, false);
            eVar.d(jSONObject, "GmailSwitch", Integer.valueOf(this.f394845e), false);
            eVar.d(jSONObject, "GmailErrCode", Integer.valueOf(this.f394846f), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
