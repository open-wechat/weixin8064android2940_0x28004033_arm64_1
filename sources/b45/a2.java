package b45;

import android.content.DialogInterface;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;

/* loaded from: classes7.dex */
public class a2 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MsgRetransmitUI f11964d;

    public a2(MsgRetransmitUI msgRetransmitUI) {
        this.f11964d = msgRetransmitUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f11964d.finish();
    }
}
