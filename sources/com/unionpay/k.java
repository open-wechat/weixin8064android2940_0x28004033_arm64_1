package com.unionpay;

/* loaded from: classes11.dex */
public final class k implements a0 {

    /* renamed from: a */
    public final /* synthetic */ UPPayWapActivity f204687a;

    public k(UPPayWapActivity uPPayWapActivity) {
        this.f204687a = uPPayWapActivity;
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0083  */
    @Override // com.unionpay.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(java.lang.String r13, com.unionpay.b0 r14) throws org.json.JSONException, android.content.pm.PackageManager.NameNotFoundException {
        /*
            r12 = this;
            java.lang.String r0 = "1"
            r1 = 0
            org.json.JSONArray r2 = new org.json.JSONArray     // Catch: java.lang.Exception -> Lab
            r2.<init>(r13)     // Catch: java.lang.Exception -> Lab
            int r13 = r2.length()     // Catch: java.lang.Exception -> Lab
            if (r13 <= 0) goto L9c
            org.json.JSONObject r13 = new org.json.JSONObject     // Catch: java.lang.Exception -> Lab
            r13.<init>()     // Catch: java.lang.Exception -> Lab
            r3 = 0
            r4 = r3
        L15:
            int r5 = r2.length()     // Catch: java.lang.Exception -> Lab
            java.lang.String r6 = "0"
            if (r4 >= r5) goto L8d
            org.json.JSONObject r5 = r2.getJSONObject(r4)     // Catch: java.lang.Exception -> Lab
            java.lang.String r7 = "packageName"
            java.lang.String r7 = r5.getString(r7)     // Catch: java.lang.Exception -> Lab
            java.lang.String r8 = "packageSign"
            java.lang.String r8 = r5.getString(r8)     // Catch: java.lang.Exception -> Lab
            java.lang.String r9 = "supportVersion"
            java.lang.String r5 = r5.getString(r9)     // Catch: java.lang.Exception -> Lab
            com.unionpay.UPPayWapActivity r9 = r12.f204687a     // Catch: java.lang.Exception -> Lab
            int r10 = xg5.b.f423588a     // Catch: java.lang.Exception -> Lab
            if (r9 == 0) goto L83
            boolean r10 = android.text.TextUtils.isEmpty(r7)     // Catch: java.lang.Exception -> L83
            if (r10 != 0) goto L83
            boolean r10 = android.text.TextUtils.isEmpty(r8)     // Catch: java.lang.Exception -> L83
            if (r10 != 0) goto L83
            boolean r10 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Exception -> L83
            if (r10 != 0) goto L83
            boolean r10 = android.text.TextUtils.isEmpty(r7)     // Catch: java.lang.Exception -> L83
            if (r10 != 0) goto L5e
            android.content.pm.PackageManager r10 = r9.getPackageManager()     // Catch: java.lang.Exception -> L5e
            android.content.pm.PackageInfo r10 = r10.getPackageInfo(r7, r3)     // Catch: java.lang.Exception -> L5e
            if (r10 == 0) goto L5e
            int r10 = r10.versionCode     // Catch: java.lang.Exception -> L5e
            goto L5f
        L5e:
            r10 = r3
        L5f:
            r11 = 10
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5, r11)     // Catch: java.lang.Exception -> L6a
            int r5 = r5.intValue()     // Catch: java.lang.Exception -> L6a
            goto L6d
        L6a:
            r5 = 2147483647(0x7fffffff, float:NaN)
        L6d:
            boolean r11 = xg5.b.f(r9, r7)     // Catch: java.lang.Exception -> L83
            if (r11 == 0) goto L83
            if (r10 < r5) goto L83
            java.lang.String r5 = "SHA256"
            java.lang.String r5 = xg5.b.c(r9, r7, r5)     // Catch: java.lang.Exception -> L83
            boolean r5 = r8.equalsIgnoreCase(r5)     // Catch: java.lang.Exception -> L83
            if (r5 == 0) goto L83
            r5 = 1
            goto L84
        L83:
            r5 = r3
        L84:
            if (r5 == 0) goto L87
            r6 = r0
        L87:
            r13.put(r7, r6)     // Catch: java.lang.Exception -> Lab
            int r4 = r4 + 1
            goto L15
        L8d:
            if (r14 == 0) goto L9b
            java.lang.String r2 = "success"
            java.lang.String r13 = com.unionpay.UPPayWapActivity.F6(r6, r2, r13)     // Catch: java.lang.Exception -> Lab
            r2 = r14
            com.unionpay.y r2 = (com.unionpay.y) r2     // Catch: java.lang.Exception -> Lab
            r2.a(r13)     // Catch: java.lang.Exception -> Lab
        L9b:
            return
        L9c:
            if (r14 == 0) goto Laa
            java.lang.String r13 = "Parameter error"
            java.lang.String r13 = com.unionpay.UPPayWapActivity.E6(r0, r13, r1)     // Catch: java.lang.Exception -> Lab
            r2 = r14
            com.unionpay.y r2 = (com.unionpay.y) r2     // Catch: java.lang.Exception -> Lab
            r2.a(r13)     // Catch: java.lang.Exception -> Lab
        Laa:
            return
        Lab:
            r13 = move-exception
            if (r14 == 0) goto Lbb
            java.lang.String r13 = r13.getMessage()
            java.lang.String r13 = com.unionpay.UPPayWapActivity.E6(r0, r13, r1)
            com.unionpay.y r14 = (com.unionpay.y) r14
            r14.a(r13)
        Lbb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unionpay.k.a(java.lang.String, com.unionpay.b0):void");
    }
}
