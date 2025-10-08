package wq4;

import org.json.JSONObject;

/* loaded from: classes2.dex */
public class qo3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f408412d;

    /* renamed from: e, reason: collision with root package name */
    public int f408413e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qo3)) {
            return false;
        }
        qo3 qo3Var = (qo3) fVar;
        return oy0.f.a(Integer.valueOf(this.f408412d), Integer.valueOf(qo3Var.f408412d)) && oy0.f.a(Integer.valueOf(this.f408413e), Integer.valueOf(qo3Var.f408413e));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003f  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r6) {
        /*
            r5 = this;
            if (r6 == 0) goto L5f
            java.lang.String r0 = ""
            if (r0 != r6) goto L7
            goto L5f
        L7:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L5f
            r0.<init>(r6)     // Catch: java.lang.Exception -> L5f
            java.util.Iterator r6 = r0.keys()     // Catch: java.lang.Exception -> L5f
        L10:
            boolean r1 = r6.hasNext()     // Catch: java.lang.Exception -> L5f
            if (r1 == 0) goto L5f
            java.lang.Object r1 = r6.next()     // Catch: java.lang.Exception -> L5f
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L5f
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> L5f
            r3 = 3355(0xd1b, float:4.701E-42)
            r4 = 1
            if (r2 == r3) goto L35
            r3 = 33640501(0x2015035, float:9.500441E-38)
            if (r2 == r3) goto L2b
            goto L3f
        L2b:
            java.lang.String r2 = "positionFlag"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L5f
            if (r2 == 0) goto L3f
            r2 = r4
            goto L40
        L35:
            java.lang.String r2 = "id"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L5f
            if (r2 == 0) goto L3f
            r2 = 0
            goto L40
        L3f:
            r2 = -1
        L40:
            if (r2 == 0) goto L52
            if (r2 == r4) goto L45
            goto L10
        L45:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L5f
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> L5f
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> L5f
            r5.f408413e = r1     // Catch: java.lang.Exception -> L5f
            goto L10
        L52:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L5f
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> L5f
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> L5f
            r5.f408412d = r1     // Catch: java.lang.Exception -> L5f
            goto L10
        L5f:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.qo3.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f408412d);
            aVar.e(2, this.f408413e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f408412d) + 0 + gl5.a.e(2, this.f408413e);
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
        qo3 qo3Var = (qo3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            qo3Var.f408412d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        qo3Var.f408413e = aVar3.g(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f408412d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, gl.d4.COL_ID, numValueOf, true);
            eVar.d(jSONObject, "positionFlag", Integer.valueOf(this.f408413e), true);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
