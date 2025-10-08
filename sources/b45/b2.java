package b45;

import com.tencent.mm.ui.transmit.MsgRetransmitUI;

/* loaded from: classes7.dex */
public class b2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MsgRetransmitUI f11985d;

    public b2(MsgRetransmitUI msgRetransmitUI) {
        this.f11985d = msgRetransmitUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f11985d.finish();
    }
}
