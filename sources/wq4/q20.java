package wq4;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public class q20 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f407956d;

    /* renamed from: e, reason: collision with root package name */
    public String f407957e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q20)) {
            return false;
        }
        q20 q20Var = (q20) fVar;
        return oy0.f.a(this.f407956d, q20Var.f407956d) && oy0.f.a(this.f407957e, q20Var.f407957e);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0041  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r6) {
        /*
            r5 = this;
            if (r6 == 0) goto L59
            java.lang.String r0 = ""
            if (r0 != r6) goto L7
            goto L59
        L7:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L59
            r0.<init>(r6)     // Catch: java.lang.Exception -> L59
            java.util.Iterator r6 = r0.keys()     // Catch: java.lang.Exception -> L59
        L10:
            boolean r1 = r6.hasNext()     // Catch: java.lang.Exception -> L59
            if (r1 == 0) goto L59
            java.lang.Object r1 = r6.next()     // Catch: java.lang.Exception -> L59
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L59
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> L59
            r3 = 3075958(0x2eef76, float:4.310335E-39)
            r4 = 1
            if (r2 == r3) goto L37
            r3 = 102970646(0x6233516, float:3.0695894E-35)
            if (r2 == r3) goto L2c
            goto L41
        L2c:
            java.lang.String r2 = "light"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L59
            if (r2 == 0) goto L41
            r2 = 0
            goto L42
        L37:
            java.lang.String r2 = "dark"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L59
            if (r2 == 0) goto L41
            r2 = r4
            goto L42
        L41:
            r2 = -1
        L42:
            if (r2 == 0) goto L50
            if (r2 == r4) goto L47
            goto L10
        L47:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L59
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L59
            r5.f407957e = r1     // Catch: java.lang.Exception -> L59
            goto L10
        L50:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L59
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L59
            r5.f407956d = r1     // Catch: java.lang.Exception -> L59
            goto L10
        L59:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.q20.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f407956d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f407957e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f407956d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f407957e;
            return str4 != null ? iJ + gl5.a.j(2, str4) : iJ;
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
        q20 q20Var = (q20) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            q20Var.f407956d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        q20Var.f407957e = aVar3.k(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f407956d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "light", str, true);
            eVar.d(jSONObject, "dark", this.f407957e, true);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
