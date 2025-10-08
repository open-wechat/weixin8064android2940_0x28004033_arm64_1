package um3;

import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.plugin.rtos.ui.RtosWatchLoginUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class r implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RtosWatchLoginUI f374379d;

    public r(RtosWatchLoginUI rtosWatchLoginUI) {
        this.f374379d = rtosWatchLoginUI;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) throws Throwable {
        IPCInteger iPCInteger = (IPCInteger) obj;
        int i16 = iPCInteger.f64404d;
        m2.j("MicroMsg.Rtos.RtosWatchLoginUI", "errorCode " + i16, null);
        RtosWatchLoginUI rtosWatchLoginUI = this.f374379d;
        rtosWatchLoginUI.f149271y.f338139d = i16;
        m2.j("MicroMsg.Rtos.RtosWatchLoginUI", "HandleStartUpCheck end", null);
        int i17 = iPCInteger.f64404d;
        if (i17 == 1) {
            RtosWatchLoginUI.K6(rtosWatchLoginUI);
        } else {
            rtosWatchLoginUI.Q6(i17);
        }
    }
}
