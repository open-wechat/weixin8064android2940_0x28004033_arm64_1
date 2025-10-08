package mh4;

import android.webkit.ValueCallback;
import com.tencent.mm.ui.widget.MMWebView;

/* loaded from: classes6.dex */
public class s2 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MMWebView f305290a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x2 f305291b;

    public s2(x2 x2Var, MMWebView mMWebView) {
        this.f305291b = x2Var;
        this.f305290a = mMWebView;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f305291b.f305323a, "loadJavaScript, jsContent evaluateJavascript cb, ret = %s, view %s", (String) obj, this.f305290a.toString());
    }
}
