package wq4;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public class i2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f401258d;

    /* renamed from: e, reason: collision with root package name */
    public String f401259e;

    /* renamed from: f, reason: collision with root package name */
    public String f401260f;

    /* renamed from: g, reason: collision with root package name */
    public String f401261g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i2)) {
            return false;
        }
        i2 i2Var = (i2) fVar;
        return oy0.f.a(this.f401258d, i2Var.f401258d) && oy0.f.a(this.f401259e, i2Var.f401259e) && oy0.f.a(this.f401260f, i2Var.f401260f) && oy0.f.a(this.f401261g, i2Var.f401261g);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0063  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r8) {
        /*
            r7 = this;
            if (r8 == 0) goto L91
            java.lang.String r0 = ""
            if (r0 != r8) goto L8
            goto L91
        L8:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L91
            r0.<init>(r8)     // Catch: java.lang.Exception -> L91
            java.util.Iterator r8 = r0.keys()     // Catch: java.lang.Exception -> L91
        L11:
            boolean r1 = r8.hasNext()     // Catch: java.lang.Exception -> L91
            if (r1 == 0) goto L91
            java.lang.Object r1 = r8.next()     // Catch: java.lang.Exception -> L91
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L91
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> L91
            r3 = 3241(0xca9, float:4.542E-42)
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == r3) goto L59
            r3 = 115861276(0x6e7e71c, float:8.7232127E-35)
            if (r2 == r3) goto L4e
            r3 = 115861428(0x6e7e7b4, float:8.7233E-35)
            if (r2 == r3) goto L43
            r3 = 115861812(0x6e7e934, float:8.7235204E-35)
            if (r2 == r3) goto L38
            goto L63
        L38:
            java.lang.String r2 = "zh_TW"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L91
            if (r2 == 0) goto L63
            r2 = r5
            goto L64
        L43:
            java.lang.String r2 = "zh_HK"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L91
            if (r2 == 0) goto L63
            r2 = r6
            goto L64
        L4e:
            java.lang.String r2 = "zh_CN"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L91
            if (r2 == 0) goto L63
            r2 = 0
            goto L64
        L59:
            java.lang.String r2 = "en"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L91
            if (r2 == 0) goto L63
            r2 = r4
            goto L64
        L63:
            r2 = -1
        L64:
            if (r2 == 0) goto L88
            if (r2 == r6) goto L7f
            if (r2 == r5) goto L76
            if (r2 == r4) goto L6d
            goto L11
        L6d:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L91
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L91
            r7.f401261g = r1     // Catch: java.lang.Exception -> L91
            goto L11
        L76:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L91
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L91
            r7.f401260f = r1     // Catch: java.lang.Exception -> L91
            goto L11
        L7f:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L91
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L91
            r7.f401259e = r1     // Catch: java.lang.Exception -> L91
            goto L11
        L88:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L91
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L91
            r7.f401258d = r1     // Catch: java.lang.Exception -> L91
            goto L11
        L91:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.i2.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f401258d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f401259e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f401260f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f401261g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f401258d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f401259e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f401260f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f401261g;
            return str8 != null ? iJ + gl5.a.j(4, str8) : iJ;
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
        i2 i2Var = (i2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            i2Var.f401258d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            i2Var.f401259e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            i2Var.f401260f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        i2Var.f401261g = aVar3.k(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f401258d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "zh_CN", str, false);
            eVar.d(jSONObject, "zh_HK", this.f401259e, false);
            eVar.d(jSONObject, "zh_TW", this.f401260f, false);
            eVar.d(jSONObject, "en", this.f401261g, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
