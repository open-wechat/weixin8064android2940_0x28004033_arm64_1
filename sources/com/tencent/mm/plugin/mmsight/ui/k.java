package com.tencent.mm.plugin.mmsight.ui;

import android.graphics.drawable.GradientDrawable;
import android.view.View;

/* loaded from: classes13.dex */
public final class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveMMSightRecordButton f140555d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f140556e;

    public k(ImproveMMSightRecordButton improveMMSightRecordButton, int i16) {
        this.f140555d = improveMMSightRecordButton;
        this.f140556e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ImproveMMSightRecordButton improveMMSightRecordButton = this.f140555d;
        View view = improveMMSightRecordButton.f140345d;
        GradientDrawable gradientDrawable = (GradientDrawable) (view != null ? view.getBackground() : null);
        if (gradientDrawable != null) {
            View view2 = improveMMSightRecordButton.f140345d;
            gradientDrawable.setColor(is4.a.d(view2 != null ? view2.getContext() : null, this.f140556e));
        }
    }
}
