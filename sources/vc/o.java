package vc;

import android.webkit.JavascriptInterface;

/* loaded from: classes6.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    public final k f380927a;

    public o(k kVar) {
        this.f380927a = kVar;
    }

    @JavascriptInterface
    public String send(String str, boolean z16) {
        return this.f380927a.a(str, z16);
    }
}
