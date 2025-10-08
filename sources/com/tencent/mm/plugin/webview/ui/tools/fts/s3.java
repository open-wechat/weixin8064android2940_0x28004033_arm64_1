package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.animation.ValueAnimator;
import android.view.View;
import org.json.JSONException;

/* loaded from: classes6.dex */
public class s3 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public boolean f174595d = false;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f174596e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f174597f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FTSWeAppBaseWebViewUI f174598g;

    public s3(FTSWeAppBaseWebViewUI fTSWeAppBaseWebViewUI, int i16, View view) {
        this.f174598g = fTSWeAppBaseWebViewUI;
        this.f174596e = i16;
        this.f174597f = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) throws JSONException {
        Integer num = (Integer) valueAnimator.getAnimatedValue();
        float fIntValue = num.intValue();
        int i16 = this.f174596e;
        float f16 = fIntValue / i16;
        if (f16 <= 0.18d && !this.f174595d) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSWeAppBaseWebViewUI", "ljd x:value:%d, originalWidth:%d\uff0c progress:%f", Integer.valueOf(num.intValue()), Integer.valueOf(i16), Float.valueOf(f16));
            this.f174595d = true;
            FTSWeAppBaseWebViewUI fTSWeAppBaseWebViewUI = this.f174598g;
            if (fTSWeAppBaseWebViewUI.D4) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSWeAppBaseWebViewUI", "ljd ljd x:finish", null);
                fTSWeAppBaseWebViewUI.D4 = false;
                fTSWeAppBaseWebViewUI.P9();
                fTSWeAppBaseWebViewUI.finish();
            }
        }
        View view = this.f174597f;
        view.getLayoutParams().width = num.intValue();
        view.requestLayout();
    }
}
