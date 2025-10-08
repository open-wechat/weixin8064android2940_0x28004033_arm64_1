package e64;

import java.util.LinkedList;
import org.json.JSONObject;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes2.dex */
public class j2 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public boolean f219195d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f219196e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j2)) {
            return false;
        }
        j2 j2Var = (j2) fVar;
        return oy0.f.a(this.BaseResponse, j2Var.BaseResponse) && oy0.f.a(Boolean.valueOf(this.f219195d), Boolean.valueOf(j2Var.f219195d)) && oy0.f.a(Boolean.valueOf(this.f219196e), Boolean.valueOf(j2Var.f219196e));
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
            aVar.a(2, this.f219195d);
            aVar.a(3, this.f219196e);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.a(2, this.f219195d) + gl5.a.a(3, this.f219196e);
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
        j2 j2Var = (j2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                j2Var.f219195d = aVar3.c(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            j2Var.f219196e = aVar3.c(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            kd kdVar3 = new kd();
            if (bArr != null && bArr.length > 0) {
                kdVar3.parseFrom(bArr);
            }
            j2Var.BaseResponse = kdVar3;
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
            eVar.d(jSONObject, "skip_send", Boolean.valueOf(this.f219195d), false);
            eVar.d(jSONObject, "is_answer", Boolean.valueOf(this.f219196e), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
