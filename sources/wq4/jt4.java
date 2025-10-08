package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class jt4 extends yf5 {

    /* renamed from: d */
    public int f402684d;

    /* renamed from: e */
    public String f402685e;

    /* renamed from: f */
    public int f402686f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jt4)) {
            return false;
        }
        jt4 jt4Var = (jt4) fVar;
        return oy0.f.a(this.BaseResponse, jt4Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f402684d), Integer.valueOf(jt4Var.f402684d)) && oy0.f.a(this.f402685e, jt4Var.f402685e) && oy0.f.a(Integer.valueOf(this.f402686f), Integer.valueOf(jt4Var.f402686f));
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
            aVar.e(2, this.f402684d);
            String str = this.f402685e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f402686f);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f402684d);
            String str2 = this.f402685e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            return i17 + gl5.a.e(4, this.f402686f);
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
        jt4 jt4Var = (jt4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                jt4Var.f402684d = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                jt4Var.f402685e = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            jt4Var.f402686f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            kd kdVar3 = new kd();
            if (bArr != null && bArr.length > 0) {
                kdVar3.parseFrom(bArr);
            }
            jt4Var.BaseResponse = kdVar3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            kd kdVar = this.BaseResponse;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "BaseResponse", kdVar, false);
            eVar.d(jSONObject, "CacheExpireTime", Integer.valueOf(this.f402684d), false);
            eVar.d(jSONObject, "PassKey", this.f402685e, false);
            eVar.d(jSONObject, "PassKeyValidTime", Integer.valueOf(this.f402686f), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
