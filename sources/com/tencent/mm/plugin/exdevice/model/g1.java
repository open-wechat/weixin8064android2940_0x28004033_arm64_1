package com.tencent.mm.plugin.exdevice.model;

/* loaded from: classes10.dex */
public class g1 implements b2 {

    /* renamed from: a */
    public final /* synthetic */ j1 f93362a;

    public g1(j1 j1Var) {
        this.f93362a = j1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    @Override // com.tencent.mm.plugin.exdevice.model.b2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(int r9, java.lang.Object... r10) throws org.json.JSONException {
        /*
            r8 = this;
            java.lang.String r0 = "MicroMsg.exdevice.ExdeviceWCLanSDKUtil"
            r1 = 13
            if (r9 != r1) goto L8a
            if (r10 == 0) goto L8a
            int r9 = r10.length
            r1 = 2
            if (r9 < r1) goto L8a
            r9 = 0
            r2 = r10[r9]
            boolean r3 = r2 instanceof java.lang.String
            if (r3 == 0) goto L8a
            r3 = 1
            r10 = r10[r3]
            boolean r4 = r10 instanceof java.lang.Integer
            if (r4 != 0) goto L1b
            goto L8a
        L1b:
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Integer r10 = (java.lang.Integer) r10
            int r10 = r10.intValue()
            r4 = 0
            java.lang.String r5 = new java.lang.String     // Catch: java.lang.Exception -> L3d
            r5.<init>(r2)     // Catch: java.lang.Exception -> L3d
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> L3d
            r2.<init>(r5)     // Catch: java.lang.Exception -> L3d
            java.lang.String r5 = "deviceId"
            java.lang.String r5 = r2.getString(r5)     // Catch: java.lang.Exception -> L3d
            java.lang.String r6 = "deviceType"
            java.lang.String r2 = r2.getString(r6)     // Catch: java.lang.Exception -> L3b
            goto L4c
        L3b:
            r2 = move-exception
            goto L3f
        L3d:
            r2 = move-exception
            r5 = r4
        L3f:
            java.lang.String r6 = ""
            java.lang.Object[] r7 = new java.lang.Object[r9]
            com.tencent.mm.sdk.platformtools.m2.n(r0, r2, r6, r7)
            java.lang.String r2 = "JSON decode failed in device ConnState notify callback"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r2, r4)
            r2 = r4
        L4c:
            com.tencent.mm.plugin.exdevice.model.j1 r6 = r8.f93362a
            if (r10 == r3) goto L5f
            r6.f93396m = r9
            java.util.HashMap r9 = r6.f93389f
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            r9.put(r5, r10)
            java.lang.String r9 = "device disconnect!"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r9, r4)
            goto L6d
        L5f:
            r6.f93396m = r1
            java.util.HashMap r9 = r6.f93389f
            java.lang.Boolean r10 = java.lang.Boolean.TRUE
            r9.put(r5, r10)
            java.lang.String r9 = "device connect!"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r9, r4)
        L6d:
            boolean r9 = r6.f93395l
            if (r9 == 0) goto L8a
            int r9 = r6.f93396m
            if (r9 != r1) goto L78
            r6.a(r3, r5)
        L78:
            com.tencent.mm.autogen.events.ExDeviceLanDeviceConnectStateEvent r9 = new com.tencent.mm.autogen.events.ExDeviceLanDeviceConnectStateEvent
            r9.<init>()
            dl.h6 r10 = r9.f51493g
            r10.f212996a = r5
            int r0 = r6.f93396m
            r10.f212997b = r0
            r10.f212998c = r2
            r9.e()
        L8a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.exdevice.model.g1.a(int, java.lang.Object[]):void");
    }
}
