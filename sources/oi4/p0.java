package oi4;

import android.view.MenuItem;
import com.tencent.mm.plugin.websearch.ui.WebSearchImageLoadingUI;

/* loaded from: classes13.dex */
public final class p0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WebSearchImageLoadingUI f320045d;

    public p0(WebSearchImageLoadingUI webSearchImageLoadingUI) {
        this.f320045d = webSearchImageLoadingUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = WebSearchImageLoadingUI.f171643t;
        WebSearchImageLoadingUI webSearchImageLoadingUI = this.f320045d;
        webSearchImageLoadingUI.K6();
        webSearchImageLoadingUI.finish();
        WebSearchImageLoadingUI webSearchImageLoadingUI2 = this.f320045d;
        webSearchImageLoadingUI2.L6(11, "", webSearchImageLoadingUI2.f171648i, 0, System.currentTimeMillis());
        return false;
    }
}
