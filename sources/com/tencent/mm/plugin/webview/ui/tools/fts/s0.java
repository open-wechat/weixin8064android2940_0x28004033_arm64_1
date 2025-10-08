package com.tencent.mm.plugin.webview.ui.tools.fts;

import com.tencent.mm.plugin.webview.ui.tools.fts.CircleToSearchWebViewUI;
import java.util.Map;

/* loaded from: classes9.dex */
public class s0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f174591d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CircleToSearchWebViewUI.AnonymousClass1 f174592e;

    public s0(CircleToSearchWebViewUI.AnonymousClass1 anonymousClass1, Map map) {
        this.f174592e = anonymousClass1;
        this.f174591d = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        CircleToSearchWebViewUI.this.f173806x0.g0("onCircleToSearchEvent", this.f174591d, null);
    }
}
