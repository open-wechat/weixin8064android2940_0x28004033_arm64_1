package oi4;

import com.tencent.mm.plugin.websearch.ui.WebSearchImageLoadingUI;

/* loaded from: classes3.dex */
public final class x0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebSearchImageLoadingUI f320083d;

    public x0(WebSearchImageLoadingUI webSearchImageLoadingUI) {
        this.f320083d = webSearchImageLoadingUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = WebSearchImageLoadingUI.f171643t;
        this.f320083d.showLoading();
    }
}
