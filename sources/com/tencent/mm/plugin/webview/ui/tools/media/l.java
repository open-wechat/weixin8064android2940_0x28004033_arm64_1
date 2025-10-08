package com.tencent.mm.plugin.webview.ui.tools.media;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.tools.RedesignVideoPlayerSeekBar;
import com.tencent.mm.ui.nk;

/* loaded from: classes3.dex */
public final class l implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f175736d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MPVideoPlayFullScreenView f175737e;

    public l(View view, MPVideoPlayFullScreenView mPVideoPlayFullScreenView) {
        this.f175736d = view;
        this.f175737e = mPVideoPlayFullScreenView;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() throws Resources.NotFoundException {
        this.f175736d.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        boolean zC = eo.h.c(24);
        MPVideoPlayFullScreenView mPVideoPlayFullScreenView = this.f175737e;
        if (zC) {
            Context context = mPVideoPlayFullScreenView.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
            if (((Activity) context).isInMultiWindowMode()) {
                MPVideoPlayFullScreenView.b(mPVideoPlayFullScreenView);
                return;
            }
        }
        int iC = nk.c(mPVideoPlayFullScreenView.getContext());
        int iF = is4.a.f(mPVideoPlayFullScreenView.getContext(), R.dimen.f36550dv);
        int i16 = iF * 3;
        int i17 = iF * 4;
        int i18 = iF * 7;
        int iMax = Math.max(iC - i16, 0);
        int i19 = iF * 2;
        mPVideoPlayFullScreenView.f175653i.setPadding(iMax, i19, iMax - iF, i19);
        View view = mPVideoPlayFullScreenView.A;
        if (view != null) {
            view.setPadding(0, 0, 0, 0);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.height = is4.a.h(mPVideoPlayFullScreenView.getContext(), R.dimen.by);
            view.setLayoutParams(layoutParams2);
        }
        ViewGroup.LayoutParams layoutParams3 = mPVideoPlayFullScreenView.f175656o.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
        layoutParams4.removeRule(3);
        layoutParams4.setMargins(i17, i16, 0, i16);
        layoutParams4.addRule(15);
        mPVideoPlayFullScreenView.f175656o.setLayoutParams(layoutParams4);
        ViewGroup.LayoutParams layoutParams5 = mPVideoPlayFullScreenView.f175657p.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams5, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) layoutParams5;
        layoutParams6.removeRule(3);
        layoutParams6.setMargins(0, i16, i17, i16);
        layoutParams6.addRule(15);
        mPVideoPlayFullScreenView.f175657p.setLayoutParams(layoutParams6);
        ViewGroup.LayoutParams layoutParams7 = mPVideoPlayFullScreenView.f175660r.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams7, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams8 = (RelativeLayout.LayoutParams) layoutParams7;
        layoutParams8.removeRule(3);
        layoutParams8.setMargins(0, i16, i17, i16);
        layoutParams8.addRule(15);
        mPVideoPlayFullScreenView.f175660r.setLayoutParams(layoutParams8);
        RedesignVideoPlayerSeekBar redesignVideoPlayerSeekBar = mPVideoPlayFullScreenView.f175669z;
        kotlin.jvm.internal.o.d(redesignVideoPlayerSeekBar);
        ViewGroup.LayoutParams layoutParams9 = redesignVideoPlayerSeekBar.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams9, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams10 = (RelativeLayout.LayoutParams) layoutParams9;
        layoutParams10.addRule(1, R.id.ozv);
        layoutParams10.addRule(0, R.id.f43698p00);
        layoutParams10.addRule(15);
        layoutParams10.setMargins(i18, i16, i18, i16);
        RedesignVideoPlayerSeekBar redesignVideoPlayerSeekBar2 = mPVideoPlayFullScreenView.f175669z;
        if (redesignVideoPlayerSeekBar2 == null) {
            return;
        }
        redesignVideoPlayerSeekBar2.setLayoutParams(layoutParams10);
    }
}
