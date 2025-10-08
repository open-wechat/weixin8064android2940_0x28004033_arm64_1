package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class io4 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f401768d;

    /* renamed from: e, reason: collision with root package name */
    public ip4 f401769e;

    /* renamed from: f, reason: collision with root package name */
    public jp4 f401770f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof io4)) {
            return false;
        }
        io4 io4Var = (io4) fVar;
        return oy0.f.a(this.BaseRequest, io4Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f401768d), Integer.valueOf(io4Var.f401768d)) && oy0.f.a(this.f401769e, io4Var.f401769e) && oy0.f.a(this.f401770f, io4Var.f401770f);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r7) {
        /*
            r6 = this;
            if (r7 == 0) goto Lb7
            java.lang.String r0 = ""
            if (r0 != r7) goto L8
            goto Lb7
        L8:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> Lb7
            r0.<init>(r7)     // Catch: java.lang.Exception -> Lb7
            java.util.Iterator r7 = r0.keys()     // Catch: java.lang.Exception -> Lb7
        L11:
            boolean r1 = r7.hasNext()     // Catch: java.lang.Exception -> Lb7
            if (r1 == 0) goto Lb7
            java.lang.Object r1 = r7.next()     // Catch: java.lang.Exception -> Lb7
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> Lb7
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> Lb7
            r3 = 3
            r4 = 2
            r5 = 1
            switch(r2) {
                case -923884651: goto L46;
                case -246541467: goto L3c;
                case 770051678: goto L32;
                case 1561883196: goto L28;
                default: goto L27;
            }     // Catch: java.lang.Exception -> Lb7
        L27:
            goto L50
        L28:
            java.lang.String r2 = "report_join_room_by_qrcode"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Lb7
            if (r2 == 0) goto L50
            r2 = r4
            goto L51
        L32:
            java.lang.String r2 = "BaseRequest"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Lb7
            if (r2 == 0) goto L50
            r2 = 0
            goto L51
        L3c:
            java.lang.String r2 = "report_type"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Lb7
            if (r2 == 0) goto L50
            r2 = r5
            goto L51
        L46:
            java.lang.String r2 = "report_scan_multi_room_qrcode"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Lb7
            if (r2 == 0) goto L50
            r2 = r3
            goto L51
        L50:
            r2 = -1
        L51:
            if (r2 == 0) goto L9a
            if (r2 == r5) goto L8c
            if (r2 == r4) goto L73
            if (r2 == r3) goto L5a
            goto L11
        L5a:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Lb7
            boolean r2 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> Lb7
            if (r2 == 0) goto L11
            wq4.jp4 r2 = new wq4.jp4     // Catch: java.lang.Exception -> Lb7
            r2.<init>()     // Catch: java.lang.Exception -> Lb7
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Exception -> Lb7
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> Lb7
            r2.fromJson(r1)     // Catch: java.lang.Exception -> Lb7
            r6.f401770f = r2     // Catch: java.lang.Exception -> Lb7
            goto L11
        L73:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Lb7
            boolean r2 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> Lb7
            if (r2 == 0) goto L11
            wq4.ip4 r2 = new wq4.ip4     // Catch: java.lang.Exception -> Lb7
            r2.<init>()     // Catch: java.lang.Exception -> Lb7
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Exception -> Lb7
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> Lb7
            r2.fromJson(r1)     // Catch: java.lang.Exception -> Lb7
            r6.f401769e = r2     // Catch: java.lang.Exception -> Lb7
            goto L11
        L8c:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Lb7
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> Lb7
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> Lb7
            r6.f401768d = r1     // Catch: java.lang.Exception -> Lb7
            goto L11
        L9a:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Lb7
            boolean r2 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> Lb7
            if (r2 == 0) goto L11
            wq4.jd r2 = new wq4.jd     // Catch: java.lang.Exception -> Lb7
            r2.<init>()     // Catch: java.lang.Exception -> Lb7
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Exception -> Lb7
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> Lb7
            com.tencent.mm.protobuf.f r1 = r2.fromJson(r1)     // Catch: java.lang.Exception -> Lb7
            wq4.jd r1 = (wq4.jd) r1     // Catch: java.lang.Exception -> Lb7
            r6.BaseRequest = r1     // Catch: java.lang.Exception -> Lb7
            goto L11
        Lb7:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.io4.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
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
            aVar.e(2, this.f401768d);
            ip4 ip4Var = this.f401769e;
            if (ip4Var != null) {
                aVar.i(3, ip4Var.computeSize());
                this.f401769e.writeFields(aVar);
            }
            jp4 jp4Var = this.f401770f;
            if (jp4Var != null) {
                aVar.i(4, jp4Var.computeSize());
                this.f401770f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f401768d);
            ip4 ip4Var2 = this.f401769e;
            if (ip4Var2 != null) {
                i17 += gl5.a.i(3, ip4Var2.computeSize());
            }
            jp4 jp4Var2 = this.f401770f;
            return jp4Var2 != null ? i17 + gl5.a.i(4, jp4Var2.computeSize()) : i17;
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
        io4 io4Var = (io4) objArr[1];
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
                io4Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            io4Var.f401768d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                ip4 ip4Var3 = new ip4();
                if (bArr2 != null && bArr2.length > 0) {
                    ip4Var3.parseFrom(bArr2);
                }
                io4Var.f401769e = ip4Var3;
            }
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            jp4 jp4Var3 = new jp4();
            if (bArr3 != null && bArr3.length > 0) {
                jp4Var3.parseFrom(bArr3);
            }
            io4Var.f401770f = jp4Var3;
        }
        return 0;
    }
}
