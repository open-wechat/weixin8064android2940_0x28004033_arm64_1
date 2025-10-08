package qz0;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.GetSafeDeviceNameEvent;
import com.tencent.mm.autogen.events.GetSafeDeviceTypeEvent;
import com.tencent.mm.plugin.account.bind.ui.BindMobileVerifyUI;

/* loaded from: classes7.dex */
public class t2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BindMobileVerifyUI f341137d;

    public t2(BindMobileVerifyUI bindMobileVerifyUI) {
        this.f341137d = bindMobileVerifyUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        BindMobileVerifyUI bindMobileVerifyUI = this.f341137d;
        String strTrim = bindMobileVerifyUI.f68818f.getText().toString().trim();
        if (strTrim.equals("")) {
            tw4.e1.i(bindMobileVerifyUI, R.string.ahp, R.string.f46545yv);
            return true;
        }
        bindMobileVerifyUI.hideVKB();
        GetSafeDeviceNameEvent getSafeDeviceNameEvent = new GetSafeDeviceNameEvent();
        getSafeDeviceNameEvent.f51754g.f213278a = bindMobileVerifyUI;
        getSafeDeviceNameEvent.e();
        String str = getSafeDeviceNameEvent.f51755h.f213417a;
        GetSafeDeviceTypeEvent getSafeDeviceTypeEvent = new GetSafeDeviceTypeEvent();
        getSafeDeviceTypeEvent.e();
        rz0.d1 d1Var = new rz0.d1(bindMobileVerifyUI.f68819g, 2, strTrim, 0, "", str, getSafeDeviceTypeEvent.f51756g.f213509a);
        rg0.j1.d().g(d1Var);
        BindMobileVerifyUI bindMobileVerifyUI2 = this.f341137d;
        bindMobileVerifyUI2.f68820h = tw4.e1.P(bindMobileVerifyUI2, bindMobileVerifyUI2.getString(R.string.f46545yv), bindMobileVerifyUI.getString(R.string.ahe), true, true, new s2(this, d1Var));
        return true;
    }
}
