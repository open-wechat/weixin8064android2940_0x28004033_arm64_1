package com.tencent.mm.plugin.downloader.intentservice;

import android.os.Bundle;
import android.os.ResultReceiver;
import ed3.g;

/* loaded from: classes8.dex */
public class DownloadReceiver extends ResultReceiver {
    @Override // android.os.ResultReceiver
    public void onReceiveResult(int i16, Bundle bundle) {
        super.onReceiveResult(i16, bundle);
        if (i16 == 4657) {
            int i17 = bundle.getInt("progress");
            if (g.f220516a == null) {
                return;
            }
            if (i17 >= 100) {
                throw null;
            }
            throw null;
        }
    }
}
