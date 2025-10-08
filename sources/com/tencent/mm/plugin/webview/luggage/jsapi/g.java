package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f172280d;

    public g(l lVar, Context context) {
        this.f172280d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f172280d;
        co.a.makeText(context, context.getString(R.string.fm2), 0).show();
    }
}
