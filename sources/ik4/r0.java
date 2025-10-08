package ik4;

import android.content.MutableContextWrapper;
import com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView;

/* loaded from: classes6.dex */
public final class r0 extends BaseWebSearchWebView {
    public r0(MutableContextWrapper mutableContextWrapper) {
        super(mutableContextWrapper);
    }

    @Override // com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView
    public String getUserAgentString() {
        String strA = zc1.o0.a(getContext(), getSettings().g(), (zc1.n0) uc.f.a(zc1.n0.class));
        kotlin.jvm.internal.o.f(strA, "appendUserAgent(...)");
        return strA;
    }
}
