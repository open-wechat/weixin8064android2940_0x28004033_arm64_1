package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import com.google.android.material.appbar.AppBarLayout;

/* loaded from: classes2.dex */
public final class sn implements com.google.android.material.appbar.g {

    /* renamed from: a */
    public final /* synthetic */ lo f127787a;

    /* renamed from: b */
    public final /* synthetic */ View f127788b;

    public sn(lo loVar, View view) {
        this.f127787a = loVar;
        this.f127788b = view;
    }

    @Override // com.google.android.material.appbar.e
    public final void a(AppBarLayout appBarLayout, int i16) {
        lo loVar = this.f127787a;
        loVar.f127035m = loVar.B3().f429290b.getTotalScrollRange();
        loVar.f127036n = Math.abs(i16);
        if (this.f127788b.getHeight() < loVar.B3().f429294f.getMinimumHeight()) {
            loVar.f127034i = true;
            loVar.f127037o = false;
        } else {
            int i17 = loVar.f127035m;
            loVar.f127034i = i17 == 0 || ((double) (((float) loVar.f127036n) / ((float) i17))) < 0.5d;
        }
        loVar.G3();
    }
}
