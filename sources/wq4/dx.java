package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class dx extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f397714d;

    /* renamed from: e, reason: collision with root package name */
    public int f397715e;

    /* renamed from: f, reason: collision with root package name */
    public String f397716f;

    /* renamed from: g, reason: collision with root package name */
    public String f397717g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dx)) {
            return false;
        }
        dx dxVar = (dx) fVar;
        return oy0.f.a(this.BaseResponse, dxVar.BaseResponse) && oy0.f.a(this.f397714d, dxVar.f397714d) && oy0.f.a(Integer.valueOf(this.f397715e), Integer.valueOf(dxVar.f397715e)) && oy0.f.a(this.f397716f, dxVar.f397716f) && oy0.f.a(this.f397717g, dxVar.f397717g);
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
            String str = this.f397714d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f397715e);
            String str2 = this.f397716f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f397717g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str4 = this.f397714d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            int iE = i17 + gl5.a.e(3, this.f397715e);
            String str5 = this.f397716f;
            if (str5 != null) {
                iE += gl5.a.j(4, str5);
            }
            String str6 = this.f397717g;
            return str6 != null ? iE + gl5.a.j(5, str6) : iE;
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
        dx dxVar = (dx) objArr[1];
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
                dxVar.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            dxVar.f397714d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            dxVar.f397715e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            dxVar.f397716f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        dxVar.f397717g = aVar3.k(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            kd kdVar = this.BaseResponse;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "BaseResponse", kdVar, false);
            eVar.d(jSONObject, "Signature", this.f397714d, false);
            eVar.d(jSONObject, "Fakeuin", Integer.valueOf(this.f397715e), false);
            eVar.d(jSONObject, "FakeAESKey", this.f397716f, false);
            eVar.d(jSONObject, "FakeSignature", this.f397717g, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
