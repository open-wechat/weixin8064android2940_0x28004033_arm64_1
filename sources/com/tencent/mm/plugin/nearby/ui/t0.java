package com.tencent.mm.plugin.nearby.ui;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.x8;
import nt0.na;
import r53.i3;

/* loaded from: classes9.dex */
public class t0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ NearbyPersonalInfoUI f143392d;

    public t0(NearbyPersonalInfoUI nearbyPersonalInfoUI) {
        this.f143392d = nearbyPersonalInfoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        NearbyPersonalInfoUI nearbyPersonalInfoUI = this.f143392d;
        if (nearbyPersonalInfoUI.f143282f != -1) {
            na naVarA = na.a();
            naVarA.f314349b = nearbyPersonalInfoUI.f143282f;
            na.e(naVarA);
        }
        na naVarB = na.b();
        if (naVarB == null) {
            tw4.e1.m(nearbyPersonalInfoUI.getContext(), R.string.h78, R.string.yv, new v0(nearbyPersonalInfoUI));
        } else {
            String strD = naVarB.d();
            if (strD == null) {
                strD = "";
            }
            naVarB.c();
            boolean z16 = x8.f182599a;
            int i16 = naVarB.f314349b;
            if (x8.K0(strD) || i16 == 0) {
                tw4.e1.m(nearbyPersonalInfoUI.getContext(), R.string.h78, R.string.yv, new v0(nearbyPersonalInfoUI));
            } else {
                oo4.a.a(nearbyPersonalInfoUI.getContext(), new Intent());
                na naVarA2 = na.a();
                if (i16 != -1) {
                    naVarA2.f314349b = i16;
                }
                ((lv0.b0) ((u1) ((i3) rg0.j1.s(i3.class))).Ma()).f(new s53.h0(1, na.e(naVarA2)));
                nearbyPersonalInfoUI.finish();
            }
        }
        return true;
    }
}
