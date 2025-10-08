package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import wq4.nz4;

/* loaded from: classes.dex */
public class cl implements com.tencent.mm.modelbase.h3 {

    /* renamed from: d */
    public final /* synthetic */ SettingsSelectCreateAccount f151459d;

    public cl(SettingsSelectCreateAccount settingsSelectCreateAccount) {
        this.f151459d = settingsSelectCreateAccount;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        if (i16 == 0 && i17 == 0) {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", ((nz4) oVar.f66621b.f66604a).f406159d);
            intent.putExtra("showShare", false);
            intent.putExtra("show_bottom", false);
            oq4.l.n(this.f151459d.getContext(), "webview", ".ui.tools.WebViewUI", intent, 702);
        }
        return 0;
    }
}
