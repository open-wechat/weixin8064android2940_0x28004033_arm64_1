package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.Color;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;

/* loaded from: classes3.dex */
public final class sv implements com.google.android.material.appbar.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ yw f108319a;

    public sv(yw ywVar) {
        this.f108319a = ywVar;
    }

    @Override // com.google.android.material.appbar.e
    public void a(AppBarLayout view, int i16) {
        kotlin.jvm.internal.o.g(view, "view");
        float fAbs = Math.abs(i16 * 1.0f);
        yw ywVar = this.f108319a;
        float totalScrollRange = fAbs / (ywVar.f109175p0 != null ? r0.getTotalScrollRange() : ywVar.f109184x0);
        RoundCornerRelativeLayout roundCornerRelativeLayout = ywVar.S;
        int i17 = ywVar.f109186y0;
        ywVar.getClass();
        roundCornerRelativeLayout.setBackgroundColor(Color.argb((int) (Color.alpha(i17) * totalScrollRange), Color.red(i17), Color.green(i17), Color.blue(i17)));
        com.tencent.mm.sdk.platformtools.m2.j(ywVar.f109176q, "onOffsetChanged fraction:" + totalScrollRange, null);
    }
}
