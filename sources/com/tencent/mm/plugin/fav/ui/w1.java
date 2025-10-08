package com.tencent.mm.plugin.fav.ui;

import android.content.res.Resources;
import android.view.View;
import android.widget.AdapterView;

/* loaded from: classes13.dex */
public class w1 implements AdapterView.OnItemLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ FavFilterUI f95830d;

    public w1(FavFilterUI favFilterUI) {
        this.f95830d = favFilterUI;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) throws Resources.NotFoundException {
        FavFilterUI favFilterUI = this.f95830d;
        if (favFilterUI.f94784e == 2) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavFilterUI", "on edit mode long click, ignore", null);
            return true;
        }
        if (i16 < favFilterUI.f94793q.getHeaderViewsCount()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavFilterUI", "on header view long click, ignore", null);
            return true;
        }
        int[] iArr = favFilterUI.C;
        new o55.r(favFilterUI.getContext(), view).g(view, i16, j16, new p1(favFilterUI, i16), new u1(favFilterUI, i16, view), iArr[0], iArr[1]);
        return true;
    }
}
