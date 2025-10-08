package com.tencent.mm.plugin.setting.ui.setting;

import android.widget.ProgressBar;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.LoadMoreRecyclerView;

/* loaded from: classes4.dex */
public final class e8 implements me1.j {

    /* renamed from: a */
    public final /* synthetic */ ProgressBar f151523a;

    /* renamed from: b */
    public final /* synthetic */ SettingsAuthUI f151524b;

    public e8(ProgressBar progressBar, SettingsAuthUI settingsAuthUI) {
        this.f151523a = progressBar;
        this.f151524b = settingsAuthUI;
    }

    @Override // me1.j
    public final void a(LoadMoreRecyclerView loadMoreRecyclerView, androidx.recyclerview.widget.c2 c2Var) {
        if (this.f151523a.getVisibility() == 0) {
            SettingsAuthUI.K6(this.f151524b);
        }
    }
}
