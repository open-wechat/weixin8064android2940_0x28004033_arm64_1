package com.tencent.mm.plugin.fav.ui.detail;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import vz1.u2;
import vz1.y2;

/* loaded from: classes13.dex */
public class y0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FavoriteSightDetailUI f95222d;

    public y0(FavoriteSightDetailUI favoriteSightDetailUI) {
        this.f95222d = favoriteSightDetailUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws NoSuchAlgorithmException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/detail/FavoriteSightDetailUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (gp.b.C(view.getContext()) || gp.b.v(view.getContext()) || gp.b.e(view.getContext())) {
            ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/detail/FavoriteSightDetailUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        FavoriteSightDetailUI favoriteSightDetailUI = this.f95222d;
        m2.j("MicroMsg.FavoriteSightDetailUI", "click item favid %d, localid %d, itemstatus %d", Integer.valueOf(favoriteSightDetailUI.f95057s.field_id), Long.valueOf(favoriteSightDetailUI.f95057s.field_localId), Integer.valueOf(favoriteSightDetailUI.f95057s.field_itemStatus));
        if (!favoriteSightDetailUI.f95057s.P0()) {
            vz1.d2 d2Var = favoriteSightDetailUI.f95057s;
            if (d2Var.field_itemStatus == 8) {
                if (x8.K0(favoriteSightDetailUI.f95058t.f416107s)) {
                    FavoriteSightDetailUI.O6(favoriteSightDetailUI, false, view.getContext());
                    ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/detail/FavoriteSightDetailUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    return;
                }
            } else if (d2Var.Q0() || favoriteSightDetailUI.f95057s.V0()) {
                if (favoriteSightDetailUI.f95054p.getVisibility() == 8) {
                    favoriteSightDetailUI.Q6(false);
                }
                ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/detail/FavoriteSightDetailUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
        } else if (vz1.o1.d0(favoriteSightDetailUI.f95058t)) {
            y2.b(u2.EnterFullScreen, favoriteSightDetailUI.f95057s);
            FavoriteSightDetailUI.O6(favoriteSightDetailUI, true, view.getContext());
            ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/detail/FavoriteSightDetailUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        } else {
            if (x8.K0(favoriteSightDetailUI.f95058t.f416107s)) {
                FavoriteSightDetailUI.O6(favoriteSightDetailUI, false, view.getContext());
                ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/detail/FavoriteSightDetailUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            m2.s("MicroMsg.FavoriteSightDetailUI", "? info is done, source file not exist, cdn data url is not null", null);
        }
        if (favoriteSightDetailUI.f95057s.S0()) {
            vz1.o1.u0(favoriteSightDetailUI.f95057s, true);
        } else {
            vz1.o1.t0(favoriteSightDetailUI.f95057s, true);
        }
        favoriteSightDetailUI.Q6(false);
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/detail/FavoriteSightDetailUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
