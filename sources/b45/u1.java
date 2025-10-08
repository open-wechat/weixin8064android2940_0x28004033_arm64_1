package b45;

import android.app.ProgressDialog;
import com.tencent.mm.R;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;

/* loaded from: classes7.dex */
public class u1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v1 f12373d;

    public u1(v1 v1Var) {
        this.f12373d = v1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ProgressDialog progressDialog = this.f12373d.f12398h.f197601v;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        MsgRetransmitUI msgRetransmitUI = this.f12373d.f12398h;
        com.tencent.mm.ui.widget.snackbar.j.b(msgRetransmitUI.getString(R.string.fw6), null, msgRetransmitUI, null, null);
        rd5.u0 u0Var = rd5.t0.f344539d;
        t1 t1Var = new t1(this);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(t1Var, 2000L, false);
    }
}
