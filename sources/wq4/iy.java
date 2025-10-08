package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class iy extends df5 {

    /* renamed from: d */
    public String f401969d;

    /* renamed from: e */
    public String f401970e;

    /* renamed from: f */
    public nh5 f401971f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof iy)) {
            return false;
        }
        iy iyVar = (iy) fVar;
        return oy0.f.a(this.BaseRequest, iyVar.BaseRequest) && oy0.f.a(this.f401969d, iyVar.f401969d) && oy0.f.a(this.f401970e, iyVar.f401970e) && oy0.f.a(this.f401971f, iyVar.f401971f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            String str = this.f401969d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f401970e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            nh5 nh5Var = this.f401971f;
            if (nh5Var != null) {
                aVar.i(4, nh5Var.computeSize());
                this.f401971f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f401969d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            String str4 = this.f401970e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            nh5 nh5Var2 = this.f401971f;
            return nh5Var2 != null ? i17 + gl5.a.i(4, nh5Var2.computeSize()) : i17;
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
        iy iyVar = (iy) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                jd jdVar3 = new jd();
                if (bArr != null && bArr.length > 0) {
                    jdVar3.parseFrom(bArr);
                }
                iyVar.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            iyVar.f401969d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            iyVar.f401970e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            nh5 nh5Var3 = new nh5();
            if (bArr2 != null && bArr2.length > 0) {
                nh5Var3.b(bArr2);
            }
            iyVar.f401971f = nh5Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            jd jdVar = this.BaseRequest;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "BaseRequest", jdVar, false);
            eVar.d(jSONObject, "DeviceBrand", this.f401969d, false);
            eVar.d(jSONObject, "DeviceModel", this.f401970e, false);
            eVar.d(jSONObject, "RandomEncryKey", this.f401971f, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
