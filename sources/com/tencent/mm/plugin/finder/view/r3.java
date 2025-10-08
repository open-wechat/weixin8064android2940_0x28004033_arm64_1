package com.tencent.mm.plugin.finder.view;

import android.view.MenuItem;

/* loaded from: classes2.dex */
public final class r3 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCollapsibleTextView f124902d;

    public r3(FinderCollapsibleTextView finderCollapsibleTextView) {
        this.f124902d = finderCollapsibleTextView;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (i16 == 0) {
            FinderCollapsibleTextView finderCollapsibleTextView = this.f124902d;
            if (finderCollapsibleTextView.getRealContent() == null) {
                com.tencent.mm.sdk.platformtools.b0.e(finderCollapsibleTextView.getContentTextView().a());
            } else {
                com.tencent.mm.sdk.platformtools.b0.e(finderCollapsibleTextView.getRealContent());
            }
        }
    }
}
