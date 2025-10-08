package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class n7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175185d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0 f175186e;

    public n7(y0 y0Var, gj4.y2 y2Var) {
        this.f175186e = y0Var;
        this.f175185d = y2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        y0 y0Var = this.f175186e;
        Context context = y0Var.f175432d;
        tw4.e1.z(context, js4.m.a(context).getString(R.string.h9b), "", js4.m.a(y0Var.f175432d).getString(R.string.h9d), js4.m.a(y0Var.f175432d).getString(R.string.f46319sg), new l7(this), new m7(this));
    }
}
