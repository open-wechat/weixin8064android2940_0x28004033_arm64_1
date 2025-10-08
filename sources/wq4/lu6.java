package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class lu6 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f404418d;

    /* renamed from: e, reason: collision with root package name */
    public int f404419e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lu6)) {
            return false;
        }
        lu6 lu6Var = (lu6) fVar;
        return oy0.f.a(this.BaseResponse, lu6Var.BaseResponse) && oy0.f.a(this.f404418d, lu6Var.f404418d) && oy0.f.a(Integer.valueOf(this.f404419e), Integer.valueOf(lu6Var.f404419e));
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
            String str = this.f404418d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f404419e);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str2 = this.f404418d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            return i17 + gl5.a.e(3, this.f404419e);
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
        lu6 lu6Var = (lu6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                lu6Var.f404418d = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            lu6Var.f404419e = aVar3.g(iIntValue);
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
            lu6Var.BaseResponse = kdVar3;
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
            eVar.d(jSONObject, "json", this.f404418d, false);
            eVar.d(jSONObject, "interval", Integer.valueOf(this.f404419e), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
