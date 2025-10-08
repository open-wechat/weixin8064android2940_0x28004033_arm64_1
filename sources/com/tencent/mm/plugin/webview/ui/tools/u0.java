package com.tencent.mm.plugin.webview.ui.tools;

import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public class u0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ QRCodeIntroductionWebViewUI f176736d;

    public u0(QRCodeIntroductionWebViewUI qRCodeIntroductionWebViewUI) {
        this.f176736d = qRCodeIntroductionWebViewUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = QRCodeIntroductionWebViewUI.f173596q3;
        QRCodeIntroductionWebViewUI qRCodeIntroductionWebViewUI = this.f176736d;
        tw4.e1.h(qRCodeIntroductionWebViewUI, "", new String[]{qRCodeIntroductionWebViewUI.getString(R.string.jdx), qRCodeIntroductionWebViewUI.getString(R.string.hq0)}, "", false, new w0(qRCodeIntroductionWebViewUI));
        return true;
    }
}
