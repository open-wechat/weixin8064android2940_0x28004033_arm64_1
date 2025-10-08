package com.tencent.mm.plugin.appbrand;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u00062\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u00002*\u0010\u0005\u001a&\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00040\u0004 \u0001*\u0012\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n\u00a2\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/RuntimeMigrateRestartHelper$MigrateRestartPreLaunchArgs;", "kotlin.jvm.PlatformType", "args", "Lcom/tencent/mm/ipcinvoker/r;", "Lcom/tencent/mm/plugin/appbrand/RuntimeMigrateRestartHelper$MigrateRestartPreLaunchResult;", "callback", "Loh5/f0;", "invoke", "(Lcom/tencent/mm/plugin/appbrand/RuntimeMigrateRestartHelper$MigrateRestartPreLaunchArgs;Lcom/tencent/mm/ipcinvoker/r;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class ke<InputType, ResultType> implements com.tencent.mm.ipcinvoker.i {

    /* renamed from: d, reason: collision with root package name */
    public static final ke f79212d = new ke();

    /* JADX WARN: Removed duplicated region for block: B:20:0x006c  */
    @Override // com.tencent.mm.ipcinvoker.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void invoke(java.lang.Object r9, com.tencent.mm.ipcinvoker.r r10) {
        /*
            r8 = this;
            com.tencent.mm.plugin.appbrand.RuntimeMigrateRestartHelper$MigrateRestartPreLaunchArgs r9 = (com.tencent.mm.plugin.appbrand.RuntimeMigrateRestartHelper$MigrateRestartPreLaunchArgs) r9
            java.lang.String r0 = r9.f70551d
            java.lang.Class<com.tencent.mm.plugin.appbrand.task.e> r1 = com.tencent.mm.plugin.appbrand.task.e.class
            bv4.m r1 = bv4.n0.c(r1)
            com.tencent.mm.plugin.appbrand.task.e r1 = (com.tencent.mm.plugin.appbrand.task.e) r1
            r2 = 0
            r3 = 0
            if (r1 == 0) goto L6c
            r4 = 1
            if (r0 == 0) goto L1c
            int r5 = r0.length()
            if (r5 != 0) goto L1a
            goto L1c
        L1a:
            r5 = r3
            goto L1d
        L1c:
            r5 = r4
        L1d:
            if (r5 == 0) goto L21
            r5 = r2
            goto L54
        L21:
            java.util.concurrent.ConcurrentHashMap r5 = r1.f83820d
            java.lang.Object r5 = r5.get(r0)
            com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel r5 = (com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel) r5
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "["
            r6.<init>(r7)
            int r1 = r1.hashCode()
            r6.append(r1)
            java.lang.String r1 = "]get(instanceId:"
            r6.append(r1)
            r6.append(r0)
            java.lang.String r1 = "), return?"
            r6.append(r1)
            if (r5 == 0) goto L47
            goto L48
        L47:
            r4 = r3
        L48:
            r6.append(r4)
            java.lang.String r1 = r6.toString()
            java.lang.String r4 = "MicroMsg.AppBrandLaunchParcelStoreService"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r1, r2)
        L54:
            if (r5 == 0) goto L6c
            android.os.Parcel r1 = android.os.Parcel.obtain()
            r1.setDataPosition(r3)
            r5.writeToParcel(r1, r3)
            r1.setDataPosition(r3)
            com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel r4 = new com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel
            r4.<init>(r1)
            r1.recycle()
            goto L71
        L6c:
            com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel r4 = new com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel
            r4.<init>()
        L71:
            java.lang.String r9 = r9.f70552e
            com.tencent.mm.plugin.appbrand.pe.a(r4, r0, r9)
            com.tencent.mm.plugin.appbrand.launching.AppBrandPreInitTask r9 = new com.tencent.mm.plugin.appbrand.launching.AppBrandPreInitTask
            com.tencent.mm.plugin.appbrand.je r0 = new com.tencent.mm.plugin.appbrand.je
            r0.<init>(r10)
            r9.<init>(r2, r4, r3, r0)
            r9.E()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.ke.invoke(java.lang.Object, com.tencent.mm.ipcinvoker.r):void");
    }
}
