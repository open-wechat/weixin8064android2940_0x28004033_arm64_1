package com.tencent.mm.plugin.car_license_plate.ui;

import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import androidx.lifecycle.x;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\b\u0010\u0004\u001a\u00020\u0003H\u0007\u00a8\u0006\u0005"}, d2 = {"com/tencent/mm/plugin/car_license_plate/ui/CarLicensePlateEditUI$onPostCreate$5$reactiveSizeHelper$1", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Landroidx/lifecycle/x;", "Loh5/f0;", "onActivityDestroyed", "plugin-car-license-plate_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class CarLicensePlateEditUI$onPostCreate$5$reactiveSizeHelper$1 implements ViewTreeObserver.OnGlobalLayoutListener, x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f89244d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CarLicensePlateEditUI f89245e;

    public CarLicensePlateEditUI$onPostCreate$5$reactiveSizeHelper$1(LinearLayout linearLayout, CarLicensePlateEditUI carLicensePlateEditUI) {
        this.f89244d = linearLayout;
        this.f89245e = carLicensePlateEditUI;
    }

    @l0(m.ON_DESTROY)
    public final void onActivityDestroyed() {
        ViewTreeObserver viewTreeObserver = this.f89244d.getViewTreeObserver();
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnGlobalLayoutListener(this);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        LinearLayout linearLayout = this.f89244d;
        if (linearLayout.isLaidOut()) {
            int i16 = CarLicensePlateEditUI.f89239m;
            CarLicensePlateEditUI carLicensePlateEditUI = this.f89245e;
            if (carLicensePlateEditUI.getContentView().isLaidOut()) {
                float measuredWidth = linearLayout.getMeasuredWidth() > carLicensePlateEditUI.getContentView().getMeasuredWidth() ? carLicensePlateEditUI.getContentView().getMeasuredWidth() / linearLayout.getMeasuredWidth() : 1.0f;
                linearLayout.setScaleX(measuredWidth);
                linearLayout.setScaleY(measuredWidth);
            }
        }
    }
}
