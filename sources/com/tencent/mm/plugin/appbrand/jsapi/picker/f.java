package com.tencent.mm.plugin.appbrand.jsapi.picker;

import android.view.View;

/* loaded from: classes14.dex */
public interface f {
    Object currentValue();

    View getView();

    void onAttach(ke1.v vVar);

    void onDetach(ke1.v vVar);

    void onHide(ke1.v vVar);

    void onShow(ke1.v vVar);

    default void stopSmoothScrollingAndCalibrateSelectedData() {
    }
}
