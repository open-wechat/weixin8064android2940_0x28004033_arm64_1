package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class wx6 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f413830d;

    /* renamed from: e, reason: collision with root package name */
    public int f413831e;

    /* renamed from: f, reason: collision with root package name */
    public String f413832f;

    /* renamed from: g, reason: collision with root package name */
    public int f413833g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wx6)) {
            return false;
        }
        wx6 wx6Var = (wx6) fVar;
        return oy0.f.a(this.BaseResponse, wx6Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f413830d), Integer.valueOf(wx6Var.f413830d)) && oy0.f.a(Integer.valueOf(this.f413831e), Integer.valueOf(wx6Var.f413831e)) && oy0.f.a(this.f413832f, wx6Var.f413832f) && oy0.f.a(Integer.valueOf(this.f413833g), Integer.valueOf(wx6Var.f413833g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f413830d);
            aVar.e(3, this.f413831e);
            String str = this.f413832f;
            if (str != null) {
                aVar.j(4, str);
            }
            aVar.e(5, this.f413833g);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f413830d) + gl5.a.e(3, this.f413831e);
            String str2 = this.f413832f;
            if (str2 != null) {
                i17 += gl5.a.j(4, str2);
            }
            return i17 + gl5.a.e(5, this.f413833g);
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
        wx6 wx6Var = (wx6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                kd kdVar3 = new kd();
                if (bArr != null && bArr.length > 0) {
                    kdVar3.parseFrom(bArr);
                }
                wx6Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            wx6Var.f413830d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            wx6Var.f413831e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            wx6Var.f413832f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        wx6Var.f413833g = aVar3.g(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            kd kdVar = this.BaseResponse;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "BaseResponse", kdVar, false);
            eVar.d(jSONObject, "UpdateCode", Integer.valueOf(this.f413830d), false);
            eVar.d(jSONObject, "Offset", Integer.valueOf(this.f413831e), false);
            eVar.d(jSONObject, "Json", this.f413832f, false);
            eVar.d(jSONObject, "ResultType", Integer.valueOf(this.f413833g), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
