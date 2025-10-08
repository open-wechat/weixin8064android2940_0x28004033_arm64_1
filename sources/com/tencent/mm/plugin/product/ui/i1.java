package com.tencent.mm.plugin.product.ui;

import android.view.MenuItem;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class i1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ MallProductUI f144501d;

    public i1(MallProductUI mallProductUI) {
        this.f144501d = mallProductUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        MallProductUI mallProductUI = this.f144501d;
        nf3.j jVar = mallProductUI.f144458x.f144563g;
        if (!x8.K0(jVar.f310901d)) {
            rg0.j1.i();
            rg0.j1.n().f345592b.g(new nf3.m(jVar.i(), jVar.f310901d));
        }
        jVar.c();
        mallProductUI.finish();
        return true;
    }
}
