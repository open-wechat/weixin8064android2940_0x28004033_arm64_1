package com.tencent.mm.plugin.appbrand.ui;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public final class y3 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public static final y3 f85115d = new y3();

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (i16 == 0) {
            qe.q.f335827a.c(1);
        } else if (i16 == 1) {
            qe.q.f335827a.c(2);
        } else {
            if (i16 != 2) {
                return;
            }
            qe.q.f335827a.c(0);
        }
    }
}
