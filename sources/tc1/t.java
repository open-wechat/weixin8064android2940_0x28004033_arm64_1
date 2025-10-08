package tc1;

import android.app.Dialog;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.ui.privacy.revoke.AppBrandUserInfoRevokePage;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.e1;
import tw4.u7;

/* loaded from: classes4.dex */
public final class t implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ k0 f363561d;

    public t(k0 k0Var) {
        this.f363561d = k0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        o0 o0Var = (o0) obj;
        m2.j("MicroMsg.AppBrandUserInfoRevokePage", "onChanged#revokeStateObservable, revokeState: " + o0Var, null);
        if (o0Var == null) {
            m2.j("MicroMsg.AppBrandUserInfoRevokePage", "onChanged#revokeStateObservable, revokeState is null", null);
            return;
        }
        int iOrdinal = o0Var.ordinal();
        k0 k0Var = this.f363561d;
        if (iOrdinal == 0) {
            k0Var.getClass();
            m2.j("MicroMsg.AppBrandUserInfoRevokePage", "showRevokingDialog", null);
            Dialog dialog = k0Var.f363524i;
            if (dialog != null) {
                dialog.dismiss();
            }
            k0Var.f363524i = null;
            k0Var.f363524i = e1.P(rc1.c.d(k0Var.f363519d), null, null, true, false, null);
            return;
        }
        if (iOrdinal == 1) {
            k0Var.getClass();
            m2.j("MicroMsg.AppBrandUserInfoRevokePage", "showRevokeSuccessToast", null);
            Dialog dialog2 = k0Var.f363524i;
            if (dialog2 != null) {
                dialog2.dismiss();
            }
            k0Var.f363524i = null;
            AppBrandUserInfoRevokePage appBrandUserInfoRevokePage = k0Var.f363519d;
            u7.i(rc1.c.d(appBrandUserInfoRevokePage), appBrandUserInfoRevokePage.getString(R.string.a5h), R.raw.icons_filled_done);
            return;
        }
        if (iOrdinal != 2) {
            return;
        }
        k0Var.getClass();
        m2.j("MicroMsg.AppBrandUserInfoRevokePage", "showRevokeFailureToast", null);
        Dialog dialog3 = k0Var.f363524i;
        if (dialog3 != null) {
            dialog3.dismiss();
        }
        k0Var.f363524i = null;
        AppBrandUserInfoRevokePage appBrandUserInfoRevokePage2 = k0Var.f363519d;
        u7.i(rc1.c.d(appBrandUserInfoRevokePage2), appBrandUserInfoRevokePage2.getString(R.string.a5f), R.raw.icons_filled_error);
    }
}
