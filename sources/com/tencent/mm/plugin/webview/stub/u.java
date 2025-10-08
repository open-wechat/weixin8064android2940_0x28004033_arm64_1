package com.tencent.mm.plugin.webview.stub;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.app.p7;

/* loaded from: classes.dex */
public class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f173519d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bundle f173520e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s f173521f;

    public u(s sVar, Bundle bundle, Bundle bundle2) {
        this.f173521f = sVar;
        this.f173519d = bundle;
        this.f173520e = bundle2;
    }

    @Override // java.lang.Runnable
    public void run() {
        Intent intent = new Intent();
        intent.addFlags(268435456);
        intent.putExtras(this.f173519d);
        intent.putExtra("isFromWebView", true);
        intent.putExtra("_stat_obj", this.f173520e);
        ((p7) wi4.a.f392260a).q(intent, this.f173521f.f173512d);
    }
}
