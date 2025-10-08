package com.tencent.mm.plugin.sns.ui;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class dh implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsHeader f158376d;

    public dh(SnsHeader snsHeader) {
        this.f158376d = snsHeader;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        SnsMethodCalculate.markStartTimeMs("onGlobalLayout", "com.tencent.mm.plugin.sns.ui.SnsHeader$9");
        SnsHeader snsHeader = this.f158376d;
        snsHeader.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        if (snsHeader.f157400d.f158637k.getHeight() > snsHeader.f157400d.f158637k.getWidth()) {
            ViewGroup.LayoutParams layoutParams = snsHeader.f157400d.f158637k.getLayoutParams();
            layoutParams.height = snsHeader.f157400d.f158637k.getWidth();
            snsHeader.f157400d.f158637k.setLayoutParams(layoutParams);
        }
        SnsMethodCalculate.markEndTimeMs("onGlobalLayout", "com.tencent.mm.plugin.sns.ui.SnsHeader$9");
    }
}
