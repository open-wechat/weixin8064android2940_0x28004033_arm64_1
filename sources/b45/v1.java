package b45;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import java.util.List;

/* loaded from: classes7.dex */
public class v1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f12394d;

    /* renamed from: e */
    public final /* synthetic */ String f12395e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.ui.chatting.s3 f12396f;

    /* renamed from: g */
    public final /* synthetic */ boolean f12397g;

    /* renamed from: h */
    public final /* synthetic */ MsgRetransmitUI f12398h;

    public v1(MsgRetransmitUI msgRetransmitUI, boolean z16, String str, com.tencent.mm.ui.chatting.s3 s3Var, boolean z17) {
        this.f12398h = msgRetransmitUI;
        this.f12394d = z16;
        this.f12395e = str;
        this.f12396f = s3Var;
        this.f12397g = z17;
    }

    @Override // java.lang.Runnable
    public void run() throws InterruptedException {
        List list;
        boolean z16 = this.f12394d;
        MsgRetransmitUI msgRetransmitUI = this.f12398h;
        u1 u1Var = (z16 && msgRetransmitUI.f197584l1) ? new u1(this) : null;
        if (msgRetransmitUI.f197584l1) {
            try {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgRetransmitUI", "MsgRetransmitUI.getLatch() await", null);
                msgRetransmitUI.f197609y0.await();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgRetransmitUI", "MsgRetransmitUI.getLatch() await done", null);
            } catch (InterruptedException e16) {
                throw new RuntimeException(e16);
            }
        }
        String str = this.f12395e;
        boolean z17 = this.f12394d;
        boolean z18 = this.f12397g;
        if (msgRetransmitUI == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingEditModeRetransmitMsg", "do try retransmit fail, context is null", null);
            return;
        }
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingEditModeRetransmitMsg", "do try retransmit fail, username is empty", null);
            return;
        }
        com.tencent.mm.ui.chatting.s3 s3Var = this.f12396f;
        if (s3Var == null || (list = s3Var.f190124a) == null || list.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingEditModeRetransmitMsg", "do try retransmit fail, select items empty", null);
        } else {
            com.tencent.mm.ui.chatting.component.e5.f187304q.a(new com.tencent.mm.ui.chatting.p3(s3Var, msgRetransmitUI, str, z18, z17, u1Var));
        }
    }
}
