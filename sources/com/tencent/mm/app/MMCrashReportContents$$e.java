package com.tencent.mm.app;

import android.util.Base64;

/* loaded from: classes11.dex */
public final /* synthetic */ class MMCrashReportContents$$e implements c {
    @Override // com.tencent.mm.app.a
    public final void a(Object obj, Object obj2, String str) {
        StringBuilder sb6 = (StringBuilder) obj2;
        String str2 = MMCrashReportContents.f50586a;
        String str3 = (String) ((e4) obj).c(true);
        if (str3 == null) {
            return;
        }
        String strEncodeToString = Base64.encodeToString(str3.getBytes(), 2);
        sb6.append(str);
        sb6.append(strEncodeToString);
    }
}
