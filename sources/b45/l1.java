package b45;

import com.tencent.mm.ui.transmit.MsgRetransmitUI;

/* loaded from: classes7.dex */
public class l1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MsgRetransmitUI f12186d;

    public l1(MsgRetransmitUI msgRetransmitUI) {
        this.f12186d = msgRetransmitUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        aw0.n3 n3VarCa = aw0.m2.Ca();
        MsgRetransmitUI msgRetransmitUI = this.f12186d;
        String str = msgRetransmitUI.f197582h;
        n3VarCa.f(str, 3, new f2(msgRetransmitUI.f197583i, str, msgRetransmitUI.f197605x, msgRetransmitUI.f197588p, msgRetransmitUI.f197580f, msgRetransmitUI.f197597t, msgRetransmitUI.f197581g, msgRetransmitUI.K, msgRetransmitUI.S));
    }
}
