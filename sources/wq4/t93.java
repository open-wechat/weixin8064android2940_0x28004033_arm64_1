package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class t93 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public kt5 f410592d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f410593e;

    /* renamed from: f, reason: collision with root package name */
    public gc4 f410594f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t93)) {
            return false;
        }
        t93 t93Var = (t93) fVar;
        return oy0.f.a(this.BaseResponse, t93Var.BaseResponse) && oy0.f.a(this.f410592d, t93Var.f410592d) && oy0.f.a(this.f410593e, t93Var.f410593e) && oy0.f.a(this.f410594f, t93Var.f410594f);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0054  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r8) {
        /*
            r7 = this;
            if (r8 == 0) goto Lc3
            java.lang.String r0 = ""
            if (r0 != r8) goto L8
            goto Lc3
        L8:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> Lc3
            r0.<init>(r8)     // Catch: java.lang.Exception -> Lc3
            java.util.Iterator r8 = r0.keys()     // Catch: java.lang.Exception -> Lc3
        L11:
            boolean r1 = r8.hasNext()     // Catch: java.lang.Exception -> Lc3
            if (r1 == 0) goto Lc3
            java.lang.Object r1 = r8.next()     // Catch: java.lang.Exception -> Lc3
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> Lc3
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> Lc3
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            switch(r2) {
                case -1845267886: goto L4a;
                case -1728549842: goto L3f;
                case -1314086357: goto L34;
                case -964944331: goto L29;
                default: goto L28;
            }     // Catch: java.lang.Exception -> Lc3
        L28:
            goto L54
        L29:
            java.lang.String r2 = "resp_spam_info"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Lc3
            if (r2 == 0) goto L54
            r2 = r5
            goto L55
        L34:
            java.lang.String r2 = "mobile_info"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Lc3
            if (r2 == 0) goto L54
            r2 = r4
            goto L55
        L3f:
            java.lang.String r2 = "logicresp"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Lc3
            if (r2 == 0) goto L54
            r2 = r6
            goto L55
        L4a:
            java.lang.String r2 = "BaseResponse"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Lc3
            if (r2 == 0) goto L54
            r2 = r3
            goto L55
        L54:
            r2 = -1
        L55:
            if (r2 == 0) goto La6
            if (r2 == r6) goto L8c
            if (r2 == r5) goto L77
            if (r2 == r4) goto L5e
            goto L11
        L5e:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Lc3
            boolean r2 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> Lc3
            if (r2 == 0) goto L11
            wq4.gc4 r2 = new wq4.gc4     // Catch: java.lang.Exception -> Lc3
            r2.<init>()     // Catch: java.lang.Exception -> Lc3
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Exception -> Lc3
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> Lc3
            r2.fromJson(r1)     // Catch: java.lang.Exception -> Lc3
            r7.f410594f = r2     // Catch: java.lang.Exception -> Lc3
            goto L11
        L77:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Lc3
            boolean r2 = r1 instanceof java.lang.String     // Catch: java.lang.Exception -> Lc3
            if (r2 == 0) goto L11
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> Lc3
            byte[] r1 = android.util.Base64.decode(r1, r3)     // Catch: java.lang.Exception -> Lc3
            com.tencent.mm.protobuf.g r1 = com.tencent.mm.protobuf.g.b(r1)     // Catch: java.lang.Exception -> Lc3
            r7.f410593e = r1     // Catch: java.lang.Exception -> Lc3
            goto L11
        L8c:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Lc3
            boolean r2 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> Lc3
            if (r2 == 0) goto L11
            wq4.kt5 r2 = new wq4.kt5     // Catch: java.lang.Exception -> Lc3
            r2.<init>()     // Catch: java.lang.Exception -> Lc3
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Exception -> Lc3
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> Lc3
            r2.fromJson(r1)     // Catch: java.lang.Exception -> Lc3
            r7.f410592d = r2     // Catch: java.lang.Exception -> Lc3
            goto L11
        La6:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Lc3
            boolean r2 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> Lc3
            if (r2 == 0) goto L11
            wq4.kd r2 = new wq4.kd     // Catch: java.lang.Exception -> Lc3
            r2.<init>()     // Catch: java.lang.Exception -> Lc3
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Exception -> Lc3
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> Lc3
            com.tencent.mm.protobuf.f r1 = r2.fromJson(r1)     // Catch: java.lang.Exception -> Lc3
            wq4.kd r1 = (wq4.kd) r1     // Catch: java.lang.Exception -> Lc3
            r7.BaseResponse = r1     // Catch: java.lang.Exception -> Lc3
            goto L11
        Lc3:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.t93.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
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
            kt5 kt5Var = this.f410592d;
            if (kt5Var != null) {
                aVar.i(2, kt5Var.computeSize());
                this.f410592d.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f410593e;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            gc4 gc4Var = this.f410594f;
            if (gc4Var != null) {
                aVar.i(4, gc4Var.computeSize());
                this.f410594f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            kt5 kt5Var2 = this.f410592d;
            if (kt5Var2 != null) {
                i17 += gl5.a.i(2, kt5Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar2 = this.f410593e;
            if (gVar2 != null) {
                i17 += gl5.a.b(3, gVar2);
            }
            gc4 gc4Var2 = this.f410594f;
            return gc4Var2 != null ? i17 + gl5.a.i(4, gc4Var2.computeSize()) : i17;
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
        t93 t93Var = (t93) objArr[1];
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
                t93Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                kt5 kt5Var3 = new kt5();
                if (bArr2 != null && bArr2.length > 0) {
                    kt5Var3.parseFrom(bArr2);
                }
                t93Var.f410592d = kt5Var3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            t93Var.f410593e = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            gc4 gc4Var3 = new gc4();
            if (bArr3 != null && bArr3.length > 0) {
                gc4Var3.parseFrom(bArr3);
            }
            t93Var.f410594f = gc4Var3;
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
            eVar.d(jSONObject, "logicresp", this.f410592d, false);
            eVar.d(jSONObject, "resp_spam_info", this.f410593e, false);
            eVar.d(jSONObject, "mobile_info", this.f410594f, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
