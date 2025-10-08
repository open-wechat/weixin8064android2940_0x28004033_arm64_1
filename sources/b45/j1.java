package b45;

import android.content.DialogInterface;
import com.tencent.mm.pluginsdk.model.q2;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;

/* loaded from: classes7.dex */
public class j1 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q2 f12146d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MsgRetransmitUI f12147e;

    public j1(MsgRetransmitUI msgRetransmitUI, q2 q2Var) {
        this.f12147e = msgRetransmitUI;
        this.f12146d = q2Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        q2 q2Var = this.f12146d;
        q2Var.f179136t = true;
        q2Var.interrupt();
        MsgRetransmitUI msgRetransmitUI = this.f12147e;
        msgRetransmitUI.f197604w1 = true;
        msgRetransmitUI.finish();
    }
}
