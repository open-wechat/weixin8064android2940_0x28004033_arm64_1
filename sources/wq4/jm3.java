package wq4;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public class jm3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f402532d;

    /* renamed from: e, reason: collision with root package name */
    public String f402533e;

    /* renamed from: f, reason: collision with root package name */
    public String f402534f;

    /* renamed from: g, reason: collision with root package name */
    public String f402535g;

    /* renamed from: h, reason: collision with root package name */
    public long f402536h;

    /* renamed from: i, reason: collision with root package name */
    public long f402537i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jm3)) {
            return false;
        }
        jm3 jm3Var = (jm3) fVar;
        return oy0.f.a(this.f402532d, jm3Var.f402532d) && oy0.f.a(this.f402533e, jm3Var.f402533e) && oy0.f.a(this.f402534f, jm3Var.f402534f) && oy0.f.a(this.f402535g, jm3Var.f402535g) && oy0.f.a(Long.valueOf(this.f402536h), Long.valueOf(jm3Var.f402536h)) && oy0.f.a(Long.valueOf(this.f402537i), Long.valueOf(jm3Var.f402537i));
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
            if (r9 == 0) goto La9
            java.lang.String r0 = ""
            if (r0 != r9) goto L8
            goto La9
        L8:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> La9
            r0.<init>(r9)     // Catch: java.lang.Exception -> La9
            java.util.Iterator r9 = r0.keys()     // Catch: java.lang.Exception -> La9
        L11:
            boolean r1 = r9.hasNext()     // Catch: java.lang.Exception -> La9
            if (r1 == 0) goto La9
            java.lang.Object r1 = r9.next()     // Catch: java.lang.Exception -> La9
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> La9
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> La9
            r3 = 5
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 1
            switch(r2) {
                case -2129294769: goto L5c;
                case -1483401020: goto L52;
                case -1364966910: goto L48;
                case -892481550: goto L3e;
                case -684021848: goto L34;
                case 1123007459: goto L2a;
                default: goto L29;
            }     // Catch: java.lang.Exception -> La9
        L29:
            goto L66
        L2a:
            java.lang.String r2 = "downLoadId"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> La9
            if (r2 == 0) goto L66
            r2 = 0
            goto L67
        L34:
            java.lang.String r2 = "finishDownloadTime"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> La9
            if (r2 == 0) goto L66
            r2 = r3
            goto L67
        L3e:
            java.lang.String r2 = "status"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> La9
            if (r2 == 0) goto L66
            r2 = r5
            goto L67
        L48:
            java.lang.String r2 = "cdnUrl"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> La9
            if (r2 == 0) goto L66
            r2 = r7
            goto L67
        L52:
            java.lang.String r2 = "patchFilePatch"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> La9
            if (r2 == 0) goto L66
            r2 = r6
            goto L67
        L5c:
            java.lang.String r2 = "startTime"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> La9
            if (r2 == 0) goto L66
            r2 = r4
            goto L67
        L66:
            r2 = -1
        L67:
            if (r2 == 0) goto L9f
            if (r2 == r7) goto L95
            if (r2 == r6) goto L8b
            if (r2 == r5) goto L82
            if (r2 == r4) goto L7b
            if (r2 == r3) goto L74
            goto L11
        L74:
            long r1 = r0.optLong(r1)     // Catch: java.lang.Exception -> La9
            r8.f402537i = r1     // Catch: java.lang.Exception -> La9
            goto L11
        L7b:
            long r1 = r0.optLong(r1)     // Catch: java.lang.Exception -> La9
            r8.f402536h = r1     // Catch: java.lang.Exception -> La9
            goto L11
        L82:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> La9
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> La9
            r8.f402535g = r1     // Catch: java.lang.Exception -> La9
            goto L11
        L8b:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> La9
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> La9
            r8.f402534f = r1     // Catch: java.lang.Exception -> La9
            goto L11
        L95:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> La9
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> La9
            r8.f402533e = r1     // Catch: java.lang.Exception -> La9
            goto L11
        L9f:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> La9
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> La9
            r8.f402532d = r1     // Catch: java.lang.Exception -> La9
            goto L11
        La9:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.jm3.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f402532d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f402533e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f402534f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f402535g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.h(5, this.f402536h);
            aVar.h(6, this.f402537i);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f402532d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f402533e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f402534f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f402535g;
            if (str8 != null) {
                iJ += gl5.a.j(4, str8);
            }
            return iJ + gl5.a.h(5, this.f402536h) + gl5.a.h(6, this.f402537i);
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
        jm3 jm3Var = (jm3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                jm3Var.f402532d = aVar3.k(iIntValue);
                return 0;
            case 2:
                jm3Var.f402533e = aVar3.k(iIntValue);
                return 0;
            case 3:
                jm3Var.f402534f = aVar3.k(iIntValue);
                return 0;
            case 4:
                jm3Var.f402535g = aVar3.k(iIntValue);
                return 0;
            case 5:
                jm3Var.f402536h = aVar3.i(iIntValue);
                return 0;
            case 6:
                jm3Var.f402537i = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f402532d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "downLoadId", str, false);
            eVar.d(jSONObject, "cdnUrl", this.f402533e, false);
            eVar.d(jSONObject, "patchFilePatch", this.f402534f, false);
            eVar.d(jSONObject, "status", this.f402535g, false);
            eVar.d(jSONObject, "startTime", Long.valueOf(this.f402536h), false);
            eVar.d(jSONObject, "finishDownloadTime", Long.valueOf(this.f402537i), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
