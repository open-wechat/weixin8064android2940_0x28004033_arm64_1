package ti4;

import android.view.View;
import com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView;
import com.tencent.xweb.g1;
import y45.e2;

/* loaded from: classes6.dex */
public final class p implements g1 {

    /* renamed from: a, reason: collision with root package name */
    public final e2 f364833a;

    public p(e2 scrollListener, BaseWebSearchWebView webSearchWebView) {
        kotlin.jvm.internal.o.g(scrollListener, "scrollListener");
        kotlin.jvm.internal.o.g(webSearchWebView, "webSearchWebView");
        this.f364833a = scrollListener;
    }

    @Override // com.tencent.xweb.g1
    public void d(int i16, int i17, int i18, int i19, View view) {
    }

    @Override // com.tencent.xweb.g1
    public void e(int i16, int i17, boolean z16, boolean z17, View view) {
    }

    @Override // com.tencent.xweb.g1
    public boolean f(int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29, boolean z16, View view) {
        this.f364833a.m(i16, i17, i18, i19, i26, i27, i28, i29, z16);
        return true;
    }

    @Override // com.tencent.xweb.g1
    public void g(int i16) {
    }
}
