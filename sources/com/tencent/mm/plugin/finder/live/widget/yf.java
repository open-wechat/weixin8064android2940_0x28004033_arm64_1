package com.tencent.mm.plugin.finder.live.widget;

import android.view.MenuItem;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class yf implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ eg f113694d;

    public yf(eg egVar, int i16, int i17) {
        this.f113694d = egVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        eg egVar = this.f113694d;
        int i17 = egVar.K;
        int itemId = menuItem.getItemId();
        TextView textView = egVar.G;
        if (itemId == 0) {
            egVar.K = 1;
            textView.setText(egVar.getAllFansCntDesc());
        } else if (itemId == 1) {
            egVar.K = 2;
            textView.setText(egVar.getSuperFansCntDesc());
        }
        if (i17 != egVar.K) {
            egVar.j();
        }
    }
}
