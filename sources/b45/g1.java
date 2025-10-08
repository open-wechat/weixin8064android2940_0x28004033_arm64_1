package b45;

import android.content.DialogInterface;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;

/* loaded from: classes7.dex */
public class g1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MsgRetransmitUI f12099d;

    public g1(MsgRetransmitUI msgRetransmitUI) {
        this.f12099d = msgRetransmitUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f12099d.finish();
    }
}
