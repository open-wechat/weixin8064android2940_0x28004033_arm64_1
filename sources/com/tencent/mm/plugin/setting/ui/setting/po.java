package com.tencent.mm.plugin.setting.ui.setting;

import android.content.res.Resources;
import android.view.MenuItem;
import java.util.HashSet;

/* loaded from: classes7.dex */
public class po implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ qo f151917d;

    public po(qo qoVar) {
        this.f151917d = qoVar;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws Resources.NotFoundException {
        rg0.j1.i();
        rg0.j1.n().f345592b.s(com.tencent.mm.plugin.appbrand.jsapi.pay.x.CTRL_INDEX, this.f151917d.f151944d.f151363w);
        UnfamiliarContactDetailUI unfamiliarContactDetailUI = this.f151917d.f151944d;
        HashSet hashSet = unfamiliarContactDetailUI.f151362v;
        unfamiliarContactDetailUI.M6(true);
        if (i16 == 0) {
            ep.f151545d += hashSet.size();
        } else if (i16 == 1) {
            ep.f151544c += hashSet.size();
        }
        ((rd5.t0) rd5.t0.f344539d).g(new io(unfamiliarContactDetailUI, hashSet, i16));
        UnfamiliarContactDetailUI.K6(this.f151917d.f151944d, false);
        wo woVar = this.f151917d.f151944d.f151358r;
        if (woVar != null) {
            woVar.notifyDataSetChanged();
        }
    }
}
