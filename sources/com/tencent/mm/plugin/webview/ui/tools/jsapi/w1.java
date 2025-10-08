package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Intent;

/* loaded from: classes.dex */
public class w1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f175383d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0 f175384e;

    public w1(y0 y0Var, Intent intent) {
        this.f175384e = y0Var;
        this.f175383d = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        qo4.r1 r1Var = wi4.a.f392260a;
        ((com.tencent.mm.app.p7) r1Var).i(this.f175383d, this.f175384e.f175432d);
    }
}
