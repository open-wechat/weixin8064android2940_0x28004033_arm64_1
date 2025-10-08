package com.tencent.mm.plugin.webview.luggage.jsapi;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public class g3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h3 f172284d;

    public g3(h3 h3Var) {
        this.f172284d = h3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, this.f172284d.f172295a.getString(R.string.fds, 3, -1), 0).show();
    }
}
