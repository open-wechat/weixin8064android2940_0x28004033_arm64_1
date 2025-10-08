package com.tencent.mm.app;

/* loaded from: classes8.dex */
public class s3 implements l2 {
    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        MMBugReportContents.f50581j.f50658p.e(Boolean.FALSE);
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        MMBugReportContents.f50581j.f50658p.e(Boolean.TRUE);
    }
}
