package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f172272d;

    public f(l lVar, Context context) {
        this.f172272d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f172272d;
        co.a.makeText(context, context.getString(R.string.fm3), 0).show();
    }
}
