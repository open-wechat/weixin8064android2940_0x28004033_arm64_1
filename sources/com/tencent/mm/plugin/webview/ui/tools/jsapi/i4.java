package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class i4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f175071d;

    public i4(y0 y0Var) {
        this.f175071d = y0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f175071d.f175432d;
        tw4.u7.m(context, context.getString(R.string.l5l));
    }
}
