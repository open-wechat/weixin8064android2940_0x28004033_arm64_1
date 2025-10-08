package com.tencent.mm.plugin.finder.activity.poi.ui;

import com.tencent.mm.modelgeo.Addr;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import wq4.v71;

/* loaded from: classes10.dex */
public final class m implements o20.e {

    /* renamed from: a */
    public final /* synthetic */ FinderPoiLbsListUI f96174a;

    public m(FinderPoiLbsListUI finderPoiLbsListUI) {
        this.f96174a = finderPoiLbsListUI;
    }

    @Override // o20.e
    public final void onLocationAddr(Addr addr) {
        m2.j("Finder.FinderPoiLbsListUI", "get info %s", addr.toString());
        FinderPoiLbsListUI finderPoiLbsListUI = this.f96174a;
        if (finderPoiLbsListUI.C.length() == 0) {
            String locality = addr.f66776g;
            kotlin.jvm.internal.o.f(locality, "locality");
            finderPoiLbsListUI.C = locality;
        }
        if (finderPoiLbsListUI.C.length() > 0) {
            String cityName = finderPoiLbsListUI.C;
            finderPoiLbsListUI.getClass();
            kotlin.jvm.internal.o.g(cityName, "cityName");
            ArrayList arrayList = finderPoiLbsListUI.f96112r;
            v71 v71Var = new v71();
            v71Var.set(1, cityName);
            arrayList.add(new l22.e(v71Var, 3, false, null, null, null, false, 124, null));
        }
    }
}
