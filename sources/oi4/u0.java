package oi4;

import com.tencent.mm.plugin.websearch.ui.WebSearchImageLoadingUI;

/* loaded from: classes13.dex */
public final class u0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebSearchImageLoadingUI f320063d;

    public u0(WebSearchImageLoadingUI webSearchImageLoadingUI) {
        this.f320063d = webSearchImageLoadingUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f320063d.finish();
    }
}
