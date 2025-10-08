package wq4;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public class sl extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f409973d;

    /* renamed from: e, reason: collision with root package name */
    public long f409974e;

    /* renamed from: f, reason: collision with root package name */
    public long f409975f;

    /* renamed from: g, reason: collision with root package name */
    public long f409976g;

    /* renamed from: h, reason: collision with root package name */
    public String f409977h;

    /* renamed from: i, reason: collision with root package name */
    public long f409978i;

    /* renamed from: m, reason: collision with root package name */
    public long f409979m;

    /* renamed from: n, reason: collision with root package name */
    public long f409980n;

    /* renamed from: o, reason: collision with root package name */
    public long f409981o;

    /* renamed from: p, reason: collision with root package name */
    public long f409982p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sl)) {
            return false;
        }
        sl slVar = (sl) fVar;
        return oy0.f.a(Long.valueOf(this.f409973d), Long.valueOf(slVar.f409973d)) && oy0.f.a(Long.valueOf(this.f409974e), Long.valueOf(slVar.f409974e)) && oy0.f.a(Long.valueOf(this.f409975f), Long.valueOf(slVar.f409975f)) && oy0.f.a(Long.valueOf(this.f409976g), Long.valueOf(slVar.f409976g)) && oy0.f.a(this.f409977h, slVar.f409977h) && oy0.f.a(Long.valueOf(this.f409978i), Long.valueOf(slVar.f409978i)) && oy0.f.a(Long.valueOf(this.f409979m), Long.valueOf(slVar.f409979m)) && oy0.f.a(Long.valueOf(this.f409980n), Long.valueOf(slVar.f409980n)) && oy0.f.a(Long.valueOf(this.f409981o), Long.valueOf(slVar.f409981o)) && oy0.f.a(Long.valueOf(this.f409982p), Long.valueOf(slVar.f409982p));
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x008d  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r4) {
        /*
            r3 = this;
            if (r4 == 0) goto Le4
            java.lang.String r0 = ""
            if (r0 != r4) goto L8
            goto Le4
        L8:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> Le4
            r0.<init>(r4)     // Catch: java.lang.Exception -> Le4
            java.util.Iterator r4 = r0.keys()     // Catch: java.lang.Exception -> Le4
        L11:
            boolean r1 = r4.hasNext()     // Catch: java.lang.Exception -> Le4
            if (r1 == 0) goto Le4
            java.lang.Object r1 = r4.next()     // Catch: java.lang.Exception -> Le4
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> Le4
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> Le4
            switch(r2) {
                case -2129294769: goto L83;
                case -1556159969: goto L79;
                case -867717901: goto L6e;
                case -708751081: goto L64;
                case -579272421: goto L5a;
                case -295915613: goto L4f;
                case 5877095: goto L45;
                case 1109068661: goto L3b;
                case 1922277623: goto L30;
                case 2009367604: goto L26;
                default: goto L24;
            }     // Catch: java.lang.Exception -> Le4
        L24:
            goto L8d
        L26:
            java.lang.String r2 = "installCount"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Le4
            if (r2 == 0) goto L8d
            r2 = 3
            goto L8e
        L30:
            java.lang.String r2 = "startDownloadTime"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Le4
            if (r2 == 0) goto L8d
            r2 = 8
            goto L8e
        L3b:
            java.lang.String r2 = "downloadTime"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Le4
            if (r2 == 0) goto L8d
            r2 = 5
            goto L8e
        L45:
            java.lang.String r2 = "downloadCount"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Le4
            if (r2 == 0) goto L8d
            r2 = 0
            goto L8e
        L4f:
            java.lang.String r2 = "updateType"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Le4
            if (r2 == 0) goto L8d
            r2 = 4
            goto L8e
        L5a:
            java.lang.String r2 = "patchloadTime"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Le4
            if (r2 == 0) goto L8d
            r2 = 6
            goto L8e
        L64:
            java.lang.String r2 = "noticeCount"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Le4
            if (r2 == 0) goto L8d
            r2 = 1
            goto L8e
        L6e:
            java.lang.String r2 = "startPatchTime"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Le4
            if (r2 == 0) goto L8d
            r2 = 9
            goto L8e
        L79:
            java.lang.String r2 = "patchMergeCount"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Le4
            if (r2 == 0) goto L8d
            r2 = 2
            goto L8e
        L83:
            java.lang.String r2 = "startTime"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Le4
            if (r2 == 0) goto L8d
            r2 = 7
            goto L8e
        L8d:
            r2 = -1
        L8e:
            switch(r2) {
                case 0: goto Ldc;
                case 1: goto Ld4;
                case 2: goto Lcc;
                case 3: goto Lc4;
                case 4: goto Lba;
                case 5: goto Lb2;
                case 6: goto Laa;
                case 7: goto La2;
                case 8: goto L9a;
                case 9: goto L92;
                default: goto L91;
            }     // Catch: java.lang.Exception -> Le4
        L91:
            goto L11
        L92:
            long r1 = r0.optLong(r1)     // Catch: java.lang.Exception -> Le4
            r3.f409982p = r1     // Catch: java.lang.Exception -> Le4
            goto L11
        L9a:
            long r1 = r0.optLong(r1)     // Catch: java.lang.Exception -> Le4
            r3.f409981o = r1     // Catch: java.lang.Exception -> Le4
            goto L11
        La2:
            long r1 = r0.optLong(r1)     // Catch: java.lang.Exception -> Le4
            r3.f409980n = r1     // Catch: java.lang.Exception -> Le4
            goto L11
        Laa:
            long r1 = r0.optLong(r1)     // Catch: java.lang.Exception -> Le4
            r3.f409979m = r1     // Catch: java.lang.Exception -> Le4
            goto L11
        Lb2:
            long r1 = r0.optLong(r1)     // Catch: java.lang.Exception -> Le4
            r3.f409978i = r1     // Catch: java.lang.Exception -> Le4
            goto L11
        Lba:
            java.lang.Object r1 = r0.opt(r1)     // Catch: java.lang.Exception -> Le4
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> Le4
            r3.f409977h = r1     // Catch: java.lang.Exception -> Le4
            goto L11
        Lc4:
            long r1 = r0.optLong(r1)     // Catch: java.lang.Exception -> Le4
            r3.f409976g = r1     // Catch: java.lang.Exception -> Le4
            goto L11
        Lcc:
            long r1 = r0.optLong(r1)     // Catch: java.lang.Exception -> Le4
            r3.f409975f = r1     // Catch: java.lang.Exception -> Le4
            goto L11
        Ld4:
            long r1 = r0.optLong(r1)     // Catch: java.lang.Exception -> Le4
            r3.f409974e = r1     // Catch: java.lang.Exception -> Le4
            goto L11
        Ldc:
            long r1 = r0.optLong(r1)     // Catch: java.lang.Exception -> Le4
            r3.f409973d = r1     // Catch: java.lang.Exception -> Le4
            goto L11
        Le4:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.sl.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f409973d);
            aVar.h(2, this.f409974e);
            aVar.h(3, this.f409975f);
            aVar.h(4, this.f409976g);
            String str = this.f409977h;
            if (str != null) {
                aVar.j(5, str);
            }
            aVar.h(6, this.f409978i);
            aVar.h(7, this.f409979m);
            aVar.h(8, this.f409980n);
            aVar.h(9, this.f409981o);
            aVar.h(10, this.f409982p);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f409973d) + 0 + gl5.a.h(2, this.f409974e) + gl5.a.h(3, this.f409975f) + gl5.a.h(4, this.f409976g);
            String str2 = this.f409977h;
            if (str2 != null) {
                iH += gl5.a.j(5, str2);
            }
            return iH + gl5.a.h(6, this.f409978i) + gl5.a.h(7, this.f409979m) + gl5.a.h(8, this.f409980n) + gl5.a.h(9, this.f409981o) + gl5.a.h(10, this.f409982p);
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
        sl slVar = (sl) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                slVar.f409973d = aVar3.i(iIntValue);
                return 0;
            case 2:
                slVar.f409974e = aVar3.i(iIntValue);
                return 0;
            case 3:
                slVar.f409975f = aVar3.i(iIntValue);
                return 0;
            case 4:
                slVar.f409976g = aVar3.i(iIntValue);
                return 0;
            case 5:
                slVar.f409977h = aVar3.k(iIntValue);
                return 0;
            case 6:
                slVar.f409978i = aVar3.i(iIntValue);
                return 0;
            case 7:
                slVar.f409979m = aVar3.i(iIntValue);
                return 0;
            case 8:
                slVar.f409980n = aVar3.i(iIntValue);
                return 0;
            case 9:
                slVar.f409981o = aVar3.i(iIntValue);
                return 0;
            case 10:
                slVar.f409982p = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Long lValueOf = Long.valueOf(this.f409973d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "downloadCount", lValueOf, false);
            eVar.d(jSONObject, "noticeCount", Long.valueOf(this.f409974e), false);
            eVar.d(jSONObject, "patchMergeCount", Long.valueOf(this.f409975f), false);
            eVar.d(jSONObject, "installCount", Long.valueOf(this.f409976g), false);
            eVar.d(jSONObject, "updateType", this.f409977h, false);
            eVar.d(jSONObject, "downloadTime", Long.valueOf(this.f409978i), false);
            eVar.d(jSONObject, "patchloadTime", Long.valueOf(this.f409979m), false);
            eVar.d(jSONObject, "startTime", Long.valueOf(this.f409980n), false);
            eVar.d(jSONObject, "startDownloadTime", Long.valueOf(this.f409981o), false);
            eVar.d(jSONObject, "startPatchTime", Long.valueOf(this.f409982p), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
