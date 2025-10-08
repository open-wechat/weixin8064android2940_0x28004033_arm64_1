package oi4;

import com.tencent.mm.plugin.websearch.ui.WebSearchSnsImageLoadingUI;

/* loaded from: classes13.dex */
public final class f1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebSearchSnsImageLoadingUI f320022d;

    public f1(WebSearchSnsImageLoadingUI webSearchSnsImageLoadingUI) {
        this.f320022d = webSearchSnsImageLoadingUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f320022d.finish();
    }
}
