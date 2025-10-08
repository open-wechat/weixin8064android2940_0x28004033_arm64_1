package e64;

import java.util.LinkedList;
import org.json.JSONObject;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes4.dex */
public class p extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f219283d;

    /* renamed from: e, reason: collision with root package name */
    public String f219284e;

    /* renamed from: f, reason: collision with root package name */
    public String f219285f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p)) {
            return false;
        }
        p pVar = (p) fVar;
        return oy0.f.a(this.BaseResponse, pVar.BaseResponse) && oy0.f.a(this.f219283d, pVar.f219283d) && oy0.f.a(this.f219284e, pVar.f219284e) && oy0.f.a(this.f219285f, pVar.f219285f);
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
            String str = this.f219283d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f219284e;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f219285f;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str4 = this.f219283d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            String str5 = this.f219284e;
            if (str5 != null) {
                i17 += gl5.a.j(5, str5);
            }
            String str6 = this.f219285f;
            return str6 != null ? i17 + gl5.a.j(6, str6) : i17;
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
        p pVar = (p) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                pVar.f219283d = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue == 5) {
                pVar.f219284e = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 6) {
                return -1;
            }
            pVar.f219285f = aVar3.k(iIntValue);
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
            pVar.BaseResponse = kdVar3;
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
            eVar.d(jSONObject, "text_status_id", this.f219283d, false);
            eVar.d(jSONObject, "text_status_ext_info", this.f219284e, false);
            eVar.d(jSONObject, "private_info", this.f219285f, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
