package sc3;

import android.content.ComponentName;
import android.content.Context;
import android.os.Process;
import bv4.n0;
import bv4.w;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import nt0.n8;
import rd5.t0;
import rg0.j1;

@cv4.b
/* loaded from: classes9.dex */
public class g extends w {

    /* renamed from: d, reason: collision with root package name */
    public vc3.a f354768d;

    public final void aa(boolean z16) {
        if (z16) {
            x8.I1(a3.f181960a, new ComponentName(a3.f181961b, "com.tencent.mm.plugin.nfc_open.ui.NfcWebViewUI"), 1, 1);
        } else {
            x8.I1(a3.f181960a, new ComponentName(a3.f181961b, "com.tencent.mm.plugin.nfc_open.ui.NfcWebViewUI"), 2, 1);
        }
    }

    public vc3.a da() {
        j1.b().c();
        if (((g) n0.c(g.class)).f354768d == null) {
            ((g) n0.c(g.class)).f354768d = new vc3.a();
        }
        return ((g) n0.c(g.class)).f354768d;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        m2.j("MicroMsg.SubCoreCpuCard", "process: %s", x8.V(a3.f181960a, Process.myPid()));
        ((t0) t0.f344539d).j(new e(this), 5000L);
        int iIntValue = ((Integer) n8.b().q().m(y2.USERINFO_NFC_OPEN_SWITCH_INT_SYNC, 0)).intValue();
        if (iIntValue == 0) {
            if (((Integer) n8.b().q().m(y2.USERINFO_NFC_OPEN_DEFAULT_SWITCH_INT_SYNC, 0)).intValue() == 1) {
                aa(true);
            } else {
                aa(false);
            }
        } else if (iIntValue == 1) {
            aa(true);
        } else {
            aa(false);
        }
        m2.j("MicroMsg.SubCoreCpuCard", "doNFCReport start", null);
        ((t0) t0.f344539d).k(new f(this), 10000L, g.class.getName());
    }
}
