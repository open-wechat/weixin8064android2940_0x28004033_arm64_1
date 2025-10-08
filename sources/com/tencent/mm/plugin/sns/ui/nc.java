package com.tencent.mm.plugin.sns.ui;

/* loaded from: classes4.dex */
public class nc implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Object f160021d;

    /* renamed from: e */
    public final /* synthetic */ oc f160022e;

    public nc(oc ocVar, Object obj) {
        this.f160022e = ocVar;
        this.f160021d = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00b7  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() throws org.json.JSONException {
        /*
            r18 = this;
            r0 = r18
            java.lang.String r1 = "run"
            java.lang.String r2 = "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$5$1"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r1, r2)
            com.tencent.mm.plugin.sns.ui.oc r3 = r0.f160022e
            com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI r4 = r3.f160133a
            java.lang.String r4 = com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI.O6(r4)
            java.lang.String r5 = "access$2200"
            java.lang.String r6 = "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r5, r6)
            com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI r3 = r3.f160133a
            java.lang.String r7 = r3.E
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r6)
            java.lang.Object r7 = r0.f160021d
            java.lang.String r7 = (java.lang.String) r7
            java.lang.String r8 = "access$2300"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r8, r6)
            java.lang.String r9 = r3.f156995r1
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r8, r6)
            java.lang.String r8 = "access$2400"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r8, r6)
            java.lang.String r9 = r3.f156998s1
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r8, r6)
            java.lang.String r8 = "AdLandingPagesParseHelper"
            java.lang.String r9 = "the jsonObject is "
            java.lang.String r10 = "getADLandingPageInfosStrByDynamicDataUpdate"
            java.lang.String r11 = "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r10, r11)
            java.lang.String r12 = new java.lang.String
            r12.<init>(r4)
            r13 = 0
            org.json.JSONObject r14 = new org.json.JSONObject     // Catch: java.lang.Exception -> Lbd
            r14.<init>(r7)     // Catch: java.lang.Exception -> Lbd
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lbd
            r7.<init>(r9)     // Catch: java.lang.Exception -> Lbd
            java.lang.String r9 = r14.toString()     // Catch: java.lang.Exception -> Lbd
            r7.append(r9)     // Catch: java.lang.Exception -> Lbd
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Exception -> Lbd
            com.tencent.mm.sdk.platformtools.m2.j(r8, r7, r13)     // Catch: java.lang.Exception -> Lbd
            java.util.Iterator r7 = r14.keys()     // Catch: java.lang.Exception -> Lbd
        L66:
            boolean r9 = r7.hasNext()     // Catch: java.lang.Exception -> Lbd
            if (r9 == 0) goto Ld0
            java.lang.Object r9 = r7.next()     // Catch: java.lang.Exception -> Lbd
            if (r9 == 0) goto Lb7
            boolean r15 = r9 instanceof java.lang.String     // Catch: java.lang.Exception -> Lbd
            if (r15 == 0) goto Lb7
            java.lang.String r9 = (java.lang.String) r9     // Catch: java.lang.Exception -> Lbd
            java.lang.String r15 = r14.getString(r9)     // Catch: java.lang.Exception -> Lbd
            boolean r16 = com.tencent.mm.sdk.platformtools.x8.K0(r15)     // Catch: java.lang.Exception -> Lbd
            if (r16 != 0) goto Lb7
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lbd
            r13.<init>()     // Catch: java.lang.Exception -> Lbd
            r17 = r7
            java.lang.String r7 = "{{"
            r13.append(r7)     // Catch: java.lang.Exception -> Lbd
            r13.append(r9)     // Catch: java.lang.Exception -> Lbd
            java.lang.String r7 = "}}"
            r13.append(r7)     // Catch: java.lang.Exception -> Lbd
            java.lang.String r7 = r13.toString()     // Catch: java.lang.Exception -> Lbd
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lbd
            r9.<init>()     // Catch: java.lang.Exception -> Lbd
            java.lang.String r13 = "<![CDATA["
            r9.append(r13)     // Catch: java.lang.Exception -> Lbd
            r9.append(r15)     // Catch: java.lang.Exception -> Lbd
            java.lang.String r13 = "]]>"
            r9.append(r13)     // Catch: java.lang.Exception -> Lbd
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Exception -> Lbd
            java.lang.String r12 = r12.replace(r7, r9)     // Catch: java.lang.Exception -> Lbd
            goto Lb9
        Lb7:
            r17 = r7
        Lb9:
            r7 = r17
            r13 = 0
            goto L66
        Lbd:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r9 = "the json is parsed error : "
            r7.<init>(r9)
            r7.append(r4)
            java.lang.String r4 = r7.toString()
            r7 = 0
            com.tencent.mm.sdk.platformtools.m2.e(r8, r4, r7)
        Ld0:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r10, r11)
            mx3.x0 r4 = new mx3.x0
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r5, r6)
            java.lang.String r7 = r3.E
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r6)
            r4.<init>(r12, r7, r3)
            java.util.LinkedList r5 = r4.f307661a
            r3.f156970h = r5
            nx3.j0 r4 = r4.f307662b
            r3.f156973i = r4
            com.tencent.mm.plugin.sns.ui.mc r3 = new com.tencent.mm.plugin.sns.ui.mc
            r3.<init>(r0)
            com.tencent.mm.sdk.platformtools.x3.h(r3)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.nc.run():void");
    }
}
