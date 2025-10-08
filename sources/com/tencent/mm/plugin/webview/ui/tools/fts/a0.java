package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f174311d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f174312e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseSOSWebViewUI f174313f;

    public a0(BaseSOSWebViewUI baseSOSWebViewUI, int i16, View view) {
        this.f174313f = baseSOSWebViewUI;
        this.f174311d = i16;
        this.f174312e = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        int width = 0;
        View view = this.f174312e;
        int i16 = this.f174311d;
        int measuredWidth = (i16 == 0 || i16 == 4) ? view.getMeasuredWidth() : 0;
        BaseSOSWebViewUI baseSOSWebViewUI = this.f174313f;
        if (baseSOSWebViewUI.f174193s4.getVoiceImageButton() != null && baseSOSWebViewUI.f174193s4.getVoiceImageButton().getVisibility() == 0) {
            width = 0 + baseSOSWebViewUI.f174193s4.getVoiceImageButton().getWidth();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.BaseSOSWebViewUI", "setCancelTextViewCallback, width = %s, commonRightBtnWidth = %s.", Integer.valueOf(view.getWidth()), Integer.valueOf(width));
        View view2 = baseSOSWebViewUI.f174190p4;
        if (view2 != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view2.getLayoutParams();
            layoutParams.rightMargin = width + measuredWidth;
            layoutParams.leftMargin = Math.max(baseSOSWebViewUI.f174198x4.getRight() - ((int) baseSOSWebViewUI.getResources().getDimension(R.dimen.f36518cz)), (int) baseSOSWebViewUI.getResources().getDimension(R.dimen.f36506cn));
            layoutParams.width = -1;
            baseSOSWebViewUI.f174190p4.setLayoutParams(layoutParams);
        }
        View view3 = baseSOSWebViewUI.f174191q4;
        if (view3 != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams2.rightMargin = measuredWidth;
            layoutParams2.leftMargin = baseSOSWebViewUI.f174198x4.getRight() - ((int) baseSOSWebViewUI.getResources().getDimension(R.dimen.f36518cz));
            layoutParams2.width = -1;
            baseSOSWebViewUI.f174191q4.setLayoutParams(layoutParams2);
        }
    }
}
