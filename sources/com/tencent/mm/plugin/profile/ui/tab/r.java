package com.tencent.mm.plugin.profile.ui.tab;

import android.view.MenuItem;
import tw4.t4;

/* loaded from: classes13.dex */
public final class r implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f145318d;

    public r(u uVar) {
        this.f145318d = uVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 4) {
            u uVar = this.f145318d;
            fg3.g.d(uVar.f145345b.f400830d.f400787d, 1703, uVar.f145347d, uVar.f145344a.getIntent());
            u.a(uVar, false);
        }
    }
}
