package com.tencent.mm.matrix.test;

import android.content.BroadcastReceiver;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/matrix/test/PushKillerTest;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "plugin-performance_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class PushKillerTest extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public static final PushKillerTest f64838a = new PushKillerTest();

    private PushKillerTest() {
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0075  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onReceive(android.content.Context r9, android.content.Intent r10) {
        /*
            r8 = this;
            r9 = 0
            if (r10 == 0) goto L8
            java.lang.String r10 = r10.getAction()
            goto L9
        L8:
            r10 = r9
        L9:
            java.lang.String r0 = "com.tencent.matrix.kill.lru"
            boolean r10 = kotlin.jvm.internal.o.b(r10, r0)
            if (r10 == 0) goto Lbe
            boolean r10 = com.tencent.mm.sdk.platformtools.a3.s()
            if (r10 == 0) goto Lbe
            com.tencent.matrix.lifecycle.supervisor.d0 r10 = com.tencent.matrix.lifecycle.supervisor.d0.f34247k
            nl0.a r0 = nl0.a.f312641d
            r10.getClass()
            boolean r1 = com.tencent.matrix.lifecycle.supervisor.SupervisorService.f34218i
            com.tencent.matrix.lifecycle.supervisor.SupervisorService r1 = com.tencent.matrix.lifecycle.supervisor.SupervisorService.f34222p
            if (r1 == 0) goto Lbe
            r10.getClass()
            com.tencent.matrix.lifecycle.supervisor.j0 r10 = com.tencent.matrix.lifecycle.supervisor.d0.f34240d
            r2 = 0
            if (r10 == 0) goto Lb5
            boolean r10 = r10.f34257a
            r3 = 1
            if (r3 == r10) goto L33
            goto Lb5
        L33:
            boolean r10 = com.tencent.matrix.lifecycle.supervisor.SupervisorService.f34218i
            if (r10 == 0) goto Lad
            com.tencent.matrix.lifecycle.supervisor.SupervisorService r10 = com.tencent.matrix.lifecycle.supervisor.SupervisorService.f34222p
            if (r10 == 0) goto La5
            r1.f34227g = r0
            java.util.concurrent.ConcurrentLinkedQueue r10 = r1.b()
            java.util.Iterator r10 = r10.iterator()
        L45:
            boolean r4 = r10.hasNext()
            if (r4 == 0) goto L79
            java.lang.Object r4 = r10.next()
            r5 = r4
            com.tencent.matrix.lifecycle.supervisor.ProcessToken r5 = (com.tencent.matrix.lifecycle.supervisor.ProcessToken) r5
            java.lang.String r6 = r5.f34206f
            java.lang.String r7 = vi.m.b(r1)
            boolean r6 = kotlin.jvm.internal.o.b(r6, r7)
            r6 = r6 ^ r3
            if (r6 == 0) goto L75
            com.tencent.matrix.lifecycle.supervisor.d0 r6 = com.tencent.matrix.lifecycle.supervisor.d0.f34247k
            r6.getClass()
            com.tencent.matrix.lifecycle.supervisor.j0 r6 = com.tencent.matrix.lifecycle.supervisor.d0.f34240d
            kotlin.jvm.internal.o.d(r6)
            java.util.List r6 = r6.f34259c
            java.lang.String r5 = r5.f34206f
            boolean r5 = r6.contains(r5)
            if (r5 != 0) goto L75
            r5 = r3
            goto L76
        L75:
            r5 = r2
        L76:
            if (r5 == 0) goto L45
            goto L7a
        L79:
            r4 = r9
        L7a:
            com.tencent.matrix.lifecycle.supervisor.ProcessToken r4 = (com.tencent.matrix.lifecycle.supervisor.ProcessToken) r4
            if (r4 == 0) goto L97
            com.tencent.matrix.lifecycle.supervisor.v r9 = com.tencent.matrix.lifecycle.supervisor.v.f34296f
            com.tencent.matrix.lifecycle.supervisor.p r9 = r9.c()
            java.lang.String r10 = com.tencent.matrix.lifecycle.supervisor.SupervisorService.f34220n
            java.lang.String r0 = r4.f34206f
            int r1 = r4.f34205e
            java.util.concurrent.ConcurrentHashMap r2 = r9.c()
            com.tencent.matrix.lifecycle.supervisor.l r3 = new com.tencent.matrix.lifecycle.supervisor.l
            r3.<init>(r10, r0, r1)
            r9.b(r2, r3)
            goto Lbe
        L97:
            r10 = 4
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r1 = -1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.invoke(r10, r9, r1)
            goto Lbe
        La5:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "not initialized yet !"
            r9.<init>(r10)
            throw r9
        Lad:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "backgroundLruKill should only be called in supervisor"
            r9.<init>(r10)
            throw r9
        Lb5:
            java.lang.Object[] r9 = new java.lang.Object[r2]
            java.lang.String r10 = "Matrix.ProcessSupervisor.Service"
            java.lang.String r0 = "backgroundLruKill: supervisor was disabled"
            vi.j.b(r10, r0, r9)
        Lbe:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.matrix.test.PushKillerTest.onReceive(android.content.Context, android.content.Intent):void");
    }
}
