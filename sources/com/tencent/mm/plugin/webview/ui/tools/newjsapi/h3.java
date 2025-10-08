package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class h3 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176086d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f176087e;

    public h3(int i16, gj4.j jVar, int i17, boolean z16, int i18) {
        this.f176086d = jVar;
        this.f176087e = z16;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        gj4.j jVar = this.f176086d;
        g4Var.h(2147483646, jVar.f247396a.getString(R.string.hr_), R.raw.icons_filled_share, jVar.f247396a.getResources().getColor(R.color.f35342m));
        g4Var.h(2147483645, jVar.f247396a.getString(R.string.hra), R.raw.bottomsheet_icon_moment, 0);
        if (this.f176087e) {
            g4Var.h(2147483644, jVar.f247396a.getString(R.string.f48565o30), R.raw.subscriptions_filled, jVar.f247396a.getResources().getColor(R.color.Indigo_100));
        }
    }
}
