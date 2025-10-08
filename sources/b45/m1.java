package b45;

import android.content.DialogInterface;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;

/* loaded from: classes7.dex */
public class m1 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e2 f12200d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MsgRetransmitUI f12201e;

    public m1(MsgRetransmitUI msgRetransmitUI, e2 e2Var) {
        this.f12201e = msgRetransmitUI;
        this.f12200d = e2Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f12200d.f12042c = true;
        this.f12201e.finish();
    }
}
