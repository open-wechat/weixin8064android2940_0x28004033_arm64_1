package wq4;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public class d2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f396975d;

    /* renamed from: e, reason: collision with root package name */
    public int f396976e;

    /* renamed from: f, reason: collision with root package name */
    public int f396977f;

    /* renamed from: g, reason: collision with root package name */
    public int f396978g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d2)) {
            return false;
        }
        d2 d2Var = (d2) fVar;
        return oy0.f.a(Integer.valueOf(this.f396975d), Integer.valueOf(d2Var.f396975d)) && oy0.f.a(Integer.valueOf(this.f396976e), Integer.valueOf(d2Var.f396976e)) && oy0.f.a(Integer.valueOf(this.f396977f), Integer.valueOf(d2Var.f396977f)) && oy0.f.a(Integer.valueOf(this.f396978g), Integer.valueOf(d2Var.f396978g));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0051  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r7) {
        /*
            r6 = this;
            if (r7 == 0) goto L8f
            java.lang.String r0 = ""
            if (r0 != r7) goto L8
            goto L8f
        L8:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L8f
            r0.<init>(r7)     // Catch: java.lang.Exception -> L8f
            java.util.Iterator r7 = r0.keys()     // Catch: java.lang.Exception -> L8f
        L11:
            boolean r1 = r7.hasNext()     // Catch: java.lang.Exception -> L8f
            if (r1 == 0) goto L8f
            java.lang.Object r1 = r7.next()     // Catch: java.lang.Exception -> L8f
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L8f
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> L8f
            r3 = 3
            r4 = 2
            r5 = 1
            switch(r2) {
                case -1302045062: goto L47;
                case -1063571914: goto L3c;
                case -183470359: goto L32;
                case 1098450716: goto L28;
                default: goto L27;
            }     // Catch: java.lang.Exception -> L8f
        L27:
            goto L51
        L28:
            java.lang.String r2 = "downArrowColor"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L8f
            if (r2 == 0) goto L51
            r2 = r4
            goto L52
        L32:
            java.lang.String r2 = "dynamicBgLayoutId"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L8f
            if (r2 == 0) goto L51
            r2 = 0
            goto L52
        L3c:
            java.lang.String r2 = "textColor"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L8f
            if (r2 == 0) goto L51
            r2 = r5
            goto L52
        L47:
            java.lang.String r2 = "closeIncoColor"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L8f
            if (r2 == 0) goto L51
            r2 = r3
            goto L52
        L51:
            r2 = -1
        L52:
            if (r2 == 0) goto L82
            if (r2 == r5) goto L75
            if (r2 == r4) goto L68
            if (r2 == r3) goto L5b
            goto L11
        L5b:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L8f
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> L8f
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> L8f
            r6.f396978g = r1     // Catch: java.lang.Exception -> L8f
            goto L11
        L68:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L8f
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> L8f
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> L8f
            r6.f396977f = r1     // Catch: java.lang.Exception -> L8f
            goto L11
        L75:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L8f
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> L8f
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> L8f
            r6.f396976e = r1     // Catch: java.lang.Exception -> L8f
            goto L11
        L82:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L8f
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> L8f
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> L8f
            r6.f396975d = r1     // Catch: java.lang.Exception -> L8f
            goto L11
        L8f:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.d2.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f396975d);
            aVar.e(2, this.f396976e);
            aVar.e(3, this.f396977f);
            aVar.e(4, this.f396978g);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f396975d) + 0 + gl5.a.e(2, this.f396976e) + gl5.a.e(3, this.f396977f) + gl5.a.e(4, this.f396978g);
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
        d2 d2Var = (d2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            d2Var.f396975d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            d2Var.f396976e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            d2Var.f396977f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        d2Var.f396978g = aVar3.g(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f396975d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "dynamicBgLayoutId", numValueOf, false);
            eVar.d(jSONObject, "textColor", Integer.valueOf(this.f396976e), false);
            eVar.d(jSONObject, "downArrowColor", Integer.valueOf(this.f396977f), false);
            eVar.d(jSONObject, "closeIncoColor", Integer.valueOf(this.f396978g), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
