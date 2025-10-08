package wq4;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public class mu1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f405163d;

    /* renamed from: e, reason: collision with root package name */
    public int f405164e;

    /* renamed from: f, reason: collision with root package name */
    public String f405165f;

    /* renamed from: g, reason: collision with root package name */
    public String f405166g;

    /* renamed from: h, reason: collision with root package name */
    public String f405167h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mu1)) {
            return false;
        }
        mu1 mu1Var = (mu1) fVar;
        return oy0.f.a(this.f405163d, mu1Var.f405163d) && oy0.f.a(Integer.valueOf(this.f405164e), Integer.valueOf(mu1Var.f405164e)) && oy0.f.a(this.f405165f, mu1Var.f405165f) && oy0.f.a(this.f405166g, mu1Var.f405166g) && oy0.f.a(this.f405167h, mu1Var.f405167h);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r8) {
        /*
            r7 = this;
            if (r8 == 0) goto L99
            java.lang.String r0 = ""
            if (r0 != r8) goto L8
            goto L99
        L8:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L99
            r0.<init>(r8)     // Catch: java.lang.Exception -> L99
            java.util.Iterator r8 = r0.keys()     // Catch: java.lang.Exception -> L99
        L11:
            boolean r1 = r8.hasNext()     // Catch: java.lang.Exception -> L99
            if (r1 == 0) goto L99
            java.lang.Object r1 = r8.next()     // Catch: java.lang.Exception -> L99
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L99
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> L99
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            switch(r2) {
                case -791766351: goto L51;
                case 401088658: goto L47;
                case 732656960: goto L3d;
                case 1580530322: goto L33;
                case 1615403742: goto L29;
                default: goto L28;
            }     // Catch: java.lang.Exception -> L99
        L28:
            goto L5b
        L29:
            java.lang.String r2 = "alert_id"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L99
            if (r2 == 0) goto L5b
            r2 = 0
            goto L5c
        L33:
            java.lang.String r2 = "review_content"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L99
            if (r2 == 0) goto L5b
            r2 = r3
            goto L5c
        L3d:
            java.lang.String r2 = "alert_show_seconds"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L99
            if (r2 == 0) goto L5b
            r2 = r6
            goto L5c
        L47:
            java.lang.String r2 = "review_button_title"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L99
            if (r2 == 0) goto L5b
            r2 = r5
            goto L5c
        L51:
            java.lang.String r2 = "review_title"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L99
            if (r2 == 0) goto L5b
            r2 = r4
            goto L5c
        L5b:
            r2 = -1
        L5c:
            if (r2 == 0) goto L8f
            if (r2 == r6) goto L82
            if (r2 == r5) goto L79
            if (r2 == r4) goto L70
            if (r2 == r3) goto L67
            goto L11
        L67:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L99
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L99
            r7.f405167h = r1     // Catch: java.lang.Exception -> L99
            goto L11
        L70:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L99
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L99
            r7.f405166g = r1     // Catch: java.lang.Exception -> L99
            goto L11
        L79:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L99
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L99
            r7.f405165f = r1     // Catch: java.lang.Exception -> L99
            goto L11
        L82:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L99
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> L99
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> L99
            r7.f405164e = r1     // Catch: java.lang.Exception -> L99
            goto L11
        L8f:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L99
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L99
            r7.f405163d = r1     // Catch: java.lang.Exception -> L99
            goto L11
        L99:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.mu1.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f405163d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f405164e);
            String str2 = this.f405165f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f405166g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f405167h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f405163d;
            int iJ = (str5 != null ? 0 + gl5.a.j(1, str5) : 0) + gl5.a.e(2, this.f405164e);
            String str6 = this.f405165f;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            String str7 = this.f405166g;
            if (str7 != null) {
                iJ += gl5.a.j(4, str7);
            }
            String str8 = this.f405167h;
            return str8 != null ? iJ + gl5.a.j(5, str8) : iJ;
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
        mu1 mu1Var = (mu1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            mu1Var.f405163d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            mu1Var.f405164e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            mu1Var.f405165f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            mu1Var.f405166g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        mu1Var.f405167h = aVar3.k(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f405163d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "alert_id", str, true);
            eVar.d(jSONObject, "alert_show_seconds", Integer.valueOf(this.f405164e), true);
            eVar.d(jSONObject, "review_button_title", this.f405165f, true);
            eVar.d(jSONObject, "review_title", this.f405166g, true);
            eVar.d(jSONObject, "review_content", this.f405167h, true);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
