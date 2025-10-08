package com.tencent.mm.plugin.appbrand.utils;

/* loaded from: classes6.dex */
public final class d5 {
    /* JADX WARN: Removed duplicated region for block: B:87:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(com.tencent.mm.plugin.appbrand.jsapi.l r6, java.lang.String r7, java.lang.String r8, int r9, com.tencent.mm.plugin.appbrand.utils.q2 r10) {
        /*
            java.lang.String r0 = "component"
            kotlin.jvm.internal.o.g(r6, r0)
            java.lang.String r0 = "path"
            kotlin.jvm.internal.o.g(r7, r0)
            java.lang.String r0 = "pathResolveListener"
            kotlin.jvm.internal.o.g(r10, r0)
            r0 = r9 & 1
            r1 = 0
            r2 = 1
            if (r2 != r0) goto L19
            r0 = r2
            goto L1a
        L19:
            r0 = r1
        L1a:
            java.lang.String r3 = "https://"
            java.lang.String r4 = "http://"
            if (r0 == 0) goto L2c
            boolean r0 = wk5.i0.w(r7, r4, r1)
            if (r0 != 0) goto L48
            boolean r0 = wk5.i0.w(r7, r3, r1)
            if (r0 != 0) goto L48
        L2c:
            r0 = r9 & 2
            r5 = 2
            if (r5 != r0) goto L33
            r0 = r2
            goto L34
        L33:
            r0 = r1
        L34:
            if (r0 == 0) goto L3f
            java.lang.String r0 = "wxfile://"
            boolean r0 = wk5.i0.w(r7, r0, r1)
            if (r0 != 0) goto L48
        L3f:
            r0 = 4
            r9 = r9 & r0
            if (r0 != r9) goto L45
            r9 = r2
            goto L46
        L45:
            r9 = r1
        L46:
            if (r9 == 0) goto L4a
        L48:
            r9 = r2
            goto L4b
        L4a:
            r9 = r1
        L4b:
            r0 = 0
            if (r9 != 0) goto L52
            r10.a(r0, r1)
            return
        L52:
            boolean r9 = wk5.i0.w(r7, r4, r1)
            if (r9 != 0) goto La4
            boolean r9 = wk5.i0.w(r7, r3, r1)
            if (r9 == 0) goto L5f
            goto La4
        L5f:
            com.tencent.mm.plugin.appbrand.appstorage.t1 r6 = r6.getFileSystem()
            if (r6 == 0) goto L70
            com.tencent.mm.vfs.r6 r6 = r6.getAbsoluteFile(r7)
            if (r6 == 0) goto L70
            java.lang.String r6 = r6.o()
            goto L71
        L70:
            r6 = r0
        L71:
            if (r6 == 0) goto L7c
            int r7 = r6.length()
            if (r7 != 0) goto L7a
            goto L7c
        L7a:
            r7 = r1
            goto L7d
        L7c:
            r7 = r2
        L7d:
            if (r7 == 0) goto L80
            goto L81
        L80:
            r0 = r6
        L81:
            if (r0 == 0) goto La0
            com.tencent.mm.vfs.r6 r6 = new com.tencent.mm.vfs.r6
            com.tencent.mm.vfs.z7 r7 = com.tencent.mm.vfs.z7.a(r0)
            r6.<init>(r7)
            java.lang.String r6 = r6.q()
            if (r6 == 0) goto L9c
            java.lang.String r7 = "_xdir"
            boolean r6 = wk5.i0.l(r6, r7, r1)
            if (r2 != r6) goto L9c
            r6 = r2
            goto L9d
        L9c:
            r6 = r1
        L9d:
            if (r6 == 0) goto La0
            r1 = r2
        La0:
            r10.a(r0, r1)
            return
        La4:
            com.tencent.mm.plugin.appbrand.utils.c5 r9 = new com.tencent.mm.plugin.appbrand.utils.c5
            r9.<init>(r10)
            com.tencent.mm.plugin.appbrand.utils.d0.c(r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.utils.d5.a(com.tencent.mm.plugin.appbrand.jsapi.l, java.lang.String, java.lang.String, int, com.tencent.mm.plugin.appbrand.utils.q2):void");
    }

    public static final void b(com.tencent.mm.plugin.appbrand.jsapi.l component, String path, String str, q2 pathResolveListener) {
        kotlin.jvm.internal.o.g(component, "component");
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(pathResolveListener, "pathResolveListener");
        a(component, path, str, 7, pathResolveListener);
    }
}
