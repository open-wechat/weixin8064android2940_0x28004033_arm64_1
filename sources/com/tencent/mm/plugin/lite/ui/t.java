package com.tencent.mm.plugin.lite.ui;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.ui.oj;

/* loaded from: classes10.dex */
public final class t implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WxaHalfScreenLiteAppView f135818d;

    /* renamed from: e */
    public final /* synthetic */ int f135819e;

    /* renamed from: f */
    public final /* synthetic */ int f135820f;

    public t(WxaHalfScreenLiteAppView wxaHalfScreenLiteAppView, int i16, int i17) {
        this.f135818d = wxaHalfScreenLiteAppView;
        this.f135819e = i16;
        this.f135820f = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16;
        WxaHalfScreenLiteAppView wxaHalfScreenLiteAppView = this.f135818d;
        if (wxaHalfScreenLiteAppView.getActivity() != null) {
            Activity activity = wxaHalfScreenLiteAppView.getActivity();
            kotlin.jvm.internal.o.d(activity);
            i16 = oj.m(activity).left;
        } else {
            i16 = 0;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((this.f135819e / 2) + i16, this.f135820f);
        FrameLayout contentView = wxaHalfScreenLiteAppView.getContentView();
        kotlin.jvm.internal.o.d(contentView);
        int width = contentView.getWidth() / 2;
        FrameLayout contentView2 = wxaHalfScreenLiteAppView.getContentView();
        kotlin.jvm.internal.o.d(contentView2);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(width, contentView2.getHeight());
        layoutParams2.setMarginStart(i16);
        wxaHalfScreenLiteAppView.f27566g.setLayoutParams(layoutParams2);
        View landscapeMarginView = wxaHalfScreenLiteAppView.getLandscapeMarginView();
        kotlin.jvm.internal.o.d(landscapeMarginView);
        FrameLayout contentView3 = wxaHalfScreenLiteAppView.getContentView();
        kotlin.jvm.internal.o.d(contentView3);
        landscapeMarginView.setLayoutParams(new FrameLayout.LayoutParams(i16, contentView3.getHeight()));
        FrameLayout landscapeContentView = wxaHalfScreenLiteAppView.getLandscapeContentView();
        kotlin.jvm.internal.o.d(landscapeContentView);
        landscapeContentView.setLayoutParams(layoutParams);
        wxaHalfScreenLiteAppView.e();
    }
}
