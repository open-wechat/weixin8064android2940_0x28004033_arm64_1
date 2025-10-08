package wq4;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public class va5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f412380d;

    /* renamed from: e, reason: collision with root package name */
    public int f412381e;

    /* renamed from: f, reason: collision with root package name */
    public int f412382f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof va5)) {
            return false;
        }
        va5 va5Var = (va5) fVar;
        return oy0.f.a(Integer.valueOf(this.f412380d), Integer.valueOf(va5Var.f412380d)) && oy0.f.a(Integer.valueOf(this.f412381e), Integer.valueOf(va5Var.f412381e)) && oy0.f.a(Integer.valueOf(this.f412382f), Integer.valueOf(va5Var.f412382f));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0051  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r7) {
        /*
            r6 = this;
            if (r7 == 0) goto L80
            java.lang.String r0 = ""
            if (r0 != r7) goto L8
            goto L80
        L8:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L80
            r0.<init>(r7)     // Catch: java.lang.Exception -> L80
            java.util.Iterator r7 = r0.keys()     // Catch: java.lang.Exception -> L80
        L11:
            boolean r1 = r7.hasNext()     // Catch: java.lang.Exception -> L80
            if (r1 == 0) goto L80
            java.lang.Object r1 = r7.next()     // Catch: java.lang.Exception -> L80
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L80
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> L80
            r3 = -175850537(0xfffffffff584bbd7, float:-3.3652003E32)
            r4 = 2
            r5 = 1
            if (r2 == r3) goto L47
            r3 = 747804969(0x2c929929, float:4.1665738E-12)
            if (r2 == r3) goto L3d
            r3 = 1635238684(0x6177c31c, float:2.856503E20)
            if (r2 == r3) goto L33
            goto L51
        L33:
            java.lang.String r2 = "thumbnail_position"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L80
            if (r2 == 0) goto L51
            r2 = r5
            goto L52
        L3d:
            java.lang.String r2 = "position"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L80
            if (r2 == 0) goto L51
            r2 = r4
            goto L52
        L47:
            java.lang.String r2 = "original_position"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L80
            if (r2 == 0) goto L51
            r2 = 0
            goto L52
        L51:
            r2 = -1
        L52:
            if (r2 == 0) goto L73
            if (r2 == r5) goto L66
            if (r2 == r4) goto L59
            goto L11
        L59:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L80
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> L80
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> L80
            r6.f412382f = r1     // Catch: java.lang.Exception -> L80
            goto L11
        L66:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L80
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> L80
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> L80
            r6.f412381e = r1     // Catch: java.lang.Exception -> L80
            goto L11
        L73:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L80
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> L80
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> L80
            r6.f412380d = r1     // Catch: java.lang.Exception -> L80
            goto L11
        L80:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.va5.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f412380d);
            aVar.e(2, this.f412381e);
            aVar.e(3, this.f412382f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f412380d) + 0 + gl5.a.e(2, this.f412381e) + gl5.a.e(3, this.f412382f);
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
        va5 va5Var = (va5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            va5Var.f412380d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            va5Var.f412381e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        va5Var.f412382f = aVar3.g(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f412380d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "original_position", numValueOf, true);
            eVar.d(jSONObject, "thumbnail_position", Integer.valueOf(this.f412381e), true);
            eVar.d(jSONObject, "position", Integer.valueOf(this.f412382f), true);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
