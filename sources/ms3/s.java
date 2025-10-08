package ms3;

/* loaded from: classes4.dex */
public final class s implements ls3.h {
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a0  */
    @Override // ls3.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(ls3.d r13, org.json.JSONObject r14) {
        /*
            r12 = this;
            java.lang.String r0 = "doAction"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiRequestPhoneNumber"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.lang.String r2 = "jsApiContext"
            kotlin.jvm.internal.o.g(r13, r2)
            java.lang.String r2 = "data"
            kotlin.jvm.internal.o.g(r14, r2)
            java.lang.String r2 = "requestName"
            java.lang.String r6 = r14.optString(r2)
            java.lang.String r2 = "requestIconUrl"
            java.lang.String r7 = r14.optString(r2)
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r2 = "name is "
            r14.<init>(r2)
            r14.append(r6)
            java.lang.String r2 = ", iconUrl is "
            r14.append(r2)
            r14.append(r7)
            java.lang.String r14 = r14.toString()
            java.lang.String r2 = "SnsAdForm.PhoneNumber"
            r3 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r14, r3)
            r14 = 0
            r4 = 1
            if (r6 == 0) goto L4a
            int r5 = r6.length()
            if (r5 != 0) goto L48
            goto L4a
        L48:
            r5 = r14
            goto L4b
        L4a:
            r5 = r4
        L4b:
            java.lang.String r8 = "the context is invalid!!!"
            java.lang.String r9 = "err_msg"
            java.lang.String r10 = "ret"
            java.lang.String r11 = "params error"
            if (r5 != 0) goto La0
            if (r7 == 0) goto L60
            int r5 = r7.length()
            if (r5 != 0) goto L61
        L60:
            r14 = r4
        L61:
            if (r14 == 0) goto L64
            goto La0
        L64:
            com.tencent.mm.plugin.sns.model.AdLandingPagesProxy r14 = com.tencent.mm.plugin.sns.model.AdLandingPagesProxy.getInstance()
            java.lang.String r5 = r14.getPhoneNumber()
            android.content.Context r14 = r13.c()
            boolean r4 = r14 instanceof androidx.fragment.app.FragmentActivity
            if (r4 == 0) goto L82
            rx3.d r3 = rx3.d.f350616a
            r4 = r14
            androidx.fragment.app.FragmentActivity r4 = (androidx.fragment.app.FragmentActivity) r4
            ms3.r r8 = new ms3.r
            r8.<init>(r13)
            r3.a(r4, r5, r6, r7, r8)
            goto Lb7
        L82:
            java.lang.String r14 = "the context is invalid!"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r14, r3)
            oh5.l r14 = new oh5.l
            java.lang.String r2 = "-4"
            r14.<init>(r10, r2)
            oh5.l r2 = new oh5.l
            r2.<init>(r9, r8)
            oh5.l[] r14 = new oh5.l[]{r14, r2}
            java.util.Map r14 = ph5.c1.k(r14)
            r13.a(r11, r14)
            goto Lb7
        La0:
            oh5.l r14 = new oh5.l
            java.lang.String r2 = "-1"
            r14.<init>(r10, r2)
            oh5.l r2 = new oh5.l
            r2.<init>(r9, r8)
            oh5.l[] r14 = new oh5.l[]{r14, r2}
            java.util.Map r14 = ph5.c1.k(r14)
            r13.a(r11, r14)
        Lb7:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ms3.s.a(ls3.d, org.json.JSONObject):void");
    }
}
