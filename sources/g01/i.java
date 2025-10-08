package g01;

import android.content.DialogInterface;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.security.ui.MySafeDeviceDetailUI;
import ph5.c1;
import rg0.j1;
import tw4.e1;

/* loaded from: classes10.dex */
public final class i implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MySafeDeviceDetailUI f234534d;

    public i(MySafeDeviceDetailUI mySafeDeviceDetailUI) {
        this.f234534d = mySafeDeviceDetailUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l lVar = new oh5.l("view_id", "delete_device_confirm_alert_confirm_btn");
        int i17 = MySafeDeviceDetailUI.f68958n;
        MySafeDeviceDetailUI mySafeDeviceDetailUI = this.f234534d;
        ((kq1.a) vVar).hc("view_clk", dialogInterface, c1.j(lVar, new oh5.l("is_login", Integer.valueOf(mySafeDeviceDetailUI.N6() ? 1 : 0)), new oh5.l("is_main_device", Integer.valueOf(mySafeDeviceDetailUI.M6() ? 1 : 0))), 28198);
        d01.e eVar = new d01.e((String) ((oh5.n) mySafeDeviceDetailUI.f68960f).getValue());
        j1.d().g(eVar);
        mySafeDeviceDetailUI.f68964m = e1.P(mySafeDeviceDetailUI.getContext(), "", is4.a.r(mySafeDeviceDetailUI.getContext(), R.string.zr), true, true, new h(eVar));
    }
}
