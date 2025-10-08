package wq4;

/* loaded from: classes2.dex */
public class mo4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f405053d;

    /* renamed from: e, reason: collision with root package name */
    public String f405054e;

    /* renamed from: f, reason: collision with root package name */
    public String f405055f;

    /* renamed from: g, reason: collision with root package name */
    public String f405056g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mo4)) {
            return false;
        }
        mo4 mo4Var = (mo4) fVar;
        return oy0.f.a(Integer.valueOf(this.f405053d), Integer.valueOf(mo4Var.f405053d)) && oy0.f.a(this.f405054e, mo4Var.f405054e) && oy0.f.a(this.f405055f, mo4Var.f405055f) && oy0.f.a(this.f405056g, mo4Var.f405056g);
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
            if (r7 == 0) goto L82
            java.lang.String r0 = ""
            if (r0 != r7) goto L8
            goto L82
        L8:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L82
            r0.<init>(r7)     // Catch: java.lang.Exception -> L82
            java.util.Iterator r7 = r0.keys()     // Catch: java.lang.Exception -> L82
        L11:
            boolean r1 = r7.hasNext()     // Catch: java.lang.Exception -> L82
            if (r1 == 0) goto L82
            java.lang.Object r1 = r7.next()     // Catch: java.lang.Exception -> L82
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L82
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> L82
            r3 = 3
            r4 = 2
            r5 = 1
            switch(r2) {
                case 109254796: goto L46;
                case 1353942442: goto L3c;
                case 1804799183: goto L32;
                case 1988152982: goto L28;
                default: goto L27;
            }     // Catch: java.lang.Exception -> L82
        L27:
            goto L50
        L28:
            java.lang.String r2 = "finder_context"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L82
            if (r2 == 0) goto L50
            r2 = r3
            goto L51
        L32:
            java.lang.String r2 = "finder_username"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L82
            if (r2 == 0) goto L50
            r2 = r5
            goto L51
        L3c:
            java.lang.String r2 = "finder_joinlive_trace_buffer"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L82
            if (r2 == 0) goto L50
            r2 = r4
            goto L51
        L46:
            java.lang.String r2 = "scene"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L82
            if (r2 == 0) goto L50
            r2 = 0
            goto L51
        L50:
            r2 = -1
        L51:
            if (r2 == 0) goto L75
            if (r2 == r5) goto L6c
            if (r2 == r4) goto L63
            if (r2 == r3) goto L5a
            goto L11
        L5a:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L82
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L82
            r6.f405056g = r1     // Catch: java.lang.Exception -> L82
            goto L11
        L63:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L82
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L82
            r6.f405055f = r1     // Catch: java.lang.Exception -> L82
            goto L11
        L6c:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L82
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L82
            r6.f405054e = r1     // Catch: java.lang.Exception -> L82
            goto L11
        L75:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L82
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> L82
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> L82
            r6.f405053d = r1     // Catch: java.lang.Exception -> L82
            goto L11
        L82:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.mo4.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f405053d);
            String str = this.f405054e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f405055f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f405056g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f405053d) + 0;
            String str4 = this.f405054e;
            if (str4 != null) {
                iE += gl5.a.j(2, str4);
            }
            String str5 = this.f405055f;
            if (str5 != null) {
                iE += gl5.a.j(3, str5);
            }
            String str6 = this.f405056g;
            return str6 != null ? iE + gl5.a.j(4, str6) : iE;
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
        mo4 mo4Var = (mo4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            mo4Var.f405053d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            mo4Var.f405054e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            mo4Var.f405055f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        mo4Var.f405056g = aVar3.k(iIntValue);
        return 0;
    }
}
