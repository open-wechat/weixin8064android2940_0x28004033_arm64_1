package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class ox6 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f406875d;

    /* renamed from: e, reason: collision with root package name */
    public int f406876e;

    /* renamed from: f, reason: collision with root package name */
    public String f406877f;

    /* renamed from: g, reason: collision with root package name */
    public c85 f406878g;

    /* renamed from: h, reason: collision with root package name */
    public a85 f406879h;

    /* renamed from: i, reason: collision with root package name */
    public int f406880i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ox6)) {
            return false;
        }
        ox6 ox6Var = (ox6) fVar;
        return oy0.f.a(this.BaseResponse, ox6Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f406875d), Integer.valueOf(ox6Var.f406875d)) && oy0.f.a(Integer.valueOf(this.f406876e), Integer.valueOf(ox6Var.f406876e)) && oy0.f.a(this.f406877f, ox6Var.f406877f) && oy0.f.a(this.f406878g, ox6Var.f406878g) && oy0.f.a(this.f406879h, ox6Var.f406879h) && oy0.f.a(Integer.valueOf(this.f406880i), Integer.valueOf(ox6Var.f406880i));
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
            aVar.e(2, this.f406875d);
            aVar.e(3, this.f406876e);
            String str = this.f406877f;
            if (str != null) {
                aVar.j(4, str);
            }
            c85 c85Var = this.f406878g;
            if (c85Var != null) {
                aVar.i(5, c85Var.computeSize());
                this.f406878g.writeFields(aVar);
            }
            a85 a85Var = this.f406879h;
            if (a85Var != null) {
                aVar.i(6, a85Var.computeSize());
                this.f406879h.writeFields(aVar);
            }
            aVar.e(7, this.f406880i);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f406875d) + gl5.a.e(3, this.f406876e);
            String str2 = this.f406877f;
            if (str2 != null) {
                i17 += gl5.a.j(4, str2);
            }
            c85 c85Var2 = this.f406878g;
            if (c85Var2 != null) {
                i17 += gl5.a.i(5, c85Var2.computeSize());
            }
            a85 a85Var2 = this.f406879h;
            if (a85Var2 != null) {
                i17 += gl5.a.i(6, a85Var2.computeSize());
            }
            return i17 + gl5.a.e(7, this.f406880i);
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
        ox6 ox6Var = (ox6) objArr[1];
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
                    ox6Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                ox6Var.f406875d = aVar3.g(iIntValue);
                return 0;
            case 3:
                ox6Var.f406876e = aVar3.g(iIntValue);
                return 0;
            case 4:
                ox6Var.f406877f = aVar3.k(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    c85 c85Var3 = new c85();
                    if (bArr2 != null && bArr2.length > 0) {
                        c85Var3.parseFrom(bArr2);
                    }
                    ox6Var.f406878g = c85Var3;
                }
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    a85 a85Var3 = new a85();
                    if (bArr3 != null && bArr3.length > 0) {
                        a85Var3.parseFrom(bArr3);
                    }
                    ox6Var.f406879h = a85Var3;
                }
                return 0;
            case 7:
                ox6Var.f406880i = aVar3.g(iIntValue);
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
            eVar.d(jSONObject, "UpdateCode", Integer.valueOf(this.f406875d), false);
            eVar.d(jSONObject, "Offset", Integer.valueOf(this.f406876e), false);
            eVar.d(jSONObject, "Json", this.f406877f, false);
            eVar.d(jSONObject, "Plugin", this.f406878g, false);
            eVar.d(jSONObject, "ClientCache", this.f406879h, false);
            eVar.d(jSONObject, "RedDotTimeStamp", Integer.valueOf(this.f406880i), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
