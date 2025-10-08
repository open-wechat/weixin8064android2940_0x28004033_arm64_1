package com.tencent.mm.plugin.nearby.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.l2;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class f0 implements ru0.c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NearbyFriendsUI f143310d;

    public f0(NearbyFriendsUI nearbyFriendsUI) {
        this.f143310d = nearbyFriendsUI;
    }

    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        NearbyFriendsUI nearbyFriendsUI = this.f143310d;
        if (nearbyFriendsUI.f143277x) {
            return false;
        }
        nearbyFriendsUI.f143277x = true;
        if (nearbyFriendsUI.C) {
            r3 r3Var = nearbyFriendsUI.f143261e;
            if (r3Var != null) {
                r3Var.dismiss();
                nearbyFriendsUI.f143261e = null;
            }
            com.tencent.mm.plugin.report.service.f0.e(11);
            return false;
        }
        if (z16) {
            r3 r3Var2 = nearbyFriendsUI.f143261e;
            if (r3Var2 != null) {
                r3Var2.setMessage(nearbyFriendsUI.getString(R.string.f48432h61));
            }
            int i17 = (int) d17;
            nearbyFriendsUI.f143279z = new m0(nearbyFriendsUI, f17, f16, i17);
            nearbyFriendsUI.f143264h = new sb3.f(nearbyFriendsUI.f143270q, f16, f17, i17, i16, "", "");
            rg0.j1.d().g(nearbyFriendsUI.f143264h);
        } else {
            com.tencent.mm.plugin.report.service.f0.e(11);
            r3 r3Var3 = nearbyFriendsUI.f143261e;
            if (r3Var3 != null) {
                r3Var3.dismiss();
                nearbyFriendsUI.f143261e = null;
            }
            View viewFindViewById = nearbyFriendsUI.findViewById(R.id.k5p);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/nearby/ui/NearbyFriendsUI$4", "onGetLocation", "(ZFFIDDD)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/nearby/ui/NearbyFriendsUI$4", "onGetLocation", "(ZFFIDDD)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            nearbyFriendsUI.f143263g.setVisibility(8);
            nearbyFriendsUI.f143275v = true;
            if (!nearbyFriendsUI.B && !l2.a()) {
                NearbyFriendsUI nearbyFriendsUI2 = this.f143310d;
                nearbyFriendsUI2.B = true;
                tw4.e1.B(nearbyFriendsUI2, nearbyFriendsUI2.getString(R.string.fs_), nearbyFriendsUI.getString(R.string.f46545yv), nearbyFriendsUI.getString(R.string.g6z), nearbyFriendsUI.getString(R.string.f46319sg), false, new e0(this), null);
            }
        }
        return false;
    }
}
