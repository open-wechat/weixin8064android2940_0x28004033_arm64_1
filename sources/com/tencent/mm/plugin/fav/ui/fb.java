package com.tencent.mm.plugin.fav.ui;

import android.content.res.Resources;
import android.view.View;
import android.widget.AdapterView;

/* loaded from: classes13.dex */
public class fb implements AdapterView.OnItemLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavoriteIndexUI f95295d;

    public fb(FavoriteIndexUI favoriteIndexUI) {
        this.f95295d = favoriteIndexUI;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) throws Resources.NotFoundException {
        FavoriteIndexUI favoriteIndexUI = this.f95295d;
        if (i16 < favoriteIndexUI.f94732i.getHeaderViewsCount()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavoriteIndexUI", "on header view long click, ignore", null);
            return true;
        }
        int i17 = FavoriteIndexUI.Y;
        o55.r rVar = new o55.r(favoriteIndexUI.getContext(), view);
        rVar.C = true;
        rVar.f316751y = new gb(favoriteIndexUI, i16, j16);
        rVar.f316750x = new jb(favoriteIndexUI, i16, view);
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i18 = iArr[0];
        rVar.n((i18 + view.getWidth()) / 2, iArr[1]);
        return true;
    }
}
