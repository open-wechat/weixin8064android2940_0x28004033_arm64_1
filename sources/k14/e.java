package k14;

import android.app.ProgressDialog;
import android.os.Handler;
import android.os.Message;
import com.tencent.mm.R;
import com.tencent.mm.plugin.soter.ui.SoterAuthenticationUIWC;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.d4;
import com.tencent.mm.ui.widget.dialog.g0;
import i14.d0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes15.dex */
public class e extends Handler {

    /* renamed from: a */
    public final WeakReference f285607a;

    public e(SoterAuthenticationUIWC soterAuthenticationUIWC, d dVar) {
        this.f285607a = null;
        this.f285607a = new WeakReference(soterAuthenticationUIWC);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        super.handleMessage(message);
        int i16 = message.what;
        WeakReference weakReference = this.f285607a;
        switch (i16) {
            case 0:
                m2.j("MicroMsg.SoterAuthenticationUIWC", "hy: inform ok", null);
                d0 d0Var = (d0) message.obj;
                if (weakReference != null && weakReference.get() != null) {
                    SoterAuthenticationUIWC soterAuthenticationUIWC = (SoterAuthenticationUIWC) weakReference.get();
                    g0 g0Var = SoterAuthenticationUIWC.f161864i;
                    soterAuthenticationUIWC.setResult(-1, soterAuthenticationUIWC.L6(d0Var));
                    soterAuthenticationUIWC.K6(d0Var);
                    soterAuthenticationUIWC.finish();
                    break;
                } else {
                    m2.s("MicroMsg.SoterAuthenticationUIWC", "hy: ui cleared", null);
                    break;
                }
                break;
            case 1:
                m2.j("MicroMsg.SoterAuthenticationUIWC", "hy: inform cancel", null);
                d0 d0Var2 = (d0) message.obj;
                if (weakReference != null && weakReference.get() != null) {
                    SoterAuthenticationUIWC soterAuthenticationUIWC2 = (SoterAuthenticationUIWC) weakReference.get();
                    g0 g0Var2 = SoterAuthenticationUIWC.f161864i;
                    soterAuthenticationUIWC2.getClass();
                    d0Var2.f266243a = 90008;
                    d0Var2.f266244b = "user cancelled the authentication process";
                    soterAuthenticationUIWC2.setResult(0, soterAuthenticationUIWC2.L6(d0Var2));
                    soterAuthenticationUIWC2.K6(d0Var2);
                    soterAuthenticationUIWC2.finish();
                    break;
                } else {
                    m2.s("MicroMsg.SoterAuthenticationUIWC", "hy: ui cleared", null);
                    break;
                }
                break;
            case 2:
                m2.j("MicroMsg.SoterAuthenticationUIWC", "hy: inform fail", null);
                d0 d0Var3 = (d0) message.obj;
                if (weakReference != null && weakReference.get() != null) {
                    SoterAuthenticationUIWC soterAuthenticationUIWC3 = (SoterAuthenticationUIWC) weakReference.get();
                    g0 g0Var3 = SoterAuthenticationUIWC.f161864i;
                    soterAuthenticationUIWC3.setResult(1, soterAuthenticationUIWC3.L6(d0Var3));
                    soterAuthenticationUIWC3.K6(d0Var3);
                    soterAuthenticationUIWC3.finish();
                    break;
                } else {
                    m2.s("MicroMsg.SoterAuthenticationUIWC", "hy: ui cleared", null);
                    break;
                }
                break;
            case 3:
                m2.j("MicroMsg.SoterAuthenticationUIWC", "hy: request permission", null);
                if (weakReference != null && weakReference.get() != null) {
                    String[] stringArray = message.getData().getStringArray("permissions");
                    int i17 = message.getData().getInt("request_code");
                    if (stringArray != null && stringArray.length > 1) {
                        SoterAuthenticationUIWC soterAuthenticationUIWC4 = (SoterAuthenticationUIWC) weakReference.get();
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(Integer.valueOf(i17));
                        arrayList.add(stringArray);
                        Collections.reverse(arrayList);
                        ie0.a.d(soterAuthenticationUIWC4, arrayList.toArray(), "com/tencent/mm/plugin/soter/ui/SoterAuthenticationUIWC$SoterMpAuthenHandler", "handleMessage", "(Landroid/os/Message;)V", "Undefined", "requestPermissions", "([Ljava/lang/String;I)V");
                        soterAuthenticationUIWC4.requestPermissions((String[]) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
                        ie0.a.f(soterAuthenticationUIWC4, "com/tencent/mm/plugin/soter/ui/SoterAuthenticationUIWC$SoterMpAuthenHandler", "handleMessage", "(Landroid/os/Message;)V", "Undefined", "requestPermissions", "([Ljava/lang/String;I)V");
                        break;
                    } else {
                        m2.e("MicroMsg.SoterAuthenticationUIWC", "hy: permission null", null);
                        break;
                    }
                } else {
                    m2.s("MicroMsg.SoterAuthenticationUIWC", "hy: ui cleared", null);
                    break;
                }
                break;
            case 4:
                m2.j("MicroMsg.SoterAuthenticationUIWC", "hy: show progress", null);
                if (weakReference != null && weakReference.get() != null) {
                    SoterAuthenticationUIWC soterAuthenticationUIWC5 = (SoterAuthenticationUIWC) weakReference.get();
                    ProgressDialog progressDialog = soterAuthenticationUIWC5.f161867f;
                    if (progressDialog == null || !progressDialog.isShowing()) {
                        d4 d4VarB = d4.b(soterAuthenticationUIWC5, soterAuthenticationUIWC5.getString(R.string.jid), false, null);
                        soterAuthenticationUIWC5.f161867f = d4VarB;
                        d4VarB.show();
                        break;
                    }
                } else {
                    m2.s("MicroMsg.SoterAuthenticationUIWC", "hy: ui cleared", null);
                    break;
                }
                break;
            case 5:
                m2.j("MicroMsg.SoterAuthenticationUIWC", "hy: dismiss progress", null);
                if (weakReference != null && weakReference.get() != null) {
                    SoterAuthenticationUIWC soterAuthenticationUIWC6 = (SoterAuthenticationUIWC) weakReference.get();
                    ProgressDialog progressDialog2 = soterAuthenticationUIWC6.f161867f;
                    if (progressDialog2 != null && progressDialog2.isShowing()) {
                        soterAuthenticationUIWC6.f161867f.dismiss();
                        break;
                    }
                } else {
                    m2.s("MicroMsg.SoterAuthenticationUIWC", "hy: ui cleared", null);
                    break;
                }
                break;
            case 6:
                m2.j("MicroMsg.SoterAuthenticationUIWC", "hy: show dialog", null);
                if (weakReference != null && weakReference.get() != null) {
                    SoterAuthenticationUIWC.f161864i = (g0) message.obj;
                    break;
                } else {
                    m2.s("MicroMsg.SoterAuthenticationUIWC", "hy: ui cleared", null);
                    break;
                }
                break;
            default:
                m2.e("MicroMsg.SoterAuthenticationUIWC", "hy: unidentified msg: %d", Integer.valueOf(i16));
                break;
        }
    }
}
