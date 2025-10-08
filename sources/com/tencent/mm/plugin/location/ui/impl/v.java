package com.tencent.mm.plugin.location.ui.impl;

import com.tencent.mapsdk.raster.model.MapPoi;
import com.tencent.tencentmap.mapsdk.map.TencentMap;

/* loaded from: classes11.dex */
public class v implements TencentMap.OnMapPoiClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f136232a;

    public v(w wVar) {
        this.f136232a = wVar;
    }

    @Override // com.tencent.tencentmap.mapsdk.map.TencentMap.OnMapPoiClickListener
    public void onClicked(MapPoi mapPoi) {
        this.f136232a.l(mapPoi.getPosition());
    }
}
