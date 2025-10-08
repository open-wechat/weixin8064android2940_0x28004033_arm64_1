package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class o6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f77130d;

    public o6(p6 p6Var, String str) {
        this.f77130d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        co.a.makeText(context, context.getString(R.string.k7b, mt4.c.c(this.f77130d)), 1).show();
    }
}
