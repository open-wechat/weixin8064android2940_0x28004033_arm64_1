package b45;

import com.tencent.mm.ui.transmit.MsgRetransmitUI;

/* loaded from: classes7.dex */
public class k1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MsgRetransmitUI f12168d;

    public k1(MsgRetransmitUI msgRetransmitUI) {
        this.f12168d = msgRetransmitUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f12168d.finish();
    }
}
