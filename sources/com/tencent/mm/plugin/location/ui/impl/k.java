package com.tencent.mm.plugin.location.ui.impl;

import android.view.View;
import com.tencent.tencentmap.mapsdk.map.TencentMap;

/* loaded from: classes12.dex */
public final class k implements c75.u {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TencentMap f136159d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CustomIndoorPicker f136160e;

    public k(TencentMap tencentMap, CustomIndoorPicker customIndoorPicker) {
        this.f136159d = tencentMap;
        this.f136160e = customIndoorPicker;
    }

    @Override // c75.u
    public void G(View itemView, c75.c cVar, int i16) {
        i data = (i) cVar;
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(data, "data");
        this.f136159d.setIndoorFloor(i16);
        super.G(itemView, data, i16);
        CustomIndoorPicker customIndoorPicker = this.f136160e;
        customIndoorPicker.setClickTimes(customIndoorPicker.getClickTimes() + 1);
    }
}
