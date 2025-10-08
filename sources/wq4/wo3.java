package wq4;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public class wo3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f413578d;

    /* renamed from: e, reason: collision with root package name */
    public String f413579e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wo3)) {
            return false;
        }
        wo3 wo3Var = (wo3) fVar;
        return oy0.f.a(this.f413578d, wo3Var.f413578d) && oy0.f.a(this.f413579e, wo3Var.f413579e);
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
            if (r6 == 0) goto L58
            java.lang.String r0 = ""
            if (r0 != r6) goto L7
            goto L58
        L7:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L58
            r0.<init>(r6)     // Catch: java.lang.Exception -> L58
            java.util.Iterator r6 = r0.keys()     // Catch: java.lang.Exception -> L58
        L10:
            boolean r1 = r6.hasNext()     // Catch: java.lang.Exception -> L58
            if (r1 == 0) goto L58
            java.lang.Object r1 = r6.next()     // Catch: java.lang.Exception -> L58
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L58
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> L58
            r3 = -1051122132(0xffffffffc159262c, float:-13.571819)
            r4 = 1
            if (r2 == r3) goto L36
            r3 = 18047616(0x1136280, float:2.7070306E-38)
            if (r2 == r3) goto L2c
            goto L40
        L2c:
            java.lang.String r2 = "icon_light_url"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L58
            if (r2 == 0) goto L40
            r2 = 0
            goto L41
        L36:
            java.lang.String r2 = "icon_dark_url"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L58
            if (r2 == 0) goto L40
            r2 = r4
            goto L41
        L40:
            r2 = -1
        L41:
            if (r2 == 0) goto L4f
            if (r2 == r4) goto L46
            goto L10
        L46:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L58
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L58
            r5.f413579e = r1     // Catch: java.lang.Exception -> L58
            goto L10
        L4f:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L58
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L58
            r5.f413578d = r1     // Catch: java.lang.Exception -> L58
            goto L10
        L58:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.wo3.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f413578d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f413579e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f413578d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f413579e;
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
        wo3 wo3Var = (wo3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            wo3Var.f413578d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        wo3Var.f413579e = aVar3.k(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f413578d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "icon_light_url", str, true);
            eVar.d(jSONObject, "icon_dark_url", this.f413579e, true);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
