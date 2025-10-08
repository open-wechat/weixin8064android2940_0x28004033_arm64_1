package um3;

import android.os.Message;
import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.rtos.ui.RtosWatchLoginUI;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes10.dex */
public final class q implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ RtosWatchLoginUI f374378d;

    public q(RtosWatchLoginUI rtosWatchLoginUI) {
        this.f374378d = rtosWatchLoginUI;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        int i16 = ((IPCInteger) obj).f64404d;
        RtosWatchLoginUI rtosWatchLoginUI = this.f374378d;
        rtosWatchLoginUI.f149272z = i16;
        if (i16 == 12) {
            com.tencent.mm.ipcinvoker.d0.d(z9.f182653e, new IPCVoid(), om3.d.class, new k(rtosWatchLoginUI));
            return;
        }
        q3 q3Var = rtosWatchLoginUI.I;
        if (i16 != 10) {
            Message message = new Message();
            message.what = 1004;
            message.arg1 = rtosWatchLoginUI.f149272z;
            q3Var.sendMessage(message);
            return;
        }
        q3Var.sendEmptyMessage(1006);
        q3Var.postUI(new h0(rtosWatchLoginUI));
        q3Var.postUI(new o(rtosWatchLoginUI));
        int i17 = rtosWatchLoginUI.f149272z;
        qm3.b bVar = rtosWatchLoginUI.f149271y;
        bVar.f338139d = i17;
        ((sm3.l) ((mm3.e) bv4.n0.c(mm3.e.class))).sa(bVar);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1904, rtosWatchLoginUI.f149272z);
        q3Var.postUIDelayed(new p(rtosWatchLoginUI), 2000L);
    }
}
