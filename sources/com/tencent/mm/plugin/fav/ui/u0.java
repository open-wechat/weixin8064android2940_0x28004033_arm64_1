package com.tencent.mm.plugin.fav.ui;

import android.widget.ListAdapter;

/* loaded from: classes13.dex */
public class u0 implements vz1.v1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FavCleanUI f95794a;

    public u0(FavCleanUI favCleanUI) {
        this.f95794a = favCleanUI;
    }

    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavCleanUI", "FavCleanFirstLoader onRefreshed()", null);
        int i16 = FavCleanUI.f94766y;
        FavCleanUI favCleanUI = this.f95794a;
        favCleanUI.getClass();
        favCleanUI.f94767e = new fa(com.tencent.mm.sdk.platformtools.a3.f181960a, 16);
        com.tencent.mm.plugin.fav.ui.adapter.c cVar = new com.tencent.mm.plugin.fav.ui.adapter.c(com.tencent.mm.sdk.platformtools.a3.f181960a, favCleanUI.f94767e, true);
        favCleanUI.f94768f = cVar;
        cVar.f94927y = favCleanUI;
        favCleanUI.f94770h.setAdapter((ListAdapter) cVar);
        favCleanUI.f94770h.setOnItemClickListener(new v0(favCleanUI));
        favCleanUI.f94770h.setOnTouchListener(null);
        favCleanUI.f94770h.setOnItemLongClickListener(null);
        FavCleanUI.K6(favCleanUI);
    }
}
