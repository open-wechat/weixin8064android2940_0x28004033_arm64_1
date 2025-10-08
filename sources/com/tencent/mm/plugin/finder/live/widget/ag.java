package com.tencent.mm.plugin.finder.live.widget;

import android.view.MenuItem;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class ag implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ eg f111246d;

    public ag(eg egVar, int i16, int i17) {
        this.f111246d = egVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        eg egVar = this.f111246d;
        int i17 = egVar.L;
        int itemId = menuItem.getItemId();
        TextView textView = egVar.H;
        if (itemId == 0) {
            egVar.L = 1;
            textView.setText(egVar.getContext().getString(R.string.f47428lu2));
        } else if (itemId == 1) {
            egVar.L = 2;
            textView.setText(egVar.getContext().getString(R.string.luo));
        }
        if (i17 != egVar.L) {
            egVar.j();
        }
    }
}
