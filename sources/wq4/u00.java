package wq4;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public class u00 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f411209d;

    /* renamed from: e, reason: collision with root package name */
    public int f411210e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u00)) {
            return false;
        }
        u00 u00Var = (u00) fVar;
        return oy0.f.a(Integer.valueOf(this.f411209d), Integer.valueOf(u00Var.f411209d)) && oy0.f.a(Integer.valueOf(this.f411210e), Integer.valueOf(u00Var.f411210e));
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
            if (r6 == 0) goto L60
            java.lang.String r0 = ""
            if (r0 != r6) goto L7
            goto L60
        L7:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L60
            r0.<init>(r6)     // Catch: java.lang.Exception -> L60
            java.util.Iterator r6 = r0.keys()     // Catch: java.lang.Exception -> L60
        L10:
            boolean r1 = r6.hasNext()     // Catch: java.lang.Exception -> L60
            if (r1 == 0) goto L60
            java.lang.Object r1 = r6.next()     // Catch: java.lang.Exception -> L60
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L60
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> L60
            r3 = -1220066020(0xffffffffb747451c, float:-1.1877415E-5)
            r4 = 1
            if (r2 == r3) goto L36
            r3 = 64241494(0x3d43f56, float:1.2474781E-36)
            if (r2 == r3) goto L2c
            goto L40
        L2c:
            java.lang.String r2 = "clear_tab_type"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L60
            if (r2 == 0) goto L40
            r2 = 0
            goto L41
        L36:
            java.lang.String r2 = "clear_ctrl_type"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L60
            if (r2 == 0) goto L40
            r2 = r4
            goto L41
        L40:
            r2 = -1
        L41:
            if (r2 == 0) goto L53
            if (r2 == r4) goto L46
            goto L10
        L46:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L60
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> L60
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> L60
            r5.f411210e = r1     // Catch: java.lang.Exception -> L60
            goto L10
        L53:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L60
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> L60
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> L60
            r5.f411209d = r1     // Catch: java.lang.Exception -> L60
            goto L10
        L60:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.u00.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f411209d);
            aVar.e(2, this.f411210e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f411209d) + 0 + gl5.a.e(2, this.f411210e);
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
        u00 u00Var = (u00) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            u00Var.f411209d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        u00Var.f411210e = aVar3.g(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f411209d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "clear_tab_type", numValueOf, true);
            eVar.d(jSONObject, "clear_ctrl_type", Integer.valueOf(this.f411210e), true);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
