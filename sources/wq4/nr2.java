package wq4;

import org.json.JSONObject;

/* loaded from: classes2.dex */
public class nr2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f405943d;

    /* renamed from: e, reason: collision with root package name */
    public String f405944e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nr2)) {
            return false;
        }
        nr2 nr2Var = (nr2) fVar;
        return oy0.f.a(Integer.valueOf(this.f405943d), Integer.valueOf(nr2Var.f405943d)) && oy0.f.a(this.f405944e, nr2Var.f405944e);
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
            if (r6 == 0) goto L5c
            java.lang.String r0 = ""
            if (r0 != r6) goto L7
            goto L5c
        L7:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L5c
            r0.<init>(r6)     // Catch: java.lang.Exception -> L5c
            java.util.Iterator r6 = r0.keys()     // Catch: java.lang.Exception -> L5c
        L10:
            boolean r1 = r6.hasNext()     // Catch: java.lang.Exception -> L5c
            if (r1 == 0) goto L5c
            java.lang.Object r1 = r6.next()     // Catch: java.lang.Exception -> L5c
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L5c
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> L5c
            r3 = -609434638(0xffffffffdbacc3f2, float:-9.725828E16)
            r4 = 1
            if (r2 == r3) goto L36
            r3 = -86367474(0xfffffffffada230e, float:-5.6631585E35)
            if (r2 == r3) goto L2c
            goto L40
        L2c:
            java.lang.String r2 = "show_ext_info"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L5c
            if (r2 == 0) goto L40
            r2 = r4
            goto L41
        L36:
            java.lang.String r2 = "jumpPriority"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L5c
            if (r2 == 0) goto L40
            r2 = 0
            goto L41
        L40:
            r2 = -1
        L41:
            if (r2 == 0) goto L4f
            if (r2 == r4) goto L46
            goto L10
        L46:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L5c
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L5c
            r5.f405944e = r1     // Catch: java.lang.Exception -> L5c
            goto L10
        L4f:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L5c
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> L5c
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> L5c
            r5.f405943d = r1     // Catch: java.lang.Exception -> L5c
            goto L10
        L5c:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.nr2.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f405943d);
            String str = this.f405944e;
            if (str != null) {
                aVar.j(2, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f405943d) + 0;
            String str2 = this.f405944e;
            return str2 != null ? iE + gl5.a.j(2, str2) : iE;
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
        nr2 nr2Var = (nr2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            nr2Var.f405943d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        nr2Var.f405944e = aVar3.k(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f405943d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "jumpPriority", numValueOf, true);
            eVar.d(jSONObject, "show_ext_info", this.f405944e, true);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
