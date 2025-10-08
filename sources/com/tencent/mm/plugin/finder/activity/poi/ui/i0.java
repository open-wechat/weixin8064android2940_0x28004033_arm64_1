package com.tencent.mm.plugin.finder.activity.poi.ui;

import com.tencent.mm.modelgeo.Addr;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import wq4.v71;

/* loaded from: classes10.dex */
public final class i0 implements o20.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderPoiNormalLbsListUI f96164a;

    public i0(FinderPoiNormalLbsListUI finderPoiNormalLbsListUI) {
        this.f96164a = finderPoiNormalLbsListUI;
    }

    @Override // o20.e
    public final void onLocationAddr(Addr addr) {
        m2.j("Finder.FinderPoiLbsListNewUI", "get info %s", addr.toString());
        FinderPoiNormalLbsListUI finderPoiNormalLbsListUI = this.f96164a;
        if (finderPoiNormalLbsListUI.f96128w.length() == 0) {
            String locality = addr.f66776g;
            kotlin.jvm.internal.o.f(locality, "locality");
            finderPoiNormalLbsListUI.f96128w = locality;
        }
        if (finderPoiNormalLbsListUI.f96128w.length() > 0) {
            String str = finderPoiNormalLbsListUI.f96128w;
            ArrayList arrayList = finderPoiNormalLbsListUI.f96121J.f96146a;
            v71 v71Var = new v71();
            v71Var.set(1, str);
            arrayList.add(new l22.e(v71Var, 3, false, null, null, null, false, 124, null));
        }
    }
}
