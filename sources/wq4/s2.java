package wq4;

/* loaded from: classes4.dex */
public class s2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f409519d;

    /* renamed from: e, reason: collision with root package name */
    public long f409520e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s2)) {
            return false;
        }
        s2 s2Var = (s2) fVar;
        return oy0.f.a(Integer.valueOf(this.f409519d), Integer.valueOf(s2Var.f409519d)) && oy0.f.a(Long.valueOf(this.f409520e), Long.valueOf(s2Var.f409520e));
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
            if (r6 == 0) goto L5a
            java.lang.String r0 = ""
            if (r0 != r6) goto L7
            goto L5a
        L7:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L5a
            r0.<init>(r6)     // Catch: java.lang.Exception -> L5a
            java.util.Iterator r6 = r0.keys()     // Catch: java.lang.Exception -> L5a
        L10:
            boolean r1 = r6.hasNext()     // Catch: java.lang.Exception -> L5a
            if (r1 == 0) goto L5a
            java.lang.Object r1 = r6.next()     // Catch: java.lang.Exception -> L5a
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L5a
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> L5a
            r3 = -1361010320(0xffffffffaee0a170, float:-1.0215018E-10)
            r4 = 1
            if (r2 == r3) goto L36
            r3 = 96572(0x1793c, float:1.35326E-40)
            if (r2 == r3) goto L2c
            goto L40
        L2c:
            java.lang.String r2 = "aid"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L5a
            if (r2 == 0) goto L40
            r2 = r4
            goto L41
        L36:
            java.lang.String r2 = "ad_scene"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L5a
            if (r2 == 0) goto L40
            r2 = 0
            goto L41
        L40:
            r2 = -1
        L41:
            if (r2 == 0) goto L4d
            if (r2 == r4) goto L46
            goto L10
        L46:
            long r1 = r0.optLong(r1)     // Catch: java.lang.Exception -> L5a
            r5.f409520e = r1     // Catch: java.lang.Exception -> L5a
            goto L10
        L4d:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L5a
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> L5a
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> L5a
            r5.f409519d = r1     // Catch: java.lang.Exception -> L5a
            goto L10
        L5a:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.s2.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f409519d);
            aVar.h(2, this.f409520e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f409519d) + 0 + gl5.a.h(2, this.f409520e);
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
        s2 s2Var = (s2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            s2Var.f409519d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        s2Var.f409520e = aVar3.i(iIntValue);
        return 0;
    }
}
