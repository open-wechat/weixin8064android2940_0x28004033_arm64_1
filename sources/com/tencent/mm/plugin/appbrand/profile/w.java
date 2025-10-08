package com.tencent.mm.plugin.appbrand.profile;

import android.webkit.JavascriptInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class w {

    /* renamed from: a, reason: collision with root package name */
    public final d f82616a;

    public w(d dVar) {
        this.f82616a = dVar;
    }

    @JavascriptInterface
    public boolean isProfileFromStart() {
        return ((o) this.f82616a).f82602g;
    }

    @JavascriptInterface
    public void onExternalInspectMessage(String str) {
        int i16 = uk.b.f373543a;
        m2.s("Luggage.ProfileGlobalJSInterface", "onExternalInspectMessage data:%s", str);
        this.f82616a.m(str);
    }

    @JavascriptInterface
    public void onInspectMessage(String str) {
        int i16 = uk.b.f373543a;
        m2.s("Luggage.ProfileGlobalJSInterface", "onInspectorMsg data:%s", str);
        this.f82616a.s(str);
    }

    @JavascriptInterface
    public void profileStart() {
        this.f82616a.y();
    }

    @JavascriptInterface
    public String profileStop() {
        return this.f82616a.Q0();
    }

    @JavascriptInterface
    public void sendExternalInspectMessage(String str) {
        this.f82616a.s(str);
    }

    @JavascriptInterface
    public void sendInspectMessage(String str) {
        this.f82616a.m(str);
    }
}
