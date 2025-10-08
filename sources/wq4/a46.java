package wq4;

import org.json.JSONObject;

/* loaded from: classes2.dex */
public class a46 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f394433d;

    /* renamed from: e, reason: collision with root package name */
    public String f394434e;

    /* renamed from: f, reason: collision with root package name */
    public String f394435f;

    /* renamed from: g, reason: collision with root package name */
    public String f394436g;

    /* renamed from: h, reason: collision with root package name */
    public String f394437h;

    /* renamed from: i, reason: collision with root package name */
    public String f394438i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a46)) {
            return false;
        }
        a46 a46Var = (a46) fVar;
        return oy0.f.a(this.f394433d, a46Var.f394433d) && oy0.f.a(this.f394434e, a46Var.f394434e) && oy0.f.a(this.f394435f, a46Var.f394435f) && oy0.f.a(this.f394436g, a46Var.f394436g) && oy0.f.a(this.f394437h, a46Var.f394437h) && oy0.f.a(this.f394438i, a46Var.f394438i);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0066  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r9) {
        /*
            r8 = this;
            if (r9 == 0) goto Lad
            java.lang.String r0 = ""
            if (r0 != r9) goto L8
            goto Lad
        L8:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> Lad
            r0.<init>(r9)     // Catch: java.lang.Exception -> Lad
            java.util.Iterator r9 = r0.keys()     // Catch: java.lang.Exception -> Lad
        L11:
            boolean r1 = r9.hasNext()     // Catch: java.lang.Exception -> Lad
            if (r1 == 0) goto Lad
            java.lang.Object r1 = r9.next()     // Catch: java.lang.Exception -> Lad
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> Lad
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> Lad
            r3 = 5
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 1
            switch(r2) {
                case -2090050568: goto L5c;
                case -1878095475: goto L52;
                case -1715118778: goto L48;
                case -234567699: goto L3e;
                case 1537828116: goto L34;
                case 1638765110: goto L2a;
                default: goto L29;
            }     // Catch: java.lang.Exception -> Lad
        L29:
            goto L66
        L2a:
            java.lang.String r2 = "iconUrl"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Lad
            if (r2 == 0) goto L66
            r2 = r7
            goto L67
        L34:
            java.lang.String r2 = "iconDarkColor"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Lad
            if (r2 == 0) goto L66
            r2 = r3
            goto L67
        L3e:
            java.lang.String r2 = "lightColor"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Lad
            if (r2 == 0) goto L66
            r2 = r6
            goto L67
        L48:
            java.lang.String r2 = "iconLightColor"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Lad
            if (r2 == 0) goto L66
            r2 = r4
            goto L67
        L52:
            java.lang.String r2 = "darkColor"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Lad
            if (r2 == 0) goto L66
            r2 = r5
            goto L67
        L5c:
            java.lang.String r2 = "subTitle"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Lad
            if (r2 == 0) goto L66
            r2 = 0
            goto L67
        L66:
            r2 = -1
        L67:
            if (r2 == 0) goto La3
            if (r2 == r7) goto L99
            if (r2 == r6) goto L8f
            if (r2 == r5) goto L86
            if (r2 == r4) goto L7d
            if (r2 == r3) goto L74
            goto L11
        L74:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Lad
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> Lad
            r8.f394438i = r1     // Catch: java.lang.Exception -> Lad
            goto L11
        L7d:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Lad
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> Lad
            r8.f394437h = r1     // Catch: java.lang.Exception -> Lad
            goto L11
        L86:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Lad
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> Lad
            r8.f394436g = r1     // Catch: java.lang.Exception -> Lad
            goto L11
        L8f:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Lad
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> Lad
            r8.f394435f = r1     // Catch: java.lang.Exception -> Lad
            goto L11
        L99:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Lad
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> Lad
            r8.f394434e = r1     // Catch: java.lang.Exception -> Lad
            goto L11
        La3:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Lad
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> Lad
            r8.f394433d = r1     // Catch: java.lang.Exception -> Lad
            goto L11
        Lad:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.a46.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f394433d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f394434e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f394435f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f394436g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f394437h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f394438i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f394433d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f394434e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.f394435f;
            if (str9 != null) {
                iJ += gl5.a.j(3, str9);
            }
            String str10 = this.f394436g;
            if (str10 != null) {
                iJ += gl5.a.j(4, str10);
            }
            String str11 = this.f394437h;
            if (str11 != null) {
                iJ += gl5.a.j(5, str11);
            }
            String str12 = this.f394438i;
            return str12 != null ? iJ + gl5.a.j(6, str12) : iJ;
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
        a46 a46Var = (a46) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                a46Var.f394433d = aVar3.k(iIntValue);
                return 0;
            case 2:
                a46Var.f394434e = aVar3.k(iIntValue);
                return 0;
            case 3:
                a46Var.f394435f = aVar3.k(iIntValue);
                return 0;
            case 4:
                a46Var.f394436g = aVar3.k(iIntValue);
                return 0;
            case 5:
                a46Var.f394437h = aVar3.k(iIntValue);
                return 0;
            case 6:
                a46Var.f394438i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f394433d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "subTitle", str, true);
            eVar.d(jSONObject, "iconUrl", this.f394434e, true);
            eVar.d(jSONObject, "lightColor", this.f394435f, true);
            eVar.d(jSONObject, "darkColor", this.f394436g, true);
            eVar.d(jSONObject, "iconLightColor", this.f394437h, true);
            eVar.d(jSONObject, "iconDarkColor", this.f394438i, true);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
