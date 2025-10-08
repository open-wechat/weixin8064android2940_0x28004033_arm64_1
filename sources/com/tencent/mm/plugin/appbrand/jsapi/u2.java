package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class u2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f78567d;

    public u2(x2 x2Var, Context context) {
        this.f78567d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f78567d;
        co.a.makeText(context, context.getString(R.string.f48054fm2), 0).show();
    }
}
