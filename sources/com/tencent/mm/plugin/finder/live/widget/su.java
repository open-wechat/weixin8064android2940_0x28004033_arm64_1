package com.tencent.mm.plugin.finder.live.widget;

import android.view.MenuItem;
import org.json.JSONException;
import wq4.sq1;

/* loaded from: classes9.dex */
public final class su implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wu f113162d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sq1 f113163e;

    public su(wu wuVar, sq1 sq1Var) {
        this.f113162d = wuVar;
        this.f113163e = sq1Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException {
        int itemId = menuItem.getItemId();
        sq1 sq1Var = this.f113163e;
        wu wuVar = this.f113162d;
        boolean z16 = true;
        if (itemId == 1) {
            wuVar.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveRequestSingingSongWidget", "show tune panel", null);
            g72.a aVar = (g72.a) wuVar.f113561b.controller(g72.a.class);
            if (aVar != null) {
                aVar.O3(1);
            }
            wuVar.e(2, od2.f9.f318156e, 2, sq1Var.f410100o.f412736d);
            return;
        }
        Integer numValueOf = Integer.valueOf(menuItem.getItemId());
        Integer[] numArr = {3, 2};
        int i17 = 0;
        while (true) {
            if (i17 >= 2) {
                z16 = false;
                break;
            } else if (kotlin.jvm.internal.o.b(numArr[i17], numValueOf)) {
                break;
            } else {
                i17++;
            }
        }
        if (z16) {
            wu.a(wuVar, sq1Var);
            wuVar.e(2, sq1Var.f410099n ? od2.f9.f318164p : od2.f9.f318163o, 2, sq1Var.f410100o.f412736d);
        }
    }
}
