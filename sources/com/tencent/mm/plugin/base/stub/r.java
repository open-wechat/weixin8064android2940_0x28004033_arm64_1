package com.tencent.mm.plugin.base.stub;

import com.tencent.mm.ui.uc;

/* loaded from: classes8.dex */
public final class r implements uc, oq4.k {
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ba A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00bb  */
    @Override // com.tencent.mm.ui.sc, oq4.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean b(android.content.Context r4, java.lang.String r5, android.content.Intent r6, int r7, com.tencent.mm.ui.o7 r8) {
        /*
            r3 = this;
            r7 = 1
            r8 = 0
            if (r5 == 0) goto Le
            java.lang.String r0 = ".ui.LauncherUI"
            boolean r5 = wk5.i0.l(r5, r0, r8)
            if (r5 != r7) goto Le
            r5 = r7
            goto Lf
        Le:
            r5 = r8
        Lf:
            if (r5 == 0) goto Lda
            boolean r5 = com.tencent.mm.plugin.base.stub.e0.f()
            if (r5 == 0) goto Lda
            if (r6 != 0) goto L1b
            goto Lda
        L1b:
            com.tencent.mm.app.x r5 = com.tencent.mm.app.x.INSTANCE
            boolean r5 = r5.f51246n
            if (r5 != 0) goto L34
            com.tencent.matrix.lifecycle.owners.ProcessUIStartedStateOwner r5 = com.tencent.matrix.lifecycle.owners.ProcessUIStartedStateOwner.INSTANCE
            boolean r5 = r5.isForeground()
            if (r5 != 0) goto L34
            com.tencent.matrix.lifecycle.owners.ProcessUIResumedStateOwner r5 = com.tencent.matrix.lifecycle.owners.ProcessUIResumedStateOwner.INSTANCE
            boolean r5 = r5.isForeground()
            if (r5 == 0) goto L32
            goto L34
        L32:
            r5 = r8
            goto L35
        L34:
            r5 = r7
        L35:
            if (r5 == 0) goto Lda
            java.lang.String r5 = "android.intent.action.MAIN"
            java.lang.String r0 = r6.getAction()
            boolean r5 = kotlin.jvm.internal.o.b(r5, r0)
            if (r5 == 0) goto Lda
            java.util.Set r5 = r6.getCategories()
            if (r5 != 0) goto L4b
            ph5.r0 r5 = ph5.r0.f327433d
        L4b:
            java.lang.String r6 = "android.intent.category.LAUNCHER"
            boolean r5 = r5.contains(r6)
            if (r5 == 0) goto Lda
            com.tencent.mm.ui.LauncherUI r5 = com.tencent.mm.ui.LauncherUI.getInstance()
            if (r5 != 0) goto L5a
            return r8
        L5a:
            if (r4 != 0) goto L5e
            android.content.Context r4 = com.tencent.mm.sdk.platformtools.a3.f181960a
        L5e:
            java.lang.Object r6 = u3.j.f369215a
            java.lang.Class<android.app.ActivityManager> r6 = android.app.ActivityManager.class
            java.lang.Object r4 = u3.f.b(r4, r6)
            android.app.ActivityManager r4 = (android.app.ActivityManager) r4
            if (r4 != 0) goto L6b
            return r8
        L6b:
            int r5 = r5.getTaskId()
            java.util.List r4 = r4.getAppTasks()
            if (r4 == 0) goto Lda
            java.util.Iterator r4 = r4.iterator()
        L79:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto Lda
            java.lang.Object r6 = r4.next()
            android.app.ActivityManager$AppTask r6 = (android.app.ActivityManager.AppTask) r6
            kotlin.jvm.internal.o.d(r6)
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            r2 = 0
            if (r0 < r1) goto L9c
            android.app.ActivityManager$RecentTaskInfo r0 = r6.getTaskInfo()
            if (r0 == 0) goto La9
            int r0 = r0.taskId
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto Laa
        L9c:
            android.app.ActivityManager$RecentTaskInfo r0 = r6.getTaskInfo()
            if (r0 == 0) goto La9
            int r0 = r0.id
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto Laa
        La9:
            r0 = r2
        Laa:
            if (r0 != 0) goto Lad
            goto L79
        Lad:
            int r0 = r0.intValue()
            if (r0 == r5) goto Lb4
            goto L79
        Lb4:
            android.app.ActivityManager$RecentTaskInfo r4 = r6.getTaskInfo()
            if (r4 != 0) goto Lbb
            return r8
        Lbb:
            android.content.ComponentName r4 = r4.topActivity
            if (r4 == 0) goto Lcf
            java.lang.String r4 = r4.getClassName()
            if (r4 == 0) goto Lcf
            java.lang.String r5 = ".base.stub.WXBizEntryActivity"
            boolean r4 = wk5.i0.l(r4, r5, r8)
            if (r4 != r7) goto Lcf
            r4 = r7
            goto Ld0
        Lcf:
            r4 = r8
        Ld0:
            if (r4 == 0) goto Lda
            java.lang.String r4 = "MicroMsg.WXBizEntryPluginInterceptor"
            java.lang.String r5 = "interrupt new LauncherUI creation because both WXBizEntryActivity and LauncherUI are in foreground task"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r5, r2)
            return r7
        Lda:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.base.stub.r.b(android.content.Context, java.lang.String, android.content.Intent, int, com.tencent.mm.ui.o7):boolean");
    }
}
