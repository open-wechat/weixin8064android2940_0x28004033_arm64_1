package com.tencent.mm.app;

/* loaded from: classes11.dex */
public final /* synthetic */ class MMCrashReportContents$$l implements c {
    @Override // com.tencent.mm.app.a
    public final void a(Object obj, Object obj2, String str) {
        StringBuilder sb6 = (StringBuilder) obj2;
        Long l16 = (Long) MMCrashReportContents.f50611o.c(true);
        Long l17 = (Long) MMCrashReportContents.f50612p.c(true);
        long jLongValue = l16 != null ? l16.longValue() : 0L;
        long jLongValue2 = l17 != null ? l17.longValue() : 0L;
        sb6.append(str);
        sb6.append(jLongValue2 - jLongValue);
        sb6.append('(');
        sb6.append((String) MMCrashReportContents.f50613q.c(true));
        sb6.append(')');
    }
}
