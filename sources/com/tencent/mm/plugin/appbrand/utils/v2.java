package com.tencent.mm.plugin.appbrand.utils;

/* loaded from: classes6.dex */
public abstract class v2 {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(java.lang.String r7, android.widget.ImageView r8, kotlin.coroutines.Continuation r9) {
        /*
            boolean r0 = r9 instanceof com.tencent.mm.plugin.appbrand.utils.s2
            if (r0 == 0) goto L13
            r0 = r9
            com.tencent.mm.plugin.appbrand.utils.s2 r0 = (com.tencent.mm.plugin.appbrand.utils.s2) r0
            int r1 = r0.f85304g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f85304g = r1
            goto L18
        L13:
            com.tencent.mm.plugin.appbrand.utils.s2 r0 = new com.tencent.mm.plugin.appbrand.utils.s2
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f85303f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f85304g
            oh5.f0 r3 = oh5.f0.f319900a
            java.lang.String r4 = "MicroMsg.AppBrand.IconAttacher"
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L3f
            if (r2 != r5) goto L37
            java.lang.Object r7 = r0.f85302e
            r8 = r7
            android.widget.ImageView r8 = (android.widget.ImageView) r8
            java.lang.Object r7 = r0.f85301d
            java.lang.String r7 = (java.lang.String) r7
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.io.IOException -> L35
            goto L78
        L35:
            r7 = move-exception
            goto L8e
        L37:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3f:
            kotlin.ResultKt.throwOnFailure(r9)
            if (r8 != 0) goto L4a
            java.lang.String r7 = "attachTo, imageView is null"
            com.tencent.mm.sdk.platformtools.m2.s(r4, r7, r6)
            return r3
        L4a:
            r8.setTag(r7)
            r0.f85301d = r7     // Catch: java.io.IOException -> L35
            r0.f85302e = r8     // Catch: java.io.IOException -> L35
            r0.f85304g = r5     // Catch: java.io.IOException -> L35
            kotlinx.coroutines.r r9 = new kotlinx.coroutines.r     // Catch: java.io.IOException -> L35
            kotlin.coroutines.Continuation r0 = uh5.f.b(r0)     // Catch: java.io.IOException -> L35
            r9.<init>(r0, r5)     // Catch: java.io.IOException -> L35
            r9.j()     // Catch: java.io.IOException -> L35
            com.tencent.mm.plugin.appbrand.utils.u2 r0 = new com.tencent.mm.plugin.appbrand.utils.u2     // Catch: java.io.IOException -> L35
            r0.<init>(r7, r9)     // Catch: java.io.IOException -> L35
            wt0.b r2 = wt0.d0.f417016a     // Catch: java.io.IOException -> L35
            r2.m(r0, r7, r6)     // Catch: java.io.IOException -> L35
            com.tencent.mm.plugin.appbrand.utils.t2 r2 = new com.tencent.mm.plugin.appbrand.utils.t2     // Catch: java.io.IOException -> L35
            r2.<init>(r0)     // Catch: java.io.IOException -> L35
            r9.l(r2)     // Catch: java.io.IOException -> L35
            java.lang.Object r9 = r9.i()     // Catch: java.io.IOException -> L35
            if (r9 != r1) goto L78
            return r1
        L78:
            android.graphics.Bitmap r9 = (android.graphics.Bitmap) r9     // Catch: java.io.IOException -> L35
            java.lang.Object r0 = r8.getTag()     // Catch: java.io.IOException -> L35
            boolean r7 = kotlin.jvm.internal.o.b(r7, r0)     // Catch: java.io.IOException -> L35
            if (r7 == 0) goto L88
            r8.setImageBitmap(r9)     // Catch: java.io.IOException -> L35
            goto L9f
        L88:
            java.lang.String r7 = "attachTo, imageView already reused"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r7, r6)     // Catch: java.io.IOException -> L35
            goto L9f
        L8e:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "attachTo, loadIcon fail since "
            r8.<init>(r9)
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            com.tencent.mm.sdk.platformtools.m2.s(r4, r7, r6)
        L9f:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.utils.v2.a(java.lang.String, android.widget.ImageView, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
