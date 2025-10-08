package g01;

import android.content.DialogInterface;
import com.tencent.mm.plugin.account.security.ui.MySafeDeviceDetailUI;
import ph5.c1;

/* loaded from: classes10.dex */
public final class j implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MySafeDeviceDetailUI f234536d;

    public j(MySafeDeviceDetailUI mySafeDeviceDetailUI) {
        this.f234536d = mySafeDeviceDetailUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        int i17 = MySafeDeviceDetailUI.f68958n;
        MySafeDeviceDetailUI mySafeDeviceDetailUI = this.f234536d;
        ((kq1.a) vVar).hc("view_clk", dialogInterface, c1.j(new oh5.l("view_id", "delete_device_confirm_alert_cancel_btn"), new oh5.l("is_login", Integer.valueOf(mySafeDeviceDetailUI.N6() ? 1 : 0)), new oh5.l("is_main_device", Integer.valueOf(mySafeDeviceDetailUI.M6() ? 1 : 0))), 28198);
    }
}
