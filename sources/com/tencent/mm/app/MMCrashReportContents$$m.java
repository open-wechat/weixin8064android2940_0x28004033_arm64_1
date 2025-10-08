package com.tencent.mm.app;

import java.text.SimpleDateFormat;
import java.util.Locale;

/* loaded from: classes11.dex */
public final /* synthetic */ class MMCrashReportContents$$m implements c {
    @Override // com.tencent.mm.app.a
    public final void a(Object obj, Object obj2, String str) {
        StringBuilder sb6 = (StringBuilder) obj2;
        String str2 = MMCrashReportContents.f50586a;
        sb6.append(str);
        Long l16 = (Long) ((e4) obj).c(true);
        if (l16 != null) {
            sb6.append(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSSZ", Locale.ENGLISH).format(l16));
        } else {
            sb6.append("null");
        }
    }
}
