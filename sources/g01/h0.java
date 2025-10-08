package g01;

import com.tencent.mm.R;
import com.tencent.mm.plugin.account.security.ui.SecurityAccountVerifyUI;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes6.dex */
public class h0 implements d4 {

    /* renamed from: d */
    public final /* synthetic */ SecurityAccountVerifyUI f234533d;

    public h0(SecurityAccountVerifyUI securityAccountVerifyUI) {
        this.f234533d = securityAccountVerifyUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        SecurityAccountVerifyUI securityAccountVerifyUI = this.f234533d;
        int iIntValue = ((Integer) securityAccountVerifyUI.f68992h.getTag()).intValue();
        if (iIntValue <= 1) {
            securityAccountVerifyUI.f68994m.setVisibility(0);
            securityAccountVerifyUI.f68992h.setVisibility(8);
            return false;
        }
        int i16 = iIntValue - 1;
        securityAccountVerifyUI.f68992h.setTag(Integer.valueOf(i16));
        securityAccountVerifyUI.f68992h.setText(securityAccountVerifyUI.getString(R.string.i80, Integer.valueOf(i16)));
        if (securityAccountVerifyUI.f68992h.getVisibility() != 0) {
            securityAccountVerifyUI.f68992h.setVisibility(0);
        }
        return true;
    }
}
