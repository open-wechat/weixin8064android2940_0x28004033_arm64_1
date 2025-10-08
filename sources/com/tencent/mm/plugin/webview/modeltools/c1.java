package com.tencent.mm.plugin.webview.modeltools;

import android.webkit.ValueCallback;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMWebView;

/* loaded from: classes6.dex */
public class c1 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MMWebView f173193a;

    public c1(MMWebView mMWebView) {
        this.f173193a = mMWebView;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        String str = (String) obj;
        m2.j("MicroMsg.WebViewReportOnLeaveHelper", "reportOnLeave reportOnLeaveForMp onReceiveValue", null);
        ((rd5.t0) rd5.t0.f344539d).B(new a1(this));
        if (x8.K0(str)) {
            m2.s("MicroMsg.WebViewReportOnLeaveHelper", "reportOnLeave onReceiveValue but null", null);
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).h(new b1(this, str), "WebViewReportOnLeaveThread");
    }
}
