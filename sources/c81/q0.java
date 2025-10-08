package c81;

import android.os.Bundle;

/* loaded from: classes6.dex */
public final class q0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f20752d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.webview.permission.v f20753e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v0 f20754f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ gj4.m f20755g;

    public q0(Bundle bundle, com.tencent.mm.plugin.webview.permission.v vVar, v0 v0Var, gj4.m mVar) {
        this.f20752d = bundle;
        this.f20753e = vVar;
        this.f20754f = v0Var;
        this.f20755g = mVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0012  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r7 = this;
            c81.v0 r0 = r7.f20754f
            android.os.Bundle r1 = r7.f20752d
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L12
            java.lang.String r4 = "jsapi_preverify_fun_list"
            boolean r4 = r1.containsKey(r4)     // Catch: java.lang.Exception -> L39
            if (r4 != r2) goto L12
            r4 = r2
            goto L13
        L12:
            r4 = r3
        L13:
            com.tencent.mm.plugin.webview.permission.v r5 = r7.f20753e
            if (r4 == 0) goto L1e
            if (r5 != 0) goto L1a
            goto L1e
        L1a:
            r5.i(r1)     // Catch: java.lang.Exception -> L39
            goto L33
        L1e:
            java.lang.String r1 = r0.C1()     // Catch: java.lang.Exception -> L39
            java.lang.String r4 = "has JSAPI_CONTROL_BYTES wvPerm %b"
            java.lang.Object[] r6 = new java.lang.Object[r2]     // Catch: java.lang.Exception -> L39
            if (r5 == 0) goto L29
            goto L2a
        L29:
            r2 = r3
        L2a:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)     // Catch: java.lang.Exception -> L39
            r6[r3] = r2     // Catch: java.lang.Exception -> L39
            com.tencent.mm.sdk.platformtools.m2.e(r1, r4, r6)     // Catch: java.lang.Exception -> L39
        L33:
            gj4.m r1 = r7.f20755g     // Catch: java.lang.Exception -> L39
            r1.p()     // Catch: java.lang.Exception -> L39
            goto L51
        L39:
            r1 = move-exception
            java.lang.String r0 = r0.C1()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "stubCallback.callback(AC_ON_UPDATE_JSAPI_CONTROL_BYTES), exception:"
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.e(r0, r1, r2)
        L51:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: c81.q0.run():void");
    }
}
