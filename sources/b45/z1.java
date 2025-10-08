package b45;

import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;

/* loaded from: classes7.dex */
public class z1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f12485d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MsgRetransmitUI f12486e;

    public z1(MsgRetransmitUI msgRetransmitUI, String str) {
        this.f12486e = msgRetransmitUI;
        this.f12485d = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        MsgRetransmitUI msgRetransmitUI = this.f12486e;
        Intent intent = msgRetransmitUI.getIntent();
        int i17 = MsgRetransmitUI.B1;
        msgRetransmitUI.Y6(intent, this.f12485d);
    }
}
