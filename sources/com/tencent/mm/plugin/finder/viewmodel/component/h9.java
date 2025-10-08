package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class h9 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f126533d;

    public h9(boolean z16) {
        this.f126533d = z16;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        g4Var.g(1, "feed\u4fe1\u606f", R.raw.finder_icons_link);
        g4Var.g(3, "\u5f3a\u5316\u6d41\u68c0\u67e5", R.raw.bottomsheet_icon_refresh);
        g4Var.g(8, "\u6307\u5b9a\u6863\u4f4d", R.raw.bottomsheet_icon_refresh);
        g4Var.g(12, "\u6295\u8bc9query", R.raw.icons_outlined_report_problem);
        g4Var.g(9, "\u64ad\u653e\u4fe1\u606f", R.raw.bottomsheet_icon_refresh);
        if (this.f126533d) {
            g4Var.g(4, "VIDEO\u4fe1\u606f", R.raw.bottomsheet_icon_brower);
            g4Var.g(5, "\u8f6c\u53d1\u89c6\u9891\u6587\u4ef6", R.raw.bottomsheet_icon_transmit);
        }
        g4Var.g(2, "\u62f7\u8d1dfeed\u5168\u91cf\u4fe1\u606f", R.raw.bottomsheet_icon_star);
        g4Var.g(6, "\u62f7\u8d1dfeed\u70b9\u8d5e\u4fe1\u606f", R.raw.bottomsheet_icon_star);
        g4Var.g(10, "\u7ec4\u4ef6\u4f18\u5148\u7ea7", R.raw.bottomsheet_icon_star);
        g4Var.g(11, "H5\u534a\u5c4fdebug", R.raw.bottomsheet_icon_brower);
    }
}
