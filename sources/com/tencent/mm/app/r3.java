package com.tencent.mm.app;

/* loaded from: classes11.dex */
public class r3 implements l2 {
    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        MMCrashReportContents.f50622z.e(Boolean.FALSE);
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        MMCrashReportContents.f50622z.e(Boolean.TRUE);
    }
}
