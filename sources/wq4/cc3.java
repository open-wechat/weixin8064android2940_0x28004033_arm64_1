package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class cc3 extends yf5 {

    /* renamed from: d */
    public ee4 f396306d;

    /* renamed from: e */
    public cj6 f396307e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cc3)) {
            return false;
        }
        cc3 cc3Var = (cc3) fVar;
        return oy0.f.a(this.BaseResponse, cc3Var.BaseResponse) && oy0.f.a(this.f396306d, cc3Var.f396306d) && oy0.f.a(this.f396307e, cc3Var.f396307e);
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
            ee4 ee4Var = this.f396306d;
            if (ee4Var != null) {
                aVar.i(2, ee4Var.computeSize());
                this.f396306d.writeFields(aVar);
            }
            cj6 cj6Var = this.f396307e;
            if (cj6Var != null) {
                aVar.i(3, cj6Var.computeSize());
                this.f396307e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            ee4 ee4Var2 = this.f396306d;
            if (ee4Var2 != null) {
                i17 += gl5.a.i(2, ee4Var2.computeSize());
            }
            cj6 cj6Var2 = this.f396307e;
            return cj6Var2 != null ? i17 + gl5.a.i(3, cj6Var2.computeSize()) : i17;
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
        cc3 cc3Var = (cc3) objArr[1];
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
                cc3Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                ee4 ee4Var3 = new ee4();
                if (bArr2 != null && bArr2.length > 0) {
                    ee4Var3.parseFrom(bArr2);
                }
                cc3Var.f396306d = ee4Var3;
            }
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            cj6 cj6Var3 = new cj6();
            if (bArr3 != null && bArr3.length > 0) {
                cj6Var3.parseFrom(bArr3);
            }
            cc3Var.f396307e = cj6Var3;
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
            eVar.d(jSONObject, "UserInfo", this.f396306d, false);
            eVar.d(jSONObject, "UserInfoExt", this.f396307e, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
