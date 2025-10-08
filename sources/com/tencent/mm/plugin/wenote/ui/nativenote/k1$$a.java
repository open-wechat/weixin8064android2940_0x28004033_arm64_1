package com.tencent.mm.plugin.wenote.ui.nativenote;

import android.view.MenuItem;
import android.view.View;
import java.util.HashMap;
import tw4.r4;

/* loaded from: classes2.dex */
public final /* synthetic */ class k1$$a implements r4 {
    @Override // tw4.r4
    public final void a(View view, int i16, MenuItem menuItem) {
        zh1.u uVarAa;
        if (menuItem.getItemId() != 15 || (uVarAa = ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).aa()) == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("btn_scene", 6);
        uVarAa.c(view, map, null);
    }
}
