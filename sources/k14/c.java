package k14;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.tencent.mm.R;
import com.tencent.mm.plugin.soter.ui.SoterAuthenticationUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.g0;
import gd5.r;
import i14.d0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes15.dex */
public class c extends Handler {

    /* renamed from: a */
    public final WeakReference f285606a;

    public c(SoterAuthenticationUI soterAuthenticationUI, a aVar) {
        this.f285606a = null;
        this.f285606a = new WeakReference(soterAuthenticationUI);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        super.handleMessage(message);
        int i16 = message.what;
        WeakReference weakReference = this.f285606a;
        switch (i16) {
            case 0:
                m2.j("MicroMsg.SoterAuthenticationUI", "hy: inform ok", null);
                d0 d0Var = (d0) message.obj;
                if (weakReference != null && weakReference.get() != null) {
                    SoterAuthenticationUI soterAuthenticationUI = (SoterAuthenticationUI) weakReference.get();
                    g0 g0Var = SoterAuthenticationUI.f161852r;
                    Bundle bundleH6 = soterAuthenticationUI.H6(d0Var);
                    r rVar = soterAuthenticationUI.f161859m;
                    if (rVar != null) {
                        bundleH6.putString("authkey_result_json", rVar.f237628e);
                        bundleH6.putString("authkey_result_json_signature", soterAuthenticationUI.f161859m.f237630g);
                    }
                    soterAuthenticationUI.f161861o.send(-1, bundleH6);
                    soterAuthenticationUI.F6(d0Var);
                    soterAuthenticationUI.finish();
                    break;
                } else {
                    m2.s("MicroMsg.SoterAuthenticationUI", "hy: ui cleared", null);
                    break;
                }
            case 1:
                m2.j("MicroMsg.SoterAuthenticationUI", "hy: inform cancel", null);
                d0 d0Var2 = (d0) message.obj;
                if (weakReference != null && weakReference.get() != null) {
                    SoterAuthenticationUI soterAuthenticationUI2 = (SoterAuthenticationUI) weakReference.get();
                    g0 g0Var2 = SoterAuthenticationUI.f161852r;
                    soterAuthenticationUI2.getClass();
                    d0Var2.f266243a = 90008;
                    d0Var2.f266244b = "user cancelled the authentication process";
                    soterAuthenticationUI2.f161861o.send(0, soterAuthenticationUI2.H6(d0Var2));
                    soterAuthenticationUI2.F6(d0Var2);
                    soterAuthenticationUI2.finish();
                    break;
                } else {
                    m2.s("MicroMsg.SoterAuthenticationUI", "hy: ui cleared", null);
                    break;
                }
                break;
            case 2:
                m2.j("MicroMsg.SoterAuthenticationUI", "hy: inform fail", null);
                d0 d0Var3 = (d0) message.obj;
                if (weakReference != null && weakReference.get() != null) {
                    SoterAuthenticationUI soterAuthenticationUI3 = (SoterAuthenticationUI) weakReference.get();
                    g0 g0Var3 = SoterAuthenticationUI.f161852r;
                    soterAuthenticationUI3.G6(d0Var3);
                    break;
                } else {
                    m2.s("MicroMsg.SoterAuthenticationUI", "hy: ui cleared", null);
                    break;
                }
            case 3:
                m2.j("MicroMsg.SoterAuthenticationUI", "hy: request permission", null);
                if (weakReference != null && weakReference.get() != null) {
                    String[] stringArray = message.getData().getStringArray("permissions");
                    int i17 = message.getData().getInt("request_code");
                    if (stringArray != null && stringArray.length > 1) {
                        SoterAuthenticationUI soterAuthenticationUI4 = (SoterAuthenticationUI) weakReference.get();
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(Integer.valueOf(i17));
                        arrayList.add(stringArray);
                        Collections.reverse(arrayList);
                        ie0.a.d(soterAuthenticationUI4, arrayList.toArray(), "com/tencent/mm/plugin/soter/ui/SoterAuthenticationUI$SoterMpAuthenHandler", "handleMessage", "(Landroid/os/Message;)V", "Undefined", "requestPermissions", "([Ljava/lang/String;I)V");
                        soterAuthenticationUI4.requestPermissions((String[]) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
                        ie0.a.f(soterAuthenticationUI4, "com/tencent/mm/plugin/soter/ui/SoterAuthenticationUI$SoterMpAuthenHandler", "handleMessage", "(Landroid/os/Message;)V", "Undefined", "requestPermissions", "([Ljava/lang/String;I)V");
                        break;
                    } else {
                        m2.e("MicroMsg.SoterAuthenticationUI", "hy: permission null", null);
                        break;
                    }
                } else {
                    m2.s("MicroMsg.SoterAuthenticationUI", "hy: ui cleared", null);
                    break;
                }
                break;
            case 4:
                m2.j("MicroMsg.SoterAuthenticationUI", "hy: show progress", null);
                if (weakReference != null && weakReference.get() != null) {
                    SoterAuthenticationUI soterAuthenticationUI5 = (SoterAuthenticationUI) weakReference.get();
                    ProgressDialog progressDialog = soterAuthenticationUI5.f161855f;
                    if (progressDialog == null || !progressDialog.isShowing()) {
                        soterAuthenticationUI5.f161855f = ProgressDialog.show(soterAuthenticationUI5, "", soterAuthenticationUI5.getString(R.string.jid), true, false, null);
                        break;
                    }
                } else {
                    m2.s("MicroMsg.SoterAuthenticationUI", "hy: ui cleared", null);
                    break;
                }
                break;
            case 5:
                m2.j("MicroMsg.SoterAuthenticationUI", "hy: dismiss progress", null);
                if (weakReference != null && weakReference.get() != null) {
                    SoterAuthenticationUI soterAuthenticationUI6 = (SoterAuthenticationUI) weakReference.get();
                    ProgressDialog progressDialog2 = soterAuthenticationUI6.f161855f;
                    if (progressDialog2 != null && progressDialog2.isShowing()) {
                        soterAuthenticationUI6.f161855f.dismiss();
                        break;
                    }
                } else {
                    m2.s("MicroMsg.SoterAuthenticationUI", "hy: ui cleared", null);
                    break;
                }
                break;
            case 6:
                m2.j("MicroMsg.SoterAuthenticationUI", "hy: show dialog", null);
                if (weakReference != null && weakReference.get() != null) {
                    SoterAuthenticationUI.f161852r = (g0) message.obj;
                    break;
                } else {
                    m2.s("MicroMsg.SoterAuthenticationUI", "hy: ui cleared", null);
                    break;
                }
                break;
            default:
                m2.e("MicroMsg.SoterAuthenticationUI", "hy: unidentified msg: %d", Integer.valueOf(i16));
                break;
        }
    }
}
