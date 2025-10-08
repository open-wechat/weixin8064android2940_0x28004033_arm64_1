package com.tencent.mm.plugin.setting.ui.setting;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ProgressBar;
import android.widget.TextView;

/* loaded from: classes4.dex */
public class sk implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsSearchAuthUI f152016d;

    public sk(SettingsSearchAuthUI settingsSearchAuthUI) {
        this.f152016d = settingsSearchAuthUI;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        SettingsSearchAuthUI settingsSearchAuthUI = this.f152016d;
        settingsSearchAuthUI.f151228g.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        is4.a.B(settingsSearchAuthUI);
        int iMin = Math.min(Math.max(settingsSearchAuthUI.f151228g.getMeasuredHeight(), 0), is4.a.k(settingsSearchAuthUI));
        settingsSearchAuthUI.f151228g.getMeasuredHeight();
        TextView textView = settingsSearchAuthUI.f151230i;
        if (textView != null) {
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = (int) (iMin * 0.3f);
                settingsSearchAuthUI.f151230i.setLayoutParams(layoutParams);
            }
        }
        ProgressBar progressBar = settingsSearchAuthUI.f151231m;
        if (progressBar != null) {
            ViewGroup.LayoutParams layoutParams2 = progressBar.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = (int) (iMin * 0.3f);
                settingsSearchAuthUI.f151231m.setLayoutParams(layoutParams2);
            }
        }
    }
}
