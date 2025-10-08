package mh4;

import android.webkit.ValueCallback;
import com.tencent.mm.ui.widget.MMWebView;

/* loaded from: classes6.dex */
public class t2 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MMWebView f305300a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x2 f305301b;

    public t2(x2 x2Var, MMWebView mMWebView) {
        this.f305301b = x2Var;
        this.f305300a = mMWebView;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f305301b.f305323a, "loadJS, sys:init callback %s,view %s", (String) obj, this.f305300a.toString());
    }
}
