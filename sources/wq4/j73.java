package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class j73 extends yf5 {

    /* renamed from: d */
    public kt5 f402145d;

    /* renamed from: e */
    public com.tencent.mm.protobuf.g f402146e;

    /* renamed from: f */
    public String f402147f;

    /* renamed from: g */
    public final LinkedList f402148g = new LinkedList();

    /* renamed from: h */
    public ai0 f402149h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j73)) {
            return false;
        }
        j73 j73Var = (j73) fVar;
        return oy0.f.a(this.BaseResponse, j73Var.BaseResponse) && oy0.f.a(this.f402145d, j73Var.f402145d) && oy0.f.a(this.f402146e, j73Var.f402146e) && oy0.f.a(this.f402147f, j73Var.f402147f) && oy0.f.a(this.f402148g, j73Var.f402148g) && oy0.f.a(this.f402149h, j73Var.f402149h);
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x006b  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r10) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.j73.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f402148g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            kt5 kt5Var = this.f402145d;
            if (kt5Var != null) {
                aVar.i(2, kt5Var.computeSize());
                this.f402145d.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f402146e;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            String str = this.f402147f;
            if (str != null) {
                aVar.j(4, str);
            }
            aVar.g(5, 8, linkedList);
            ai0 ai0Var = this.f402149h;
            if (ai0Var != null) {
                aVar.i(6, ai0Var.computeSize());
                this.f402149h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            kt5 kt5Var2 = this.f402145d;
            if (kt5Var2 != null) {
                i17 += gl5.a.i(2, kt5Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar2 = this.f402146e;
            if (gVar2 != null) {
                i17 += gl5.a.b(3, gVar2);
            }
            String str2 = this.f402147f;
            if (str2 != null) {
                i17 += gl5.a.j(4, str2);
            }
            int iG = i17 + gl5.a.g(5, 8, linkedList);
            ai0 ai0Var2 = this.f402149h;
            return ai0Var2 != null ? iG + gl5.a.i(6, ai0Var2.computeSize()) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        j73 j73Var = (j73) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    j73Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    kt5 kt5Var3 = new kt5();
                    if (bArr3 != null && bArr3.length > 0) {
                        kt5Var3.parseFrom(bArr3);
                    }
                    j73Var.f402145d = kt5Var3;
                }
                return 0;
            case 3:
                j73Var.f402146e = aVar3.d(iIntValue);
                return 0;
            case 4:
                j73Var.f402147f = aVar3.k(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    lg6 lg6Var = new lg6();
                    if (bArr4 != null && bArr4.length > 0) {
                        lg6Var.parseFrom(bArr4);
                    }
                    j73Var.f402148g.add(lg6Var);
                }
                return 0;
            case 6:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    ai0 ai0Var3 = new ai0();
                    if (bArr5 != null && bArr5.length > 0) {
                        ai0Var3.parseFrom(bArr5);
                    }
                    j73Var.f402149h = ai0Var3;
                }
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
            eVar.d(jSONObject, "logicresp", this.f402145d, false);
            eVar.d(jSONObject, "resp_spam_info", this.f402146e, false);
            eVar.d(jSONObject, "msgid", this.f402147f, false);
            eVar.d(jSONObject, "uplink_url_info", this.f402148g, false);
            eVar.d(jSONObject, "expired_time_info", this.f402149h, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
