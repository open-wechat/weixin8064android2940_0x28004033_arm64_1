package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes10.dex */
public class s implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f155930d;

    /* renamed from: e */
    public final /* synthetic */ Bitmap f155931e;

    public s(t tVar, View view, Bitmap bitmap) {
        this.f155930d = view;
        this.f155931e = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController$SurfaceThumbJob$1");
        this.f155930d.setBackgroundDrawable(new BitmapDrawable(this.f155931e));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController$SurfaceThumbJob$1");
    }
}
