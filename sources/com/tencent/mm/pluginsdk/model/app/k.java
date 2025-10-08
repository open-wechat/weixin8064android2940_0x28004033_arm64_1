package com.tencent.mm.pluginsdk.model.app;

import android.os.Looper;

/* loaded from: classes9.dex */
public class k extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a */
    public final /* synthetic */ l f178717a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, Looper looper) {
        super(looper);
        this.f178717a = lVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ac  */
    @Override // com.tencent.mm.sdk.platformtools.q3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void handleMessage(android.os.Message r9) throws java.io.IOException {
        /*
            r8 = this;
            java.lang.Object r9 = r9.obj
            com.tencent.mm.pluginsdk.model.app.l3 r9 = (com.tencent.mm.pluginsdk.model.app.l3) r9
            com.tencent.mm.pluginsdk.model.app.d3 r0 = new com.tencent.mm.pluginsdk.model.app.d3
            java.lang.String r1 = r9.f178732a
            int r2 = r9.f178733b
            r0.<init>(r1, r2)
            com.tencent.mm.pluginsdk.model.app.l r1 = r8.f178717a
            java.util.List r3 = r1.f178725b
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            boolean r3 = r3.contains(r0)
            r4 = 0
            if (r3 == 0) goto La2
            java.util.List r3 = r1.f178725b
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            r3.remove(r0)
            com.tencent.mm.pluginsdk.model.app.z r0 = qd3.p.sa()
            r0.getClass()
            r3 = 0
            java.lang.String r5 = r9.f178732a
            java.lang.String r6 = "MicroMsg.AppInfoStorage"
            if (r5 == 0) goto L92
            int r7 = r5.length()
            if (r7 == 0) goto L92
            byte[] r9 = r9.f178734c
            if (r9 == 0) goto L92
            int r7 = r9.length
            if (r7 != 0) goto L3d
            goto L92
        L3d:
            java.lang.String r2 = r0.O0(r5, r2)
            if (r2 != 0) goto L4a
            java.lang.String r9 = "saveIcon fail, iconPath is null"
            com.tencent.mm.sdk.platformtools.m2.e(r6, r9, r3)
            goto L98
        L4a:
            com.tencent.mm.vfs.r6 r7 = new com.tencent.mm.vfs.r6
            com.tencent.mm.vfs.z7 r2 = com.tencent.mm.vfs.z7.a(r2)
            r7.<init>(r2)
            boolean r2 = r7.m()
            if (r2 == 0) goto L5c
            r7.l()
        L5c:
            java.io.OutputStream r2 = com.tencent.mm.vfs.w6.I(r7)     // Catch: java.lang.Exception -> L6d
            r2.write(r9)     // Catch: java.lang.Exception -> L6b
            r2.close()     // Catch: java.lang.Exception -> L6b
            r0.doNotify(r5)     // Catch: java.lang.Exception -> L6b
            r9 = 1
            goto L99
        L6b:
            r9 = move-exception
            goto L6f
        L6d:
            r9 = move-exception
            r2 = r3
        L6f:
            java.lang.String r0 = ""
            java.lang.Object[] r5 = new java.lang.Object[r4]
            com.tencent.mm.sdk.platformtools.m2.n(r6, r9, r0, r5)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r5 = "saveIcon, exception, e = "
            r0.<init>(r5)
            java.lang.String r9 = r9.getMessage()
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r6, r9, r3)
            if (r2 == 0) goto L98
            r2.close()     // Catch: java.io.IOException -> L98
            goto L98
        L92:
            java.lang.String r9 = "saveIcon, invalid argument"
            com.tencent.mm.sdk.platformtools.m2.e(r6, r9, r3)
        L98:
            r9 = r4
        L99:
            if (r9 != 0) goto La2
            java.lang.String r9 = "MicroMsg.AppIconService"
            java.lang.String r0 = "handleMessage, saveIcon fail"
            com.tencent.mm.sdk.platformtools.m2.e(r9, r0, r3)
        La2:
            java.util.List r9 = r1.f178726c
            java.util.ArrayList r9 = (java.util.ArrayList) r9
            int r9 = r9.size()
            if (r9 <= 0) goto Lc3
            java.util.List r9 = r1.f178726c
            java.util.ArrayList r9 = (java.util.ArrayList) r9
            java.lang.Object r9 = r9.remove(r4)
            com.tencent.mm.pluginsdk.model.app.d3 r9 = (com.tencent.mm.pluginsdk.model.app.d3) r9
            boolean r0 = r1.b(r9)
            if (r0 == 0) goto La2
            java.util.List r0 = r1.f178725b
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r9)
        Lc3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.model.app.k.handleMessage(android.os.Message):void");
    }
}
