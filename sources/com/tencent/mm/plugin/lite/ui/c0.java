package com.tencent.mm.plugin.lite.ui;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.ui.oj;

/* loaded from: classes10.dex */
public final class c0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WxaHalfScreenLiteAppView f135737d;

    public c0(WxaHalfScreenLiteAppView wxaHalfScreenLiteAppView) {
        this.f135737d = wxaHalfScreenLiteAppView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View landscapeMarginView;
        WxaHalfScreenLiteAppView wxaHalfScreenLiteAppView = this.f135737d;
        if (wxaHalfScreenLiteAppView.f27562J == null) {
            wxaHalfScreenLiteAppView.f27562J = LiteAppCenter.readPageConfig(wxaHalfScreenLiteAppView.f27574r, wxaHalfScreenLiteAppView.f27578v, wxaHalfScreenLiteAppView.f27577u, wxaHalfScreenLiteAppView.f27575s);
        }
        boolean zIsCurrentDarkMode = LiteAppCenter.isCurrentDarkMode();
        int backgroundColor = wxaHalfScreenLiteAppView.f27562J.getBackgroundColor(zIsCurrentDarkMode);
        if (backgroundColor == 0) {
            backgroundColor = zIsCurrentDarkMode ? -16777216 : -1;
        }
        if (wxaHalfScreenLiteAppView.getLandscape()) {
            Context context = gc.c.f237189b;
            if (context == null) {
                kotlin.jvm.internal.o.o("appContext");
                throw null;
            }
            Point pointH = oj.h(context);
            FrameLayout landscapeContentView = wxaHalfScreenLiteAppView.getLandscapeContentView();
            kotlin.jvm.internal.o.d(landscapeContentView);
            landscapeContentView.setTranslationX(-(pointH.x / 2));
            wxaHalfScreenLiteAppView.j(a.f135728f, 300L, new b0(wxaHalfScreenLiteAppView));
            int titleBackgroundColor = wxaHalfScreenLiteAppView.f27562J.getTitleBackgroundColor(zIsCurrentDarkMode);
            if (titleBackgroundColor != 0 && (landscapeMarginView = wxaHalfScreenLiteAppView.getLandscapeMarginView()) != null) {
                landscapeMarginView.setBackgroundColor(titleBackgroundColor);
            }
        } else {
            wxaHalfScreenLiteAppView.l(true);
        }
        wxaHalfScreenLiteAppView.f27566g.setBackgroundColor(backgroundColor);
    }
}
