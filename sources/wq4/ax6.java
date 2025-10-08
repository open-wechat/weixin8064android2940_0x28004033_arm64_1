package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class ax6 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f395165d;

    /* renamed from: e, reason: collision with root package name */
    public String f395166e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ax6)) {
            return false;
        }
        ax6 ax6Var = (ax6) fVar;
        return oy0.f.a(this.BaseResponse, ax6Var.BaseResponse) && oy0.f.a(this.f395165d, ax6Var.f395165d) && oy0.f.a(this.f395166e, ax6Var.f395166e);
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
            String str = this.f395165d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f395166e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str3 = this.f395165d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            String str4 = this.f395166e;
            return str4 != null ? i17 + gl5.a.j(3, str4) : i17;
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
        ax6 ax6Var = (ax6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                ax6Var.f395165d = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            ax6Var.f395166e = aVar3.k(iIntValue);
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
            ax6Var.BaseResponse = kdVar3;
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
            eVar.d(jSONObject, "commResp", this.f395165d, false);
            eVar.d(jSONObject, "requestId", this.f395166e, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
