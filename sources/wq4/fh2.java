package wq4;

import org.json.JSONObject;

/* loaded from: classes2.dex */
public class fh2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f399081d;

    /* renamed from: e, reason: collision with root package name */
    public int f399082e;

    /* renamed from: f, reason: collision with root package name */
    public int f399083f;

    /* renamed from: g, reason: collision with root package name */
    public int f399084g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fh2)) {
            return false;
        }
        fh2 fh2Var = (fh2) fVar;
        return oy0.f.a(Integer.valueOf(this.f399081d), Integer.valueOf(fh2Var.f399081d)) && oy0.f.a(Integer.valueOf(this.f399082e), Integer.valueOf(fh2Var.f399082e)) && oy0.f.a(Integer.valueOf(this.f399083f), Integer.valueOf(fh2Var.f399083f)) && oy0.f.a(Integer.valueOf(this.f399084g), Integer.valueOf(fh2Var.f399084g));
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
            if (r7 == 0) goto L8e
            java.lang.String r0 = ""
            if (r0 != r7) goto L8
            goto L8e
        L8:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L8e
            r0.<init>(r7)     // Catch: java.lang.Exception -> L8e
            java.util.Iterator r7 = r0.keys()     // Catch: java.lang.Exception -> L8e
        L11:
            boolean r1 = r7.hasNext()     // Catch: java.lang.Exception -> L8e
            if (r1 == 0) goto L8e
            java.lang.Object r1 = r7.next()     // Catch: java.lang.Exception -> L8e
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L8e
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> L8e
            r3 = 3
            r4 = 2
            r5 = 1
            switch(r2) {
                case -683514325: goto L46;
                case 203503683: goto L3c;
                case 585453120: goto L32;
                case 1558718385: goto L28;
                default: goto L27;
            }     // Catch: java.lang.Exception -> L8e
        L27:
            goto L50
        L28:
            java.lang.String r2 = "swipe_down_cnt"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L8e
            if (r2 == 0) goto L50
            r2 = 0
            goto L51
        L32:
            java.lang.String r2 = "before_finwatch_interval"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L8e
            if (r2 == 0) goto L50
            r2 = r3
            goto L51
        L3c:
            java.lang.String r2 = "quick_swipe_down_cnt"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L8e
            if (r2 == 0) goto L50
            r2 = r5
            goto L51
        L46:
            java.lang.String r2 = "quick_swipe_down_interval"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L8e
            if (r2 == 0) goto L50
            r2 = r4
            goto L51
        L50:
            r2 = -1
        L51:
            if (r2 == 0) goto L81
            if (r2 == r5) goto L74
            if (r2 == r4) goto L67
            if (r2 == r3) goto L5a
            goto L11
        L5a:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L8e
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> L8e
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> L8e
            r6.f399084g = r1     // Catch: java.lang.Exception -> L8e
            goto L11
        L67:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L8e
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> L8e
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> L8e
            r6.f399083f = r1     // Catch: java.lang.Exception -> L8e
            goto L11
        L74:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L8e
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> L8e
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> L8e
            r6.f399082e = r1     // Catch: java.lang.Exception -> L8e
            goto L11
        L81:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L8e
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> L8e
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> L8e
            r6.f399081d = r1     // Catch: java.lang.Exception -> L8e
            goto L11
        L8e:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.fh2.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f399081d);
            aVar.e(2, this.f399082e);
            aVar.e(3, this.f399083f);
            aVar.e(4, this.f399084g);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f399081d) + 0 + gl5.a.e(2, this.f399082e) + gl5.a.e(3, this.f399083f) + gl5.a.e(4, this.f399084g);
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
        fh2 fh2Var = (fh2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            fh2Var.f399081d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            fh2Var.f399082e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            fh2Var.f399083f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        fh2Var.f399084g = aVar3.g(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f399081d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "swipe_down_cnt", numValueOf, true);
            eVar.d(jSONObject, "quick_swipe_down_cnt", Integer.valueOf(this.f399082e), true);
            eVar.d(jSONObject, "quick_swipe_down_interval", Integer.valueOf(this.f399083f), true);
            eVar.d(jSONObject, "before_finwatch_interval", Integer.valueOf(this.f399084g), true);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
