package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class wj5 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public un f413491d;

    /* renamed from: e, reason: collision with root package name */
    public int f413492e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wj5)) {
            return false;
        }
        wj5 wj5Var = (wj5) fVar;
        return oy0.f.a(this.BaseResponse, wj5Var.BaseResponse) && oy0.f.a(this.f413491d, wj5Var.f413491d) && oy0.f.a(Integer.valueOf(this.f413492e), Integer.valueOf(wj5Var.f413492e));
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
            un unVar = this.f413491d;
            if (unVar != null) {
                aVar.i(2, unVar.computeSize());
                this.f413491d.writeFields(aVar);
            }
            aVar.e(3, this.f413492e);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            un unVar2 = this.f413491d;
            if (unVar2 != null) {
                i17 += gl5.a.i(2, unVar2.computeSize());
            }
            return i17 + gl5.a.e(3, this.f413492e);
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
        wj5 wj5Var = (wj5) objArr[1];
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
                wj5Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            wj5Var.f413492e = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            un unVar3 = new un();
            if (bArr2 != null && bArr2.length > 0) {
                unVar3.parseFrom(bArr2);
            }
            wj5Var.f413491d = unVar3;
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
            eVar.d(jSONObject, "Content", this.f413491d, false);
            eVar.d(jSONObject, "Offset", Integer.valueOf(this.f413492e), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
