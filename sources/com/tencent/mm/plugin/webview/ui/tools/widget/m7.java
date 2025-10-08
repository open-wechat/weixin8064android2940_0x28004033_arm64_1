package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.app.Activity;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes6.dex */
public class m7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebViewSearchContentInputFooter f177253d;

    public m7(WebViewSearchContentInputFooter webViewSearchContentInputFooter) {
        this.f177253d = webViewSearchContentInputFooter;
    }

    @Override // java.lang.Runnable
    public void run() {
        MMActivity.showVKB((Activity) this.f177253d.getContext());
    }
}
