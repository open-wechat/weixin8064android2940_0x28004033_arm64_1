package wq4;

import org.json.JSONObject;

/* loaded from: classes2.dex */
public class dt5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f397624d;

    /* renamed from: e, reason: collision with root package name */
    public String f397625e;

    /* renamed from: f, reason: collision with root package name */
    public String f397626f;

    /* renamed from: g, reason: collision with root package name */
    public int f397627g;

    /* renamed from: h, reason: collision with root package name */
    public String f397628h;

    /* renamed from: i, reason: collision with root package name */
    public String f397629i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dt5)) {
            return false;
        }
        dt5 dt5Var = (dt5) fVar;
        return oy0.f.a(this.f397624d, dt5Var.f397624d) && oy0.f.a(this.f397625e, dt5Var.f397625e) && oy0.f.a(this.f397626f, dt5Var.f397626f) && oy0.f.a(Integer.valueOf(this.f397627g), Integer.valueOf(dt5Var.f397627g)) && oy0.f.a(this.f397628h, dt5Var.f397628h) && oy0.f.a(this.f397629i, dt5Var.f397629i);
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
            if (r9 == 0) goto Lb2
            java.lang.String r0 = ""
            if (r0 != r9) goto L8
            goto Lb2
        L8:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> Lb2
            r0.<init>(r9)     // Catch: java.lang.Exception -> Lb2
            java.util.Iterator r9 = r0.keys()     // Catch: java.lang.Exception -> Lb2
        L11:
            boolean r1 = r9.hasNext()     // Catch: java.lang.Exception -> Lb2
            if (r1 == 0) goto Lb2
            java.lang.Object r1 = r9.next()     // Catch: java.lang.Exception -> Lb2
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> Lb2
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> Lb2
            r3 = 5
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 1
            switch(r2) {
                case -2115337775: goto L5c;
                case -1265068311: goto L52;
                case -737588055: goto L48;
                case -42298471: goto L3e;
                case 525697014: goto L34;
                case 808229970: goto L2a;
                default: goto L29;
            }     // Catch: java.lang.Exception -> Lb2
        L29:
            goto L66
        L2a:
            java.lang.String r2 = "main_title"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Lb2
            if (r2 == 0) goto L66
            r2 = 0
            goto L67
        L34:
            java.lang.String r2 = "show_second"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Lb2
            if (r2 == 0) goto L66
            r2 = r5
            goto L67
        L3e:
            java.lang.String r2 = "sub_title"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Lb2
            if (r2 == 0) goto L66
            r2 = r7
            goto L67
        L48:
            java.lang.String r2 = "icon_url"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Lb2
            if (r2 == 0) goto L66
            r2 = r6
            goto L67
        L52:
            java.lang.String r2 = "bg_color"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Lb2
            if (r2 == 0) goto L66
            r2 = r3
            goto L67
        L5c:
            java.lang.String r2 = "text_color"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Lb2
            if (r2 == 0) goto L66
            r2 = r4
            goto L67
        L66:
            r2 = -1
        L67:
            if (r2 == 0) goto La8
            if (r2 == r7) goto L9e
            if (r2 == r6) goto L94
            if (r2 == r5) goto L86
            if (r2 == r4) goto L7d
            if (r2 == r3) goto L74
            goto L11
        L74:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Lb2
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> Lb2
            r8.f397629i = r1     // Catch: java.lang.Exception -> Lb2
            goto L11
        L7d:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Lb2
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> Lb2
            r8.f397628h = r1     // Catch: java.lang.Exception -> Lb2
            goto L11
        L86:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Lb2
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> Lb2
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> Lb2
            r8.f397627g = r1     // Catch: java.lang.Exception -> Lb2
            goto L11
        L94:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Lb2
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> Lb2
            r8.f397626f = r1     // Catch: java.lang.Exception -> Lb2
            goto L11
        L9e:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Lb2
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> Lb2
            r8.f397625e = r1     // Catch: java.lang.Exception -> Lb2
            goto L11
        La8:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Lb2
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> Lb2
            r8.f397624d = r1     // Catch: java.lang.Exception -> Lb2
            goto L11
        Lb2:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.dt5.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f397624d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f397625e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f397626f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f397627g);
            String str4 = this.f397628h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f397629i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f397624d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f397625e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f397626f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            int iE = iJ + gl5.a.e(4, this.f397627g);
            String str9 = this.f397628h;
            if (str9 != null) {
                iE += gl5.a.j(5, str9);
            }
            String str10 = this.f397629i;
            return str10 != null ? iE + gl5.a.j(6, str10) : iE;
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
        dt5 dt5Var = (dt5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                dt5Var.f397624d = aVar3.k(iIntValue);
                return 0;
            case 2:
                dt5Var.f397625e = aVar3.k(iIntValue);
                return 0;
            case 3:
                dt5Var.f397626f = aVar3.k(iIntValue);
                return 0;
            case 4:
                dt5Var.f397627g = aVar3.g(iIntValue);
                return 0;
            case 5:
                dt5Var.f397628h = aVar3.k(iIntValue);
                return 0;
            case 6:
                dt5Var.f397629i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f397624d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "main_title", str, true);
            eVar.d(jSONObject, "sub_title", this.f397625e, true);
            eVar.d(jSONObject, "icon_url", this.f397626f, true);
            eVar.d(jSONObject, "show_second", Integer.valueOf(this.f397627g), true);
            eVar.d(jSONObject, "text_color", this.f397628h, true);
            eVar.d(jSONObject, "bg_color", this.f397629i, true);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
