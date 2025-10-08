package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class m6 implements Runnable {
    public m6(n6 n6Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        co.a.makeText(context, context.getString(R.string.bm2, mt4.c.e()), 1).show();
    }
}
