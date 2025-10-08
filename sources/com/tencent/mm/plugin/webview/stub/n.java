package com.tencent.mm.plugin.webview.stub;

import android.os.Bundle;
import com.tencent.mm.plugin.webview.ui.tools.jsapi.h8;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f173493d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f173494e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bundle f173495f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f173496g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ o f173497h;

    public n(o oVar, String str, String str2, Bundle bundle, boolean z16) {
        this.f173497h = oVar;
        this.f173493d = str;
        this.f173494e = str2;
        this.f173495f = bundle;
        this.f173496g = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        o oVar = this.f173497h;
        h8.a(oVar.f173503d.f173418h).V6(null, null, null);
        oVar.f173503d.finish();
        try {
            oVar.f173503d.f173416f.rh(this.f173493d, this.f173494e, this.f173495f, this.f173496g);
        } catch (Exception e16) {
            m2.s("MicroMsg.callbackerWrapper", "wrapper onHandleEnd, ex = " + e16.getMessage(), null);
        }
    }
}
