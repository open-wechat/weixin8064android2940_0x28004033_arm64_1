package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class e3 implements Runnable {
    public e3(i3 i3Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        co.a.makeText(context, context.getString(R.string.fds, 3, -1), 0).show();
    }
}
