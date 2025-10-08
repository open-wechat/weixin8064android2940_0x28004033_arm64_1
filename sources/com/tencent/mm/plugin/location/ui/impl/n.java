package com.tencent.mm.plugin.location.ui.impl;

import com.tencent.tencentmap.mapsdk.maps.TencentMap;

/* loaded from: classes12.dex */
public final class n implements TencentMap.OnScaleViewChangedListener {

    /* renamed from: a */
    public final /* synthetic */ CustomIndoorPicker f136178a;

    public n(CustomIndoorPicker customIndoorPicker) {
        this.f136178a = customIndoorPicker;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap.OnScaleViewChangedListener
    public void onScaleViewChanged(float f16) {
        CustomIndoorPicker customIndoorPicker = this.f136178a;
        customIndoorPicker.f136029i2 = f16;
        if (f16 > 20.0f || customIndoorPicker.f136027g2 == null || customIndoorPicker.f136028h2 == null) {
            customIndoorPicker.setVisibility(8);
        } else {
            customIndoorPicker.setVisibility(0);
        }
    }
}
