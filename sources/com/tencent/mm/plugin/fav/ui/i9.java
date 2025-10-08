package com.tencent.mm.plugin.fav.ui;

import android.content.res.Resources;
import android.view.View;
import android.widget.AdapterView;

/* loaded from: classes13.dex */
public final class i9 implements AdapterView.OnItemLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ r9 f95519d;

    public i9(r9 r9Var) {
        this.f95519d = r9Var;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public final boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) throws Resources.NotFoundException {
        r9 r9Var = this.f95519d;
        if (i16 < r9Var.E3().getHeaderViewsCount()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FavSearchManager", "on header view long click, ignore", null);
            return true;
        }
        kotlin.jvm.internal.o.d(view);
        o55.r rVar = new o55.r(r9Var.getContext(), view);
        rVar.C = true;
        rVar.f316751y = new m9(r9Var, i16);
        rVar.f316750x = new q9(r9Var, i16, view);
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i17 = iArr[0];
        rVar.n((i17 + view.getWidth()) / 2, iArr[1]);
        return true;
    }
}
