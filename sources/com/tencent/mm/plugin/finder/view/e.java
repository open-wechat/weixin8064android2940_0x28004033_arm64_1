package com.tencent.mm.plugin.finder.view;

import android.view.View;

/* loaded from: classes6.dex */
public final class e implements com.tencent.xweb.g1 {

    /* renamed from: a */
    public final /* synthetic */ h f124094a;

    public e(h hVar) {
        this.f124094a = hVar;
    }

    @Override // com.tencent.xweb.g1
    public void d(int i16, int i17, int i18, int i19, View view) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AnnounceWebViewDialogHelper", "onScrollChanged l:" + i16 + ", t:" + i17 + "  oldl:" + i18 + " oldt:" + i19, null);
    }

    @Override // com.tencent.xweb.g1
    public void e(int i16, int i17, boolean z16, boolean z17, View view) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AnnounceWebViewDialogHelper", "onOverScrolled: scrollX:" + i16 + " scrollY:" + i17 + " clampedX:" + z16 + " clampedY:" + z17, null);
        h hVar = this.f124094a;
        if (z17 && i17 < 200) {
            hVar.f124275a.setAllowVerticalIntercept(true);
        } else {
            if (!z16 || i16 >= 100) {
                return;
            }
            hVar.f124275a.setAllowHorizontalIntercept(true);
        }
    }

    @Override // com.tencent.xweb.g1
    public boolean f(int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29, boolean z16, View view) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AnnounceWebViewDialogHelper", "overScrollBy: deltaX\uff1a" + i16 + " deltaY\uff1a" + i17 + " scrollX\uff1a" + i18 + " scrollY:" + i19 + "  scrollRangeX:" + i26 + " scrollRangeY:" + i27 + " maxOverScrollX:" + i28 + " maxOverScrollY:" + i29 + " isTouchEvent:" + z16, null);
        return false;
    }

    @Override // com.tencent.xweb.g1
    public void g(int i16) {
    }
}
