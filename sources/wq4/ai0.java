package wq4;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ai0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f394811d;

    /* renamed from: e, reason: collision with root package name */
    public int f394812e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ai0)) {
            return false;
        }
        ai0 ai0Var = (ai0) fVar;
        return oy0.f.a(Integer.valueOf(this.f394811d), Integer.valueOf(ai0Var.f394811d)) && oy0.f.a(Integer.valueOf(this.f394812e), Integer.valueOf(ai0Var.f394812e));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0041  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r6) {
        /*
            r5 = this;
            if (r6 == 0) goto L61
            java.lang.String r0 = ""
            if (r0 != r6) goto L7
            goto L61
        L7:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L61
            r0.<init>(r6)     // Catch: java.lang.Exception -> L61
            java.util.Iterator r6 = r0.keys()     // Catch: java.lang.Exception -> L61
        L10:
            boolean r1 = r6.hasNext()     // Catch: java.lang.Exception -> L61
            if (r1 == 0) goto L61
            java.lang.Object r1 = r6.next()     // Catch: java.lang.Exception -> L61
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L61
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> L61
            r3 = 1011823019(0x3c4f31ab, float:0.012646119)
            r4 = 1
            if (r2 == r3) goto L37
            r3 = 1150420927(0x449207bf, float:1168.2421)
            if (r2 == r3) goto L2c
            goto L41
        L2c:
            java.lang.String r2 = "request_url"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L61
            if (r2 == 0) goto L41
            r2 = 0
            goto L42
        L37:
            java.lang.String r2 = "get_mobile"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L61
            if (r2 == 0) goto L41
            r2 = r4
            goto L42
        L41:
            r2 = -1
        L42:
            if (r2 == 0) goto L54
            if (r2 == r4) goto L47
            goto L10
        L47:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L61
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> L61
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> L61
            r5.f394812e = r1     // Catch: java.lang.Exception -> L61
            goto L10
        L54:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L61
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> L61
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> L61
            r5.f394811d = r1     // Catch: java.lang.Exception -> L61
            goto L10
        L61:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.ai0.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f394811d);
            aVar.e(2, this.f394812e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f394811d) + 0 + gl5.a.e(2, this.f394812e);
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
        ai0 ai0Var = (ai0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ai0Var.f394811d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        ai0Var.f394812e = aVar3.g(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f394811d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "request_url", numValueOf, false);
            eVar.d(jSONObject, "get_mobile", Integer.valueOf(this.f394812e), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
