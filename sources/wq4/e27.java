package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class e27 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f397867d;

    /* renamed from: e, reason: collision with root package name */
    public String f397868e;

    /* renamed from: f, reason: collision with root package name */
    public String f397869f;

    /* renamed from: g, reason: collision with root package name */
    public int f397870g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e27)) {
            return false;
        }
        e27 e27Var = (e27) fVar;
        return oy0.f.a(this.BaseRequest, e27Var.BaseRequest) && oy0.f.a(this.f397867d, e27Var.f397867d) && oy0.f.a(this.f397868e, e27Var.f397868e) && oy0.f.a(this.f397869f, e27Var.f397869f) && oy0.f.a(Integer.valueOf(this.f397870g), Integer.valueOf(e27Var.f397870g));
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
            String str = this.f397867d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f397868e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f397869f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f397870g);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str4 = this.f397867d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            String str5 = this.f397868e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            String str6 = this.f397869f;
            if (str6 != null) {
                i17 += gl5.a.j(4, str6);
            }
            return i17 + gl5.a.e(5, this.f397870g);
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
        e27 e27Var = (e27) objArr[1];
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
                e27Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            e27Var.f397867d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            e27Var.f397868e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            e27Var.f397869f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        e27Var.f397870g = aVar3.g(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            jd jdVar = this.BaseRequest;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "BaseRequest", jdVar, false);
            eVar.d(jSONObject, "appid", this.f397867d, false);
            eVar.d(jSONObject, "model_id", this.f397868e, false);
            eVar.d(jSONObject, "sn", this.f397869f, false);
            eVar.d(jSONObject, "status", Integer.valueOf(this.f397870g), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
