package wq4;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public class kt5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f403441d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f403442e;

    /* renamed from: f, reason: collision with root package name */
    public int f403443f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kt5)) {
            return false;
        }
        kt5 kt5Var = (kt5) fVar;
        return oy0.f.a(Integer.valueOf(this.f403441d), Integer.valueOf(kt5Var.f403441d)) && oy0.f.a(this.f403442e, kt5Var.f403442e) && oy0.f.a(Integer.valueOf(this.f403443f), Integer.valueOf(kt5Var.f403443f));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0053  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r8) {
        /*
            r7 = this;
            if (r8 == 0) goto L8a
            java.lang.String r0 = ""
            if (r0 != r8) goto L8
            goto L8a
        L8:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L8a
            r0.<init>(r8)     // Catch: java.lang.Exception -> L8a
            java.util.Iterator r8 = r0.keys()     // Catch: java.lang.Exception -> L8a
        L11:
            boolean r1 = r8.hasNext()     // Catch: java.lang.Exception -> L8a
            if (r1 == 0) goto L8a
            java.lang.Object r1 = r8.next()     // Catch: java.lang.Exception -> L8a
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L8a
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> L8a
            r3 = -1729103808(0xffffffff98eff840, float:-6.203072E-24)
            r4 = 0
            r5 = 2
            r6 = 1
            if (r2 == r3) goto L48
            r3 = -1294637060(0xffffffffb2d567fc, float:-2.484375E-8)
            if (r2 == r3) goto L3e
            r3 = 414537277(0x18b5563d, float:4.687448E-24)
            if (r2 == r3) goto L34
            goto L53
        L34:
            java.lang.String r2 = "forbid_retry"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L8a
            if (r2 == 0) goto L53
            r2 = r5
            goto L54
        L3e:
            java.lang.String r2 = "errmsg"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L8a
            if (r2 == 0) goto L53
            r2 = r6
            goto L54
        L48:
            java.lang.String r2 = "logic_ret"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L8a
            if (r2 == 0) goto L53
            r2 = r4
            goto L54
        L53:
            r2 = -1
        L54:
            if (r2 == 0) goto L7d
            if (r2 == r6) goto L68
            if (r2 == r5) goto L5b
            goto L11
        L5b:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L8a
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> L8a
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> L8a
            r7.f403443f = r1     // Catch: java.lang.Exception -> L8a
            goto L11
        L68:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L8a
            boolean r2 = r1 instanceof java.lang.String     // Catch: java.lang.Exception -> L8a
            if (r2 == 0) goto L11
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L8a
            byte[] r1 = android.util.Base64.decode(r1, r4)     // Catch: java.lang.Exception -> L8a
            com.tencent.mm.protobuf.g r1 = com.tencent.mm.protobuf.g.b(r1)     // Catch: java.lang.Exception -> L8a
            r7.f403442e = r1     // Catch: java.lang.Exception -> L8a
            goto L11
        L7d:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L8a
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> L8a
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> L8a
            r7.f403441d = r1     // Catch: java.lang.Exception -> L8a
            goto L11
        L8a:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.kt5.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f403441d);
            com.tencent.mm.protobuf.g gVar = this.f403442e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            aVar.e(3, this.f403443f);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f403441d) + 0;
            com.tencent.mm.protobuf.g gVar2 = this.f403442e;
            if (gVar2 != null) {
                iE += gl5.a.b(2, gVar2);
            }
            return iE + gl5.a.e(3, this.f403443f);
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
        kt5 kt5Var = (kt5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            kt5Var.f403441d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            kt5Var.f403442e = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        kt5Var.f403443f = aVar3.g(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f403441d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "logic_ret", numValueOf, false);
            eVar.d(jSONObject, "errmsg", this.f403442e, false);
            eVar.d(jSONObject, "forbid_retry", Integer.valueOf(this.f403443f), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
