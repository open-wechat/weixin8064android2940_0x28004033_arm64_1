package com.tencent.mm.plugin.location.ui.impl;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mapsdk.raster.model.IndoorBuilding;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes9.dex */
public final class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CustomIndoorPicker f136164d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ IndoorBuilding f136165e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f136166f;

    public l(CustomIndoorPicker customIndoorPicker, IndoorBuilding indoorBuilding, List list) {
        this.f136164d = customIndoorPicker;
        this.f136165e = indoorBuilding;
        this.f136166f = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int activeLevelIndex;
        CustomIndoorPicker customIndoorPicker = this.f136164d;
        RecyclerView.LayoutManager layoutManager = customIndoorPicker.getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int iT = ((LinearLayoutManager) layoutManager).t();
        IndoorBuilding indoorBuilding = this.f136165e;
        if (iT < indoorBuilding.getActiveLevelIndex() || indoorBuilding.getActiveLevelIndex() <= 0) {
            RecyclerView.LayoutManager layoutManager2 = this.f136164d.getLayoutManager();
            kotlin.jvm.internal.o.e(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            activeLevelIndex = (((LinearLayoutManager) layoutManager2).x() > indoorBuilding.getActiveLevelIndex() || indoorBuilding.getActiveLevelIndex() >= this.f136166f.size() + (-1)) ? indoorBuilding.getActiveLevelIndex() : indoorBuilding.getActiveLevelIndex() + 1;
        } else {
            activeLevelIndex = indoorBuilding.getActiveLevelIndex() - 1;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(activeLevelIndex));
        Collections.reverse(arrayList);
        ie0.a.d(customIndoorPicker, arrayList.toArray(), "com/tencent/mm/plugin/location/ui/impl/CustomIndoorPicker$bind$1$onIndoorLevelActivated$2", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
        customIndoorPicker.b1(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(customIndoorPicker, "com/tencent/mm/plugin/location/ui/impl/CustomIndoorPicker$bind$1$onIndoorLevelActivated$2", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
    }
}
