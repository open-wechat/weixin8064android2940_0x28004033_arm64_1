package com.tencent.mm.app;

import java.io.File;

/* loaded from: classes6.dex */
public final /* synthetic */ class q3$$l implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        File[] fileArrListFiles;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMCrashReporter", "deleteAnrHistory", null);
        File file = new File(new File(new File(com.tencent.mm.sdk.platformtools.a3.f181960a.getFilesDir(), MMBugReportContents.f50574c), "history"), z.f51272c);
        if (file.exists() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                file2.delete();
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMCrashReporter", "deleteAnrHistory, done", null);
        }
    }
}
