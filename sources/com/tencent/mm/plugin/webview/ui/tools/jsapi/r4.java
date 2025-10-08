package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class r4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f175246d;

    public r4(y0 y0Var) {
        this.f175246d = y0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f175246d.f175432d;
        co.a.makeText(context, js4.m.a(context).getString(R.string.f48053fm1), 0).show();
    }
}
