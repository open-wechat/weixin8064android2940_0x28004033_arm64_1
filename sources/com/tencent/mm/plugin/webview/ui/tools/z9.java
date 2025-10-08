package com.tencent.mm.plugin.webview.ui.tools;

import android.app.Activity;
import com.tencent.mm.plugin.scanner.MultiCodeMaskView;

/* loaded from: classes6.dex */
public class z9 implements wj4.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f177538a;

    public z9(WebViewUI webViewUI) {
        this.f177538a = webViewUI;
    }

    @Override // wj4.f
    public int a() {
        com.tencent.mm.plugin.webview.core.c3 c3Var = this.f177538a.C1;
        if (c3Var != null) {
            return c3Var.P().f173336j;
        }
        return 0;
    }

    @Override // wj4.f
    public int b() {
        return this.f177538a.f173748b2;
    }

    @Override // wj4.f
    public int c() {
        return this.f177538a.f173746a2;
    }

    @Override // wj4.f
    public MultiCodeMaskView d() {
        return this.f177538a.f173778o;
    }

    @Override // wj4.f
    public Activity getContext() {
        return this.f177538a;
    }

    @Override // wj4.f
    public com.tencent.mm.plugin.webview.core.q0 getController() {
        return this.f177538a.C1;
    }

    @Override // wj4.f
    public int getWVTopOffset() {
        return this.f177538a.w7();
    }
}
