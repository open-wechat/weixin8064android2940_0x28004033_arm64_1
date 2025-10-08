package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class t2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f78554d;

    public t2(x2 x2Var, Context context) {
        this.f78554d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f78554d;
        co.a.makeText(context, context.getString(R.string.f48055fm3), 0).show();
    }
}
