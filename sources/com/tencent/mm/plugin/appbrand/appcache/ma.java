package com.tencent.mm.plugin.appbrand.appcache;

/* loaded from: classes4.dex */
public final class ma extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ na f71281d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ la f71282e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ma(na naVar, la laVar) {
        super(0);
        this.f71281d = naVar;
        this.f71282e = laVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003f  */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() throws java.lang.IllegalAccessException, java.io.IOException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "select count(*) from "
            r0.<init>(r1)
            com.tencent.mm.plugin.appbrand.appcache.na r1 = r6.f71281d
            java.lang.String r2 = r1.getTableName()
            r0.append(r2)
            java.lang.String r2 = " where pluginAppID=? and pluginAppVersion=?"
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.plugin.appbrand.appcache.la r2 = r6.f71282e
            java.lang.String r3 = r2.field_pluginAppID
            int r4 = r2.field_pluginAppVersion
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.String[] r3 = new java.lang.String[]{r3, r4}
            ht4.i0 r4 = r1.f71292e
            android.database.Cursor r0 = r4.j(r0, r3)
            r3 = 0
            if (r0 == 0) goto L4c
            boolean r4 = r0.moveToFirst()     // Catch: java.lang.Throwable -> L45
            if (r4 == 0) goto L3f
            int r4 = r0.getInt(r3)     // Catch: java.lang.Throwable -> L45
            if (r4 <= 0) goto L3f
            r4 = 1
            goto L40
        L3f:
            r4 = r3
        L40:
            r5 = 0
            ai5.b.a(r0, r5)
            goto L4d
        L45:
            r1 = move-exception
            throw r1     // Catch: java.lang.Throwable -> L47
        L47:
            r2 = move-exception
            ai5.b.a(r0, r1)
            throw r2
        L4c:
            r4 = r3
        L4d:
            if (r4 == 0) goto L56
            java.lang.String[] r0 = new java.lang.String[r3]
            boolean r0 = r1.update(r2, r0)
            goto L5a
        L56:
            boolean r0 = r1.insert(r2)
        L5a:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appcache.ma.invoke():java.lang.Object");
    }
}
