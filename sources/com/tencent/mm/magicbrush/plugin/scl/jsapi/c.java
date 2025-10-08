package com.tencent.mm.magicbrush.plugin.scl.jsapi;

import l23.b0;

/* loaded from: classes3.dex */
public final class c extends b0 {
    @Override // l23.c0
    public String f() {
        return "setCanvasStatus";
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00b6  */
    @Override // l23.b0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void s(l23.a0 r8) {
        /*
            r7 = this;
            java.lang.String r0 = "data"
            kotlin.jvm.internal.o.g(r8, r0)
            java.lang.String r0 = "bizName"
            java.lang.String r0 = r8.optString(r0)
            java.lang.String r1 = "frameSetId"
            java.lang.String r1 = r8.optString(r1)
            java.lang.String r2 = "canvasId"
            int r8 = r8.optInt(r2)
            java.lang.String r2 = "MBJsApiSetCanvasStatus"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "canvasId:"
            r3.<init>(r4)
            r3.append(r8)
            java.lang.String r4 = ",frameSetId:"
            r3.append(r4)
            r3.append(r1)
            java.lang.String r3 = r3.toString()
            r4 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r3, r4)
            if (r1 == 0) goto L3e
            int r2 = r1.length()
            if (r2 != 0) goto L3c
            goto L3e
        L3c:
            r2 = 0
            goto L3f
        L3e:
            r2 = 1
        L3f:
            if (r2 != 0) goto Ld3
            l23.e r2 = r7.f295323a
            nk0.i r2 = (nk0.i) r2
            if (r2 == 0) goto Lb6
            kotlin.jvm.internal.o.d(r0)
            nk0.c0 r2 = (nk0.c0) r2
            java.lang.String r3 = "MicroMsg.MagicSclService"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "bindCanvasWithBiz "
            r5.<init>(r6)
            r5.append(r8)
            r6 = 32
            r5.append(r6)
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r5, r4)
            j23.x r3 = r2.f312462e
            if (r3 == 0) goto La3
            p23.a1 r3 = (p23.a1) r3
            monitor-enter(r3)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Throwable -> La0
            java.util.HashMap r6 = r3.f323786i     // Catch: java.lang.Throwable -> La0
            r6.put(r5, r0)     // Catch: java.lang.Throwable -> La0
            di5.l r5 = r3.f323781d     // Catch: java.lang.Throwable -> La0
            r5.invoke(r0)     // Catch: java.lang.Throwable -> La0
            java.util.HashMap r5 = r3.f323785h     // Catch: java.lang.Throwable -> La0
            java.lang.Integer r6 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Throwable -> La0
            java.lang.Object r5 = r5.get(r6)     // Catch: java.lang.Throwable -> La0
            java.util.List r5 = (java.util.List) r5     // Catch: java.lang.Throwable -> La0
            if (r5 == 0) goto L9e
            java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Throwable -> La0
        L8e:
            boolean r6 = r5.hasNext()     // Catch: java.lang.Throwable -> La0
            if (r6 == 0) goto L9e
            java.lang.Object r6 = r5.next()     // Catch: java.lang.Throwable -> La0
            java.lang.Runnable r6 = (java.lang.Runnable) r6     // Catch: java.lang.Throwable -> La0
            r6.run()     // Catch: java.lang.Throwable -> La0
            goto L8e
        L9e:
            monitor-exit(r3)
            goto La3
        La0:
            r8 = move-exception
            monitor-exit(r3)
            throw r8
        La3:
            j23.x r2 = r2.f312462e
            if (r2 == 0) goto Lb6
            p23.a1 r2 = (p23.a1) r2
            di5.l r2 = r2.f323780c
            java.lang.Object r0 = r2.invoke(r0)
            oh5.l r0 = (oh5.l) r0
            java.lang.Object r0 = r0.f319907d
            java.lang.String r0 = (java.lang.String) r0
            goto Lb7
        Lb6:
            r0 = r4
        Lb7:
            if (r0 == 0) goto Lc9
            com.tencent.mm.magicbrush.plugin.scl.jsapi.MBJsApiSetCanvasStatus$IPCData r2 = new com.tencent.mm.magicbrush.plugin.scl.jsapi.MBJsApiSetCanvasStatus$IPCData
            kotlin.jvm.internal.o.d(r1)
            r2.<init>(r1, r8)
            java.lang.Class<com.tencent.mm.magicbrush.plugin.scl.jsapi.b> r8 = com.tencent.mm.magicbrush.plugin.scl.jsapi.b.class
            com.tencent.mm.ipcinvoker.extension.l.a(r0, r2, r8, r4)
            oh5.f0 r8 = oh5.f0.f319900a
            goto Lca
        Lc9:
            r8 = r4
        Lca:
            if (r8 != 0) goto Ld3
            java.lang.String r8 = "MBJsApiSetCanvasStatus"
            java.lang.String r0 = "processName invalid"
            com.tencent.mm.sdk.platformtools.m2.s(r8, r0, r4)
        Ld3:
            di5.l r8 = r7.r()
            l23.a0 r0 = r7.k()
            r8.invoke(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.magicbrush.plugin.scl.jsapi.c.s(l23.a0):void");
    }
}
