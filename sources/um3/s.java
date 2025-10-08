package um3;

import android.os.Message;
import com.tencent.mm.plugin.rtos.ui.RtosWatchLoginUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.n3;

/* loaded from: classes10.dex */
public final class s implements n3 {

    /* renamed from: d */
    public final /* synthetic */ RtosWatchLoginUI f374380d;

    public s(RtosWatchLoginUI rtosWatchLoginUI) {
        this.f374380d = rtosWatchLoginUI;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        m2.j("MicroMsg.Rtos.RtosWatchLoginUI", "handler msg " + msg.what, null);
        int i16 = msg.what;
        RtosWatchLoginUI rtosWatchLoginUI = this.f374380d;
        switch (i16) {
            case 1001:
                RtosWatchLoginUI.L6(rtosWatchLoginUI, h.f374350d, 0);
                break;
            case 1002:
                RtosWatchLoginUI.L6(rtosWatchLoginUI, h.f374351e, 0);
                break;
            case 1003:
                RtosWatchLoginUI.L6(rtosWatchLoginUI, h.f374352f, 0);
                break;
            case 1004:
                RtosWatchLoginUI.L6(rtosWatchLoginUI, h.f374353g, msg.arg1);
                break;
            case 1005:
                RtosWatchLoginUI.L6(rtosWatchLoginUI, h.f374354h, 0);
                break;
            case 1006:
                RtosWatchLoginUI.L6(rtosWatchLoginUI, h.f374355i, 0);
                break;
            case 1007:
                RtosWatchLoginUI.L6(rtosWatchLoginUI, h.f374356m, 0);
                break;
            case 1008:
                RtosWatchLoginUI.L6(rtosWatchLoginUI, h.f374357n, 0);
                break;
        }
        return true;
    }
}
