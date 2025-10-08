package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class ip4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public rj5 f401796d;

    /* renamed from: e, reason: collision with root package name */
    public String f401797e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ip4)) {
            return false;
        }
        ip4 ip4Var = (ip4) fVar;
        return oy0.f.a(this.f401796d, ip4Var.f401796d) && oy0.f.a(this.f401797e, ip4Var.f401797e);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0040  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r6) {
        /*
            r5 = this;
            if (r6 == 0) goto L68
            java.lang.String r0 = ""
            if (r0 != r6) goto L7
            goto L68
        L7:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L68
            r0.<init>(r6)     // Catch: java.lang.Exception -> L68
            java.util.Iterator r6 = r0.keys()     // Catch: java.lang.Exception -> L68
        L10:
            boolean r1 = r6.hasNext()     // Catch: java.lang.Exception -> L68
            if (r1 == 0) goto L68
            java.lang.Object r1 = r6.next()     // Catch: java.lang.Exception -> L68
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L68
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> L68
            r3 = -172978165(0xfffffffff5b0900b, float:-4.4763954E32)
            r4 = 1
            if (r2 == r3) goto L36
            r3 = 951530927(0x38b735af, float:8.736119E-5)
            if (r2 == r3) goto L2c
            goto L40
        L2c:
            java.lang.String r2 = "context"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L68
            if (r2 == 0) goto L40
            r2 = 0
            goto L41
        L36:
            java.lang.String r2 = "room_url"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L68
            if (r2 == 0) goto L40
            r2 = r4
            goto L41
        L40:
            r2 = -1
        L41:
            if (r2 == 0) goto L4f
            if (r2 == r4) goto L46
            goto L10
        L46:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L68
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L68
            r5.f401797e = r1     // Catch: java.lang.Exception -> L68
            goto L10
        L4f:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L68
            boolean r2 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> L68
            if (r2 == 0) goto L10
            wq4.rj5 r2 = new wq4.rj5     // Catch: java.lang.Exception -> L68
            r2.<init>()     // Catch: java.lang.Exception -> L68
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Exception -> L68
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> L68
            r2.fromJson(r1)     // Catch: java.lang.Exception -> L68
            r5.f401796d = r2     // Catch: java.lang.Exception -> L68
            goto L10
        L68:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.ip4.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            rj5 rj5Var = this.f401796d;
            if (rj5Var != null) {
                aVar.i(1, rj5Var.computeSize());
                this.f401796d.writeFields(aVar);
            }
            String str = this.f401797e;
            if (str != null) {
                aVar.j(2, str);
            }
            return 0;
        }
        if (i16 == 1) {
            rj5 rj5Var2 = this.f401796d;
            int i17 = rj5Var2 != null ? 0 + gl5.a.i(1, rj5Var2.computeSize()) : 0;
            String str2 = this.f401797e;
            return str2 != null ? i17 + gl5.a.j(2, str2) : i17;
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
        ip4 ip4Var = (ip4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return -1;
            }
            ip4Var.f401797e = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            rj5 rj5Var3 = new rj5();
            if (bArr != null && bArr.length > 0) {
                rj5Var3.parseFrom(bArr);
            }
            ip4Var.f401796d = rj5Var3;
        }
        return 0;
    }
}
