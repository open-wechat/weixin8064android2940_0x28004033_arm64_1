package com.tencent.mm.plugin.nearby.ui;

import android.view.MenuItem;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.x7;
import r53.i3;
import tw4.t4;

/* loaded from: classes7.dex */
public class x0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NearbySayHiListUI f143398d;

    public x0(NearbySayHiListUI nearbySayHiListUI) {
        this.f143398d = nearbySayHiListUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        rg0.j1.b().c();
        s53.u uVarCa = ((u1) ((i3) rg0.j1.s(i3.class))).Ca();
        NearbySayHiListUI nearbySayHiListUI = this.f143398d;
        ((x7) uVarCa).x0(String.valueOf(nearbySayHiListUI.f143294s));
        nearbySayHiListUI.f143284f.f();
        int i17 = nearbySayHiListUI.f143287i;
        if (i17 > 0) {
            nearbySayHiListUI.f143287i = i17 - 1;
        }
        if (nearbySayHiListUI.f143287i == 0) {
            TextView textView = (TextView) nearbySayHiListUI.findViewById(R.id.dfo);
            textView.setText(R.string.i8k);
            textView.setVisibility(0);
            nearbySayHiListUI.enableOptionMenu(false);
        }
    }
}
