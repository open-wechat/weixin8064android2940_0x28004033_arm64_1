package com.unionpay;

/* loaded from: classes11.dex */
public final class j implements a0 {

    /* renamed from: a */
    public final /* synthetic */ UPPayWapActivity f204686a;

    public j(UPPayWapActivity uPPayWapActivity) {
        this.f204686a = uPPayWapActivity;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00a4 A[Catch: Exception -> 0x00b3, TRY_LEAVE, TryCatch #1 {Exception -> 0x00b3, blocks: (B:32:0x0007, B:42:0x0033, B:44:0x00a4, B:41:0x0025), top: B:52:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    @Override // com.unionpay.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(java.lang.String r13, com.unionpay.b0 r14) {
        /*
            r12 = this;
            com.unionpay.UPPayWapActivity r0 = r12.f204686a
            java.lang.String r1 = "1"
            java.lang.String r2 = ""
            r3 = 0
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Exception -> Lb3
            r4.<init>(r13)     // Catch: java.lang.Exception -> Lb3
            java.lang.String r13 = "url"
            java.lang.Object r13 = r4.get(r13)     // Catch: java.lang.Exception -> L21
            java.lang.String r13 = (java.lang.String) r13     // Catch: java.lang.Exception -> L21
            java.lang.String r5 = "title"
            java.lang.Object r4 = r4.get(r5)     // Catch: java.lang.Exception -> L1f
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Exception -> L1f
            r2 = r4
            goto L33
        L1f:
            r4 = move-exception
            goto L23
        L21:
            r4 = move-exception
            r13 = r2
        L23:
            if (r14 == 0) goto L33
            java.lang.String r4 = r4.getMessage()     // Catch: java.lang.Exception -> Lb3
            java.lang.String r4 = com.unionpay.UPPayWapActivity.E6(r1, r4, r3)     // Catch: java.lang.Exception -> Lb3
            r5 = r14
            com.unionpay.y r5 = (com.unionpay.y) r5     // Catch: java.lang.Exception -> Lb3
            r5.a(r4)     // Catch: java.lang.Exception -> Lb3
        L33:
            android.os.Bundle r4 = new android.os.Bundle     // Catch: java.lang.Exception -> Lb3
            r4.<init>()     // Catch: java.lang.Exception -> Lb3
            java.lang.String r5 = "waptype"
            java.lang.String r6 = "new_page"
            r4.putString(r5, r6)     // Catch: java.lang.Exception -> Lb3
            java.lang.String r5 = "magic_data"
            java.lang.String r6 = "949A1CC"
            r4.putString(r5, r6)     // Catch: java.lang.Exception -> Lb3
            java.lang.String r5 = "wapurl"
            r4.putString(r5, r13)     // Catch: java.lang.Exception -> Lb3
            java.lang.String r13 = "waptitle"
            r4.putString(r13, r2)     // Catch: java.lang.Exception -> Lb3
            java.lang.String r13 = "actionType"
            java.lang.String r2 = r0.f204661i     // Catch: java.lang.Exception -> Lb3
            r4.putString(r13, r2)     // Catch: java.lang.Exception -> Lb3
            android.content.Intent r13 = new android.content.Intent     // Catch: java.lang.Exception -> Lb3
            r13.<init>()     // Catch: java.lang.Exception -> Lb3
            r13.putExtras(r4)     // Catch: java.lang.Exception -> Lb3
            java.lang.Class<com.unionpay.UPPayWapActivity> r2 = com.unionpay.UPPayWapActivity.class
            r13.setClass(r0, r2)     // Catch: java.lang.Exception -> Lb3
            com.unionpay.UPPayWapActivity r0 = r12.f204686a     // Catch: java.lang.Exception -> Lb3
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Exception -> Lb3
            r2.<init>()     // Catch: java.lang.Exception -> Lb3
            r2.add(r13)     // Catch: java.lang.Exception -> Lb3
            java.util.Collections.reverse(r2)     // Catch: java.lang.Exception -> Lb3
            java.lang.Object[] r5 = r2.toArray()     // Catch: java.lang.Exception -> Lb3
            java.lang.String r6 = "com/unionpay/h"
            java.lang.String r7 = "a"
            java.lang.String r8 = "(Ljava/lang/String;Lcom/unionpay/z;)V"
            java.lang.String r9 = "Undefined"
            java.lang.String r10 = "startActivity"
            java.lang.String r11 = "(Landroid/content/Intent;)V"
            r4 = r0
            ie0.a.d(r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Exception -> Lb3
            r13 = 0
            java.lang.Object r13 = r2.get(r13)     // Catch: java.lang.Exception -> Lb3
            android.content.Intent r13 = (android.content.Intent) r13     // Catch: java.lang.Exception -> Lb3
            r0.startActivity(r13)     // Catch: java.lang.Exception -> Lb3
            java.lang.String r5 = "com/unionpay/h"
            java.lang.String r6 = "a"
            java.lang.String r7 = "(Ljava/lang/String;Lcom/unionpay/z;)V"
            java.lang.String r8 = "Undefined"
            java.lang.String r9 = "startActivity"
            java.lang.String r10 = "(Landroid/content/Intent;)V"
            r4 = r0
            ie0.a.f(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Exception -> Lb3
            if (r14 == 0) goto Lb2
            java.lang.String r13 = "0"
            java.lang.String r0 = "success"
            java.lang.String r13 = com.unionpay.UPPayWapActivity.E6(r13, r0, r3)     // Catch: java.lang.Exception -> Lb3
            r0 = r14
            com.unionpay.y r0 = (com.unionpay.y) r0     // Catch: java.lang.Exception -> Lb3
            r0.a(r13)     // Catch: java.lang.Exception -> Lb3
        Lb2:
            return
        Lb3:
            r13 = move-exception
            if (r14 == 0) goto Lc3
            java.lang.String r13 = r13.getMessage()
            java.lang.String r13 = com.unionpay.UPPayWapActivity.E6(r1, r13, r3)
            com.unionpay.y r14 = (com.unionpay.y) r14
            r14.a(r13)
        Lc3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unionpay.j.a(java.lang.String, com.unionpay.b0):void");
    }
}
