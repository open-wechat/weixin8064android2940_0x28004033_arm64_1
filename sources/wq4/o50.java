package wq4;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public class o50 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f406302d;

    /* renamed from: e, reason: collision with root package name */
    public String f406303e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f406304f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f406305g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o50)) {
            return false;
        }
        o50 o50Var = (o50) fVar;
        return oy0.f.a(Boolean.valueOf(this.f406302d), Boolean.valueOf(o50Var.f406302d)) && oy0.f.a(this.f406303e, o50Var.f406303e) && oy0.f.a(Boolean.valueOf(this.f406304f), Boolean.valueOf(o50Var.f406304f)) && oy0.f.a(Boolean.valueOf(this.f406305g), Boolean.valueOf(o50Var.f406305g));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0053  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r7) {
        /*
            r6 = this;
            if (r7 == 0) goto L8d
            java.lang.String r0 = ""
            if (r0 != r7) goto L8
            goto L8d
        L8:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L8d
            r0.<init>(r7)     // Catch: java.lang.Exception -> L8d
            java.util.Iterator r7 = r0.keys()     // Catch: java.lang.Exception -> L8d
        L11:
            boolean r1 = r7.hasNext()     // Catch: java.lang.Exception -> L8d
            if (r1 == 0) goto L8d
            java.lang.Object r1 = r7.next()     // Catch: java.lang.Exception -> L8d
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L8d
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> L8d
            r3 = 3
            r4 = 2
            r5 = 1
            switch(r2) {
                case -1512045256: goto L48;
                case -265713450: goto L3d;
                case 1670500532: goto L33;
                case 2055135125: goto L28;
                default: goto L27;
            }     // Catch: java.lang.Exception -> L8d
        L27:
            goto L53
        L28:
            java.lang.String r2 = "use_client_avatar"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L8d
            if (r2 == 0) goto L53
            r2 = r3
            goto L54
        L33:
            java.lang.String r2 = "enable_client_thumbnail"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L8d
            if (r2 == 0) goto L53
            r2 = r4
            goto L54
        L3d:
            java.lang.String r2 = "username"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L8d
            if (r2 == 0) goto L53
            r2 = r5
            goto L54
        L48:
            java.lang.String r2 = "use_remark"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L8d
            if (r2 == 0) goto L53
            r2 = 0
            goto L54
        L53:
            r2 = -1
        L54:
            if (r2 == 0) goto L80
            if (r2 == r5) goto L77
            if (r2 == r4) goto L6a
            if (r2 == r3) goto L5d
            goto L11
        L5d:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L8d
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch: java.lang.Exception -> L8d
            boolean r1 = r1.booleanValue()     // Catch: java.lang.Exception -> L8d
            r6.f406305g = r1     // Catch: java.lang.Exception -> L8d
            goto L11
        L6a:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L8d
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch: java.lang.Exception -> L8d
            boolean r1 = r1.booleanValue()     // Catch: java.lang.Exception -> L8d
            r6.f406304f = r1     // Catch: java.lang.Exception -> L8d
            goto L11
        L77:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L8d
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L8d
            r6.f406303e = r1     // Catch: java.lang.Exception -> L8d
            goto L11
        L80:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L8d
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch: java.lang.Exception -> L8d
            boolean r1 = r1.booleanValue()     // Catch: java.lang.Exception -> L8d
            r6.f406302d = r1     // Catch: java.lang.Exception -> L8d
            goto L11
        L8d:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.o50.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f406302d);
            String str = this.f406303e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.a(3, this.f406304f);
            aVar.a(4, this.f406305g);
            return 0;
        }
        if (i16 == 1) {
            int iA = gl5.a.a(1, this.f406302d) + 0;
            String str2 = this.f406303e;
            if (str2 != null) {
                iA += gl5.a.j(2, str2);
            }
            return iA + gl5.a.a(3, this.f406304f) + gl5.a.a(4, this.f406305g);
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
        o50 o50Var = (o50) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            o50Var.f406302d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            o50Var.f406303e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            o50Var.f406304f = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        o50Var.f406305g = aVar3.c(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Boolean boolValueOf = Boolean.valueOf(this.f406302d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "use_remark", boolValueOf, true);
            eVar.d(jSONObject, gl.d4.COL_USERNAME, this.f406303e, true);
            eVar.d(jSONObject, "enable_client_thumbnail", Boolean.valueOf(this.f406304f), true);
            eVar.d(jSONObject, "use_client_avatar", Boolean.valueOf(this.f406305g), true);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
