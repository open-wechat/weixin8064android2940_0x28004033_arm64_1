package fk;

import java.util.ArrayList;

/* loaded from: classes8.dex */
public class h1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f229998d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f229999e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f230000f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q0 f230001g;

    public h1(q0 q0Var, j1 j1Var, ArrayList arrayList, String str) {
        this.f230001g = q0Var;
        this.f229998d = j1Var;
        this.f229999e = arrayList;
        this.f230000f = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003d  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() throws java.lang.Throwable {
        /*
            r8 = this;
            java.lang.String r0 = r8.f230000f
            java.util.ArrayList r1 = r8.f229999e
            fk.q0 r2 = r8.f230001g
            r3 = 0
            fk.j1 r4 = r8.f229998d
            if (r4 == 0) goto L45
            fk.k1 r5 = new fk.k1
            r5.<init>()
            long r6 = java.lang.System.currentTimeMillis()
            r5.f230023a = r6
            com.eclipsesource.mmv8.V8Context r2 = r2.e()     // Catch: java.lang.Throwable -> L2c com.eclipsesource.mmv8.V8RuntimeException -> L2e
            java.lang.Object r0 = r2.batchExecuteScripts(r1, r0, r5)     // Catch: java.lang.Throwable -> L2c com.eclipsesource.mmv8.V8RuntimeException -> L2e
            fk.k1.a(r5)
            if (r0 != 0) goto L24
            goto L28
        L24:
            java.lang.String r3 = r0.toString()
        L28:
            r4.a(r3, r5)
            goto L4c
        L2c:
            r0 = move-exception
            goto L36
        L2e:
            r0 = move-exception
            java.lang.String r1 = r0.getMessage()     // Catch: java.lang.Throwable -> L2c
            throw r0     // Catch: java.lang.Throwable -> L34
        L34:
            r0 = move-exception
            goto L37
        L36:
            r1 = r3
        L37:
            fk.k1.a(r5)
            if (r1 != 0) goto L3d
            goto L41
        L3d:
            java.lang.String r3 = r1.toString()
        L41:
            r4.a(r3, r5)
            throw r0
        L45:
            com.eclipsesource.mmv8.V8Context r2 = r2.e()
            r2.batchExecuteScripts(r1, r0, r3)
        L4c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: fk.h1.run():void");
    }
}
