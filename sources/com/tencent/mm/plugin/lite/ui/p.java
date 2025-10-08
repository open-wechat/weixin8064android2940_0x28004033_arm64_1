package com.tencent.mm.plugin.lite.ui;

import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.tencent.mm.ui.oj;

/* loaded from: classes10.dex */
public final class p implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d */
    public final /* synthetic */ boolean f135801d;

    /* renamed from: e */
    public final /* synthetic */ WxaHalfScreenLiteAppView f135802e;

    /* renamed from: f */
    public final /* synthetic */ WxaHalfScreenLiteAppView f135803f;

    public p(boolean z16, WxaHalfScreenLiteAppView wxaHalfScreenLiteAppView, WxaHalfScreenLiteAppView wxaHalfScreenLiteAppView2) {
        this.f135801d = z16;
        this.f135802e = wxaHalfScreenLiteAppView;
        this.f135803f = wxaHalfScreenLiteAppView2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        int i16;
        StringBuilder sb6 = new StringBuilder("onGlobalLayout ");
        sb6.append(this.f135801d);
        sb6.append(' ');
        WxaHalfScreenLiteAppView wxaHalfScreenLiteAppView = this.f135802e;
        sb6.append(wxaHalfScreenLiteAppView.getMeasuredWidth());
        sb6.append(" w2=");
        FrameLayout contentView = wxaHalfScreenLiteAppView.getContentView();
        kotlin.jvm.internal.o.d(contentView);
        sb6.append(contentView.getWidth());
        com.tencent.mm.sdk.platformtools.m2.j("ScrollableFrameLayout", sb6.toString(), null);
        if (wxaHalfScreenLiteAppView.getActivity() != null) {
            Activity activity = wxaHalfScreenLiteAppView.getActivity();
            kotlin.jvm.internal.o.d(activity);
            i16 = oj.m(activity).left;
        } else {
            i16 = 0;
        }
        FrameLayout contentView2 = wxaHalfScreenLiteAppView.getContentView();
        kotlin.jvm.internal.o.d(contentView2);
        int width = (contentView2.getWidth() / 2) + i16;
        FrameLayout contentView3 = wxaHalfScreenLiteAppView.getContentView();
        kotlin.jvm.internal.o.d(contentView3);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(width, contentView3.getHeight());
        FrameLayout contentView4 = wxaHalfScreenLiteAppView.getContentView();
        kotlin.jvm.internal.o.d(contentView4);
        int width2 = contentView4.getWidth() / 2;
        FrameLayout contentView5 = wxaHalfScreenLiteAppView.getContentView();
        kotlin.jvm.internal.o.d(contentView5);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(width2, contentView5.getHeight());
        layoutParams2.setMarginStart(i16);
        wxaHalfScreenLiteAppView.f27566g.setLayoutParams(layoutParams2);
        View landscapeMarginView = wxaHalfScreenLiteAppView.getLandscapeMarginView();
        kotlin.jvm.internal.o.d(landscapeMarginView);
        FrameLayout contentView6 = wxaHalfScreenLiteAppView.getContentView();
        kotlin.jvm.internal.o.d(contentView6);
        landscapeMarginView.setLayoutParams(new FrameLayout.LayoutParams(i16, contentView6.getHeight()));
        FrameLayout landscapeContentView = wxaHalfScreenLiteAppView.getLandscapeContentView();
        kotlin.jvm.internal.o.d(landscapeContentView);
        landscapeContentView.setLayoutParams(layoutParams);
        FrameLayout contentView7 = wxaHalfScreenLiteAppView.getContentView();
        kotlin.jvm.internal.o.d(contentView7);
        contentView7.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        this.f135803f.e();
    }
}
