package wq4;

import org.json.JSONObject;

/* loaded from: classes2.dex */
public class y86 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f414999d;

    /* renamed from: e, reason: collision with root package name */
    public String f415000e;

    /* renamed from: f, reason: collision with root package name */
    public String f415001f;

    /* renamed from: g, reason: collision with root package name */
    public long f415002g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y86)) {
            return false;
        }
        y86 y86Var = (y86) fVar;
        return oy0.f.a(this.f414999d, y86Var.f414999d) && oy0.f.a(this.f415000e, y86Var.f415000e) && oy0.f.a(this.f415001f, y86Var.f415001f) && oy0.f.a(Long.valueOf(this.f415002g), Long.valueOf(y86Var.f415002g));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r7) {
        /*
            r6 = this;
            if (r7 == 0) goto L7c
            java.lang.String r0 = ""
            if (r0 != r7) goto L8
            goto L7c
        L8:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L7c
            r0.<init>(r7)     // Catch: java.lang.Exception -> L7c
            java.util.Iterator r7 = r0.keys()     // Catch: java.lang.Exception -> L7c
        L11:
            boolean r1 = r7.hasNext()     // Catch: java.lang.Exception -> L7c
            if (r1 == 0) goto L7c
            java.lang.Object r1 = r7.next()     // Catch: java.lang.Exception -> L7c
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L7c
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> L7c
            r3 = 3
            r4 = 2
            r5 = 1
            switch(r2) {
                case -265713450: goto L46;
                case 70690926: goto L3c;
                case 617736385: goto L32;
                case 2027875547: goto L28;
                default: goto L27;
            }     // Catch: java.lang.Exception -> L7c
        L27:
            goto L50
        L28:
            java.lang.String r2 = "logo_url"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L7c
            if (r2 == 0) goto L50
            r2 = r4
            goto L51
        L32:
            java.lang.String r2 = "finder_uin"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L7c
            if (r2 == 0) goto L50
            r2 = r3
            goto L51
        L3c:
            java.lang.String r2 = "nickname"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L7c
            if (r2 == 0) goto L50
            r2 = r5
            goto L51
        L46:
            java.lang.String r2 = "username"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L7c
            if (r2 == 0) goto L50
            r2 = 0
            goto L51
        L50:
            r2 = -1
        L51:
            if (r2 == 0) goto L73
            if (r2 == r5) goto L6a
            if (r2 == r4) goto L61
            if (r2 == r3) goto L5a
            goto L11
        L5a:
            long r1 = r0.optLong(r1)     // Catch: java.lang.Exception -> L7c
            r6.f415002g = r1     // Catch: java.lang.Exception -> L7c
            goto L11
        L61:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L7c
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L7c
            r6.f415001f = r1     // Catch: java.lang.Exception -> L7c
            goto L11
        L6a:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L7c
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L7c
            r6.f415000e = r1     // Catch: java.lang.Exception -> L7c
            goto L11
        L73:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L7c
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L7c
            r6.f414999d = r1     // Catch: java.lang.Exception -> L7c
            goto L11
        L7c:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.y86.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f414999d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f415000e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f415001f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.h(4, this.f415002g);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f414999d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f415000e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f415001f;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            return iJ + gl5.a.h(4, this.f415002g);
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
        y86 y86Var = (y86) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            y86Var.f414999d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            y86Var.f415000e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            y86Var.f415001f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        y86Var.f415002g = aVar3.i(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f414999d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, gl.d4.COL_USERNAME, str, true);
            eVar.d(jSONObject, "nickname", this.f415000e, true);
            eVar.d(jSONObject, "logo_url", this.f415001f, true);
            eVar.d(jSONObject, "finder_uin", Long.valueOf(this.f415002g), true);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
