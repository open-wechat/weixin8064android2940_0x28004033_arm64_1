package com.tencent.mm.plugin.downloader.model;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes6.dex */
public class e implements Runnable {
    public e(f fVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = a3.f181960a;
        co.a.makeText(context, context.getString(R.string.cf3), 0).show();
    }
}
