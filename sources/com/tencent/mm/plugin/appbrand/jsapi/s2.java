package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class s2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f78003d;

    public s2(x2 x2Var, Context context) {
        this.f78003d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f78003d;
        co.a.makeText(context, context.getString(R.string.fm1), 0).show();
    }
}
