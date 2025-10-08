package wq4;

/* loaded from: classes8.dex */
public class yb4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f415084d;

    /* renamed from: e, reason: collision with root package name */
    public int f415085e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yb4)) {
            return false;
        }
        yb4 yb4Var = (yb4) fVar;
        return oy0.f.a(this.f415084d, yb4Var.f415084d) && oy0.f.a(Integer.valueOf(this.f415085e), Integer.valueOf(yb4Var.f415085e));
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
            r3 = 93029116(0x58b82fc, float:1.3119613E-35)
            r4 = 1
            if (r2 == r3) goto L36
            r3 = 690766423(0x292c4257, float:3.8249213E-14)
            if (r2 == r3) goto L2c
            goto L40
        L2c:
            java.lang.String r2 = "open_scene"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L5c
            if (r2 == 0) goto L40
            r2 = r4
            goto L41
        L36:
            java.lang.String r2 = "appid"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> L5c
            if (r2 == 0) goto L40
            r2 = 0
            goto L41
        L40:
            r2 = -1
        L41:
            if (r2 == 0) goto L53
            if (r2 == r4) goto L46
            goto L10
        L46:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L5c
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> L5c
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> L5c
            r5.f415085e = r1     // Catch: java.lang.Exception -> L5c
            goto L10
        L53:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> L5c
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L5c
            r5.f415084d = r1     // Catch: java.lang.Exception -> L5c
            goto L10
        L5c:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.yb4.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f415084d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f415085e);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f415084d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f415085e);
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
        yb4 yb4Var = (yb4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            yb4Var.f415084d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        yb4Var.f415085e = aVar3.g(iIntValue);
        return 0;
    }
}
