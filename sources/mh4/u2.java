package mh4;

import android.webkit.ValueCallback;
import com.tencent.mm.ui.widget.MMWebView;

/* loaded from: classes6.dex */
public class u2 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MMWebView f305308a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x2 f305309b;

    public u2(x2 x2Var, MMWebView mMWebView) {
        this.f305309b = x2Var;
        this.f305308a = mMWebView;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f305309b.f305323a, "loadJS, sys:bridged callback %s,view %s", (String) obj, this.f305308a.toString());
    }
}
