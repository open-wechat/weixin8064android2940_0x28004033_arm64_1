package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f172268d;

    public e(l lVar, Context context) {
        this.f172268d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f172268d;
        co.a.makeText(context, context.getString(R.string.fm1), 0).show();
    }
}
