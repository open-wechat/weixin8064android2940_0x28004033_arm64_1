package com.tencent.mm.magicbrush.plugin.scl.jsapi.touch;

import l23.b0;

/* loaded from: classes3.dex */
public final class f extends b0 {
    @Override // l23.c0
    public String f() {
        return "setGestureRects";
    }

    @Override // l23.c0
    public boolean n() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0088  */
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
            int r2 = r8.optInt(r2)
            java.lang.String r3 = "rects"
            java.lang.String r8 = r8.optString(r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "bizName:"
            r3.<init>(r4)
            r3.append(r0)
            java.lang.String r4 = ",canvasId:"
            r3.append(r4)
            r3.append(r2)
            java.lang.String r4 = ",frameSetId:"
            r3.append(r4)
            r3.append(r1)
            java.lang.String r4 = ", rects:"
            r3.append(r4)
            r3.append(r8)
            java.lang.String r3 = r3.toString()
            java.lang.String r4 = "MicroMsg.MBJsApiSetGestureRects"
            r5 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r4, r3, r5)
            if (r1 == 0) goto L54
            int r3 = r1.length()
            if (r3 != 0) goto L52
            goto L54
        L52:
            r3 = 0
            goto L55
        L54:
            r3 = 1
        L55:
            l23.z r6 = l23.x.f295370d
            if (r3 == 0) goto L6a
            java.lang.String r8 = "frameSetId is null"
            com.tencent.mm.sdk.platformtools.m2.e(r4, r8, r5)
            di5.l r0 = r7.r()
            l23.a0 r8 = r7.j(r6, r8)
            r0.invoke(r8)
            return
        L6a:
            l23.e r3 = r7.f295323a
            nk0.i r3 = (nk0.i) r3
            if (r3 == 0) goto L88
            kotlin.jvm.internal.o.d(r0)
            nk0.c0 r3 = (nk0.c0) r3
            j23.x r3 = r3.f312462e
            if (r3 == 0) goto L88
            p23.a1 r3 = (p23.a1) r3
            di5.l r3 = r3.f323780c
            java.lang.Object r0 = r3.invoke(r0)
            oh5.l r0 = (oh5.l) r0
            java.lang.Object r0 = r0.f319907d
            java.lang.String r0 = (java.lang.String) r0
            goto L89
        L88:
            r0 = r5
        L89:
            if (r0 == 0) goto La3
            com.tencent.mm.magicbrush.plugin.scl.jsapi.touch.MBJsApiSetGestureRects$IPCData r3 = new com.tencent.mm.magicbrush.plugin.scl.jsapi.touch.MBJsApiSetGestureRects$IPCData
            kotlin.jvm.internal.o.d(r1)
            kotlin.jvm.internal.o.d(r8)
            r3.<init>(r1, r2, r8)
            com.tencent.mm.magicbrush.plugin.scl.jsapi.touch.e r8 = new com.tencent.mm.magicbrush.plugin.scl.jsapi.touch.e
            r8.<init>(r7)
            java.lang.Class<com.tencent.mm.magicbrush.plugin.scl.jsapi.touch.d> r1 = com.tencent.mm.magicbrush.plugin.scl.jsapi.touch.d.class
            com.tencent.mm.ipcinvoker.extension.l.a(r0, r3, r1, r8)
            oh5.f0 r8 = oh5.f0.f319900a
            goto La4
        La3:
            r8 = r5
        La4:
            if (r8 != 0) goto Lb6
            java.lang.String r8 = "processName is null"
            com.tencent.mm.sdk.platformtools.m2.e(r4, r8, r5)
            di5.l r0 = r7.r()
            l23.a0 r8 = r7.j(r6, r8)
            r0.invoke(r8)
        Lb6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.magicbrush.plugin.scl.jsapi.touch.f.s(l23.a0):void");
    }
}
