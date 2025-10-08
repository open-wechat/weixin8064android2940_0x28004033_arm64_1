package wq4;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public class v76 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public long f412328d;

    /* renamed from: e */
    public long f412329e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v76)) {
            return false;
        }
        v76 v76Var = (v76) fVar;
        return oy0.f.a(Long.valueOf(this.f412328d), Long.valueOf(v76Var.f412328d)) && oy0.f.a(Long.valueOf(this.f412329e), Long.valueOf(v76Var.f412329e));
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0040  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r6) {
        /*
            r5 = this;
            if (r6 == 0) goto L54
            java.lang.String r0 = ""
            if (r0 != r6) goto L7
            goto L54
        L7:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L54
            r0.<init>(r6)     // Catch: java.lang.Exception -> L54
            java.util.Iterator r6 = r0.keys()     // Catch: java.lang.Exception -> L54
        L10:
            boolean r1 = r6.hasNext()     // Catch: java.lang.Exception -> L54
            if (r1 == 0) goto L54
            java.lang.Object r1 = r6.next()     // Catch: java.lang.Exception -> L54
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L54
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> L54
            r3 = 129603033(0x7b995d9, float:2.7923779E-34)
            r4 = 1
            if (r2 == r3) goto L36
            r3 = 1410872995(0x541836a3, float:2.6150067E12)
            if (r2 == r3) goto L2c
            goto L40
        L2c:
            java.lang.String r2 = "fragment_duration"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L54
            if (r2 == 0) goto L40
            r2 = 0
            goto L41
        L36:
            java.lang.String r2 = "fragment_start_time"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L54
            if (r2 == 0) goto L40
            r2 = r4
            goto L41
        L40:
            r2 = -1
        L41:
            if (r2 == 0) goto L4d
            if (r2 == r4) goto L46
            goto L10
        L46:
            long r1 = r0.optLong(r1)     // Catch: java.lang.Exception -> L54
            r5.f412329e = r1     // Catch: java.lang.Exception -> L54
            goto L10
        L4d:
            long r1 = r0.optLong(r1)     // Catch: java.lang.Exception -> L54
            r5.f412328d = r1     // Catch: java.lang.Exception -> L54
            goto L10
        L54:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.v76.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f412328d);
            aVar.h(2, this.f412329e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f412328d) + 0 + gl5.a.h(2, this.f412329e);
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
        v76 v76Var = (v76) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            v76Var.f412328d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        v76Var.f412329e = aVar3.i(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Long lValueOf = Long.valueOf(this.f412328d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "fragment_duration", lValueOf, false);
            eVar.d(jSONObject, "fragment_start_time", Long.valueOf(this.f412329e), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
