package com.tencent.mm.plugin.finder.live.widget;

import android.view.MenuItem;
import org.json.JSONException;
import wq4.sq1;

/* loaded from: classes9.dex */
public final class uu implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wu f113346d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sq1 f113347e;

    public uu(wu wuVar, sq1 sq1Var) {
        this.f113346d = wuVar;
        this.f113347e = sq1Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException {
        if (menuItem.getItemId() == 4) {
            wu wuVar = this.f113346d;
            wuVar.getClass();
            StringBuilder sb6 = new StringBuilder("stop play song ");
            sq1 sq1Var = this.f113347e;
            sb6.append(sq1Var.f410093e);
            sb6.append(", name: ");
            sb6.append(sq1Var.f410100o.f412736d.f411871e);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveRequestSingingSongWidget", sb6.toString(), null);
            r82.o2 o2Var = (r82.o2) wuVar.f113561b.controller(r82.o2.class);
            if (o2Var != null) {
                o2Var.S3(sq1Var, new vu(wuVar));
            }
            wuVar.e(2, od2.f9.f318162n, 2, sq1Var.f410100o.f412736d);
        }
    }
}
