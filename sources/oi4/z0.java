package oi4;

import android.view.MenuItem;
import com.tencent.mm.plugin.websearch.ui.WebSearchSnsImageLoadingUI;

/* loaded from: classes13.dex */
public final class z0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WebSearchSnsImageLoadingUI f320089d;

    public z0(WebSearchSnsImageLoadingUI webSearchSnsImageLoadingUI) {
        this.f320089d = webSearchSnsImageLoadingUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        WebSearchSnsImageLoadingUI webSearchSnsImageLoadingUI = this.f320089d;
        webSearchSnsImageLoadingUI.finish();
        webSearchSnsImageLoadingUI.K6(11, "", webSearchSnsImageLoadingUI.f171660h, 0, System.currentTimeMillis());
        return false;
    }
}
