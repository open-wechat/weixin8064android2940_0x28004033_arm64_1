package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class n0 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f405293d;

    /* renamed from: e, reason: collision with root package name */
    public int f405294e;

    /* renamed from: f, reason: collision with root package name */
    public String f405295f;

    /* renamed from: g, reason: collision with root package name */
    public String f405296g;

    /* renamed from: h, reason: collision with root package name */
    public int f405297h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) fVar;
        return oy0.f.a(this.BaseResponse, n0Var.BaseResponse) && oy0.f.a(this.f405293d, n0Var.f405293d) && oy0.f.a(Integer.valueOf(this.f405294e), Integer.valueOf(n0Var.f405294e)) && oy0.f.a(this.f405295f, n0Var.f405295f) && oy0.f.a(this.f405296g, n0Var.f405296g) && oy0.f.a(Integer.valueOf(this.f405297h), Integer.valueOf(n0Var.f405297h));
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
            String str = this.f405293d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f405294e);
            String str2 = this.f405295f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f405296g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f405297h);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str4 = this.f405293d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            int iE = i17 + gl5.a.e(3, this.f405294e);
            String str5 = this.f405295f;
            if (str5 != null) {
                iE += gl5.a.j(4, str5);
            }
            String str6 = this.f405296g;
            if (str6 != null) {
                iE += gl5.a.j(5, str6);
            }
            return iE + gl5.a.e(6, this.f405297h);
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
        n0 n0Var = (n0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    n0Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                n0Var.f405293d = aVar3.k(iIntValue);
                return 0;
            case 3:
                n0Var.f405294e = aVar3.g(iIntValue);
                return 0;
            case 4:
                n0Var.f405295f = aVar3.k(iIntValue);
                return 0;
            case 5:
                n0Var.f405296g = aVar3.k(iIntValue);
                return 0;
            case 6:
                n0Var.f405297h = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            kd kdVar = this.BaseResponse;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "BaseResponse", kdVar, false);
            eVar.d(jSONObject, "Json", this.f405293d, false);
            eVar.d(jSONObject, "TimevalSec", Integer.valueOf(this.f405294e), false);
            eVar.d(jSONObject, "SearchID", this.f405295f, false);
            eVar.d(jSONObject, "PassKey", this.f405296g, false);
            eVar.d(jSONObject, "PassKeyValidTime", Integer.valueOf(this.f405297h), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
