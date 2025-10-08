package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.Color;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;

/* loaded from: classes3.dex */
public final class ls implements com.google.android.material.appbar.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ bu f107367a;

    public ls(bu buVar) {
        this.f107367a = buVar;
    }

    @Override // com.google.android.material.appbar.e
    public void a(AppBarLayout view, int i16) {
        kotlin.jvm.internal.o.g(view, "view");
        float fAbs = Math.abs(i16 * 1.0f);
        bu buVar = this.f107367a;
        float totalScrollRange = fAbs / (buVar.f106156s1 != null ? r0.getTotalScrollRange() : buVar.f106158t1);
        RoundCornerRelativeLayout roundCornerRelativeLayout = buVar.Y;
        int i17 = buVar.f106160u1;
        buVar.getClass();
        roundCornerRelativeLayout.setBackgroundColor(Color.argb((int) (Color.alpha(i17) * totalScrollRange), Color.red(i17), Color.green(i17), Color.blue(i17)));
        com.tencent.mm.sdk.platformtools.m2.j(buVar.f106153r, "onOffsetChanged fraction:" + totalScrollRange, null);
    }
}
