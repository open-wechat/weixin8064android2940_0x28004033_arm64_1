package com.tencent.mm.plugin.location.ui.impl;

import com.tencent.mapsdk.raster.model.IndoorBuilding;
import com.tencent.mapsdk.raster.model.IndoorLevel;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.tencentmap.mapsdk.map.TencentMap;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public final class m implements TencentMap.OnIndoorStateChangeListener {

    /* renamed from: a */
    public final /* synthetic */ CustomIndoorPicker f136170a;

    /* renamed from: b */
    public final /* synthetic */ TencentMap f136171b;

    /* renamed from: c */
    public final /* synthetic */ g f136172c;

    public m(CustomIndoorPicker customIndoorPicker, TencentMap tencentMap, g gVar) {
        this.f136170a = customIndoorPicker;
        this.f136171b = tencentMap;
        this.f136172c = gVar;
    }

    @Override // com.tencent.tencentmap.mapsdk.map.TencentMap.OnIndoorStateChangeListener
    public boolean onIndoorBuildingDeactivated() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CustomIndoorPicker", "onIndoorBuildingDeactivated, lat, lng(%s)", this.f136171b.getMapCenter());
        CustomIndoorPicker customIndoorPicker = this.f136170a;
        customIndoorPicker.f136026f2 = 0;
        customIndoorPicker.f136027g2 = null;
        customIndoorPicker.f136028h2 = null;
        customIndoorPicker.setVisibility(8);
        return false;
    }

    @Override // com.tencent.tencentmap.mapsdk.map.TencentMap.OnIndoorStateChangeListener
    public boolean onIndoorBuildingFocused() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CustomIndoorPicker", "onIndoorBuildingFocused", null);
        this.f136170a.f136026f2 = 1;
        return false;
    }

    @Override // com.tencent.tencentmap.mapsdk.map.TencentMap.OnIndoorStateChangeListener
    public boolean onIndoorLevelActivated(IndoorBuilding building) {
        String str;
        kotlin.jvm.internal.o.g(building, "building");
        List<IndoorLevel> levels = building.getLevels();
        String buidlingId = building.getBuidlingId();
        final CustomIndoorPicker customIndoorPicker = this.f136170a;
        boolean zEquals = buidlingId.equals(customIndoorPicker.f136027g2);
        TencentMap tencentMap = this.f136171b;
        if (!zEquals) {
            customIndoorPicker.f136027g2 = building.getBuidlingId();
            customIndoorPicker.getClass();
            List<IndoorLevel> levels2 = building.getLevels();
            ArrayList arrayList = new ArrayList();
            kotlin.jvm.internal.o.d(levels2);
            for (IndoorLevel indoorLevel : levels2) {
                kotlin.jvm.internal.o.d(indoorLevel);
                arrayList.add(new i(customIndoorPicker, indoorLevel));
            }
            customIndoorPicker.setAdapter(new j(arrayList, new c75.s() { // from class: com.tencent.mm.plugin.location.ui.impl.CustomIndoorPicker$buildItemConverts$1
                @Override // c75.s
                public c75.r getItemConvert(int type) {
                    return new h(customIndoorPicker);
                }
            }));
            if (customIndoorPicker.f136029i2 <= 20.0f) {
                customIndoorPicker.setVisibility(0);
            }
            androidx.recyclerview.widget.c2 adapter = customIndoorPicker.getAdapter();
            kotlin.jvm.internal.o.e(adapter, "null cannot be cast to non-null type com.tencent.mm.view.recyclerview.WxRecyclerAdapter<com.tencent.mm.plugin.location.ui.impl.CustomIndoorPicker.IndoorLevelItem>");
            ((WxRecyclerAdapter) adapter).A = new k(tencentMap, customIndoorPicker);
        }
        if (kotlin.jvm.internal.o.b(customIndoorPicker.f136027g2, customIndoorPicker.f136024d2) && customIndoorPicker.f136028h2 == null && (str = customIndoorPicker.f136025e2) != null) {
            customIndoorPicker.f136028h2 = str;
            tencentMap.setIndoorFloor(customIndoorPicker.f136027g2, str);
        } else if (!levels.isEmpty() && building.getActiveLevelIndex() < levels.size()) {
            customIndoorPicker.f136028h2 = levels.get(building.getActiveLevelIndex()).getName();
        }
        g gVar = this.f136172c;
        if (gVar != null) {
            gVar.onChange();
        }
        androidx.recyclerview.widget.c2 adapter2 = customIndoorPicker.getAdapter();
        if (adapter2 != null) {
            adapter2.notifyDataSetChanged();
        }
        customIndoorPicker.postDelayed(new l(customIndoorPicker, building, levels), 200L);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CustomIndoorPicker", "onIndoorLevelActivated: %s, poiFloor:%s, lat,lng:(%s)", building, customIndoorPicker.f136028h2, tencentMap.getMapCenter());
        return false;
    }
}
