package g01;

import android.os.Build;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.security.ui.SecurityAccountVerifyUI;
import com.tencent.mm.sdk.platformtools.x8;
import rg0.j1;
import rz0.d1;
import tq4.tg;
import tw4.e1;
import vn.w0;
import wq4.vg;

/* loaded from: classes7.dex */
public class n0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SecurityAccountVerifyUI f234545d;

    public n0(SecurityAccountVerifyUI securityAccountVerifyUI) {
        this.f234545d = securityAccountVerifyUI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        d1 d1Var;
        SecurityAccountVerifyUI securityAccountVerifyUI = this.f234545d;
        String strTrim = securityAccountVerifyUI.f68990f.getText().toString().trim();
        if (x8.K0(strTrim)) {
            e1.i(securityAccountVerifyUI, R.string.ahp, R.string.yv);
            return true;
        }
        securityAccountVerifyUI.hideVKB();
        securityAccountVerifyUI.f68997p = d01.j.a(securityAccountVerifyUI);
        String str = Build.MANUFACTURER + "-" + w0.m();
        securityAccountVerifyUI.getClass();
        if (securityAccountVerifyUI.f69000s) {
            d1Var = new d1(securityAccountVerifyUI.f68995n, 11, strTrim, 0, "", securityAccountVerifyUI.f68997p, str);
        } else {
            String str2 = securityAccountVerifyUI.f68995n;
            String str3 = securityAccountVerifyUI.f68996o;
            String str4 = securityAccountVerifyUI.f68997p;
            qu0.g gVar = new qu0.g(str2, 11, strTrim, 0, "", str3);
            vg vgVar = ((tg) gVar.f340166d.getReqObj()).f366669a;
            vgVar.f412482o = str4;
            vgVar.f412483p = str;
            d1Var = gVar;
        }
        j1.d().g(d1Var);
        securityAccountVerifyUI.f68999r = e1.P(securityAccountVerifyUI, securityAccountVerifyUI.getString(R.string.yv), securityAccountVerifyUI.getString(R.string.ahe), true, true, new m0(this, d1Var));
        return true;
    }
}
