package wq4;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public class gc4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f399792d;

    /* renamed from: e, reason: collision with root package name */
    public String f399793e;

    /* renamed from: f, reason: collision with root package name */
    public int f399794f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gc4)) {
            return false;
        }
        gc4 gc4Var = (gc4) fVar;
        return oy0.f.a(Integer.valueOf(this.f399792d), Integer.valueOf(gc4Var.f399792d)) && oy0.f.a(this.f399793e, gc4Var.f399793e) && oy0.f.a(Integer.valueOf(this.f399794f), Integer.valueOf(gc4Var.f399794f));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0052  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r7) {
        /*
            r6 = this;
            if (r7 == 0) goto L7d
            java.lang.String r0 = ""
            if (r0 != r7) goto L8
            goto L7d
        L8:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L7d
            r0.<init>(r7)     // Catch: java.lang.Exception -> L7d
            java.util.Iterator r7 = r0.keys()     // Catch: java.lang.Exception -> L7d
        L11:
            boolean r1 = r7.hasNext()     // Catch: java.lang.Exception -> L7d
            if (r1 == 0) goto L7d
            java.lang.Object r1 = r7.next()     // Catch: java.lang.Exception -> L7d
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L7d
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> L7d
            r3 = -1068855134(0xffffffffc04a90a2, float:-3.1650777)
            r4 = 2
            r5 = 1
            if (r2 == r3) goto L47
            r3 = 738950403(0x2c0b7d03, float:1.9822483E-12)
            if (r2 == r3) goto L3d
            r3 = 1974666273(0x75b30421, float:4.538598E32)
            if (r2 == r3) goto L33
            goto L52
        L33:
            java.lang.String r2 = "carrier_type"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L7d
            if (r2 == 0) goto L52
            r2 = r4
            goto L53
        L3d:
            java.lang.String r2 = "channel"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L7d
            if (r2 == 0) goto L52
            r2 = 0
            goto L53
        L47:
            java.lang.String r2 = "mobile"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L7d
            if (r2 == 0) goto L52
            r2 = r5
            goto L53
        L52:
            r2 = -1
        L53:
            if (r2 == 0) goto L70
            if (r2 == r5) goto L67
            if (r2 == r4) goto L5a
            goto L11
        L5a:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L7d
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> L7d
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> L7d
            r6.f399794f = r1     // Catch: java.lang.Exception -> L7d
            goto L11
        L67:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L7d
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L7d
            r6.f399793e = r1     // Catch: java.lang.Exception -> L7d
            goto L11
        L70:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L7d
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> L7d
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> L7d
            r6.f399792d = r1     // Catch: java.lang.Exception -> L7d
            goto L11
        L7d:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.gc4.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f399792d);
            String str = this.f399793e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f399794f);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f399792d) + 0;
            String str2 = this.f399793e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            return iE + gl5.a.e(3, this.f399794f);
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
        gc4 gc4Var = (gc4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            gc4Var.f399792d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            gc4Var.f399793e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        gc4Var.f399794f = aVar3.g(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public JSONObject toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f399792d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "channel", numValueOf, false);
            eVar.d(jSONObject, "mobile", this.f399793e, false);
            eVar.d(jSONObject, "carrier_type", Integer.valueOf(this.f399794f), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
