package com.tencent.mm.plugin.fav.ui;

import android.content.res.Resources;
import android.view.View;
import android.widget.AdapterView;

/* loaded from: classes13.dex */
public class v4 implements AdapterView.OnItemLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavSearchUI f95813d;

    public v4(FavSearchUI favSearchUI) {
        this.f95813d = favSearchUI;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) throws Resources.NotFoundException {
        FavSearchUI favSearchUI = this.f95813d;
        if (favSearchUI.f94848e == 2) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavSearchUI", "on edit mode long click, ignore", null);
            return true;
        }
        if (i16 < favSearchUI.f94858r.getHeaderViewsCount()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavSearchUI", "on header view long click, ignore", null);
            return true;
        }
        int[] iArr = favSearchUI.K;
        new o55.r(favSearchUI.getContext(), view).g(view, i16, j16, new p4(favSearchUI, i16), new t4(favSearchUI, i16, view), iArr[0], iArr[1]);
        return true;
    }
}
