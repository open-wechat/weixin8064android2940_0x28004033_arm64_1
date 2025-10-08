package um3;

import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.plugin.rtos.ui.RtosWatchLoginUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes10.dex */
public final class c0 implements mm3.f {

    /* renamed from: a */
    public final /* synthetic */ RtosWatchLoginUI f374341a;

    public c0(RtosWatchLoginUI rtosWatchLoginUI) {
        this.f374341a = rtosWatchLoginUI;
    }

    @Override // mm3.f
    public final void a() {
        RtosWatchLoginUI rtosWatchLoginUI = this.f374341a;
        if (rtosWatchLoginUI.E) {
            m2.j("MicroMsg.Rtos.RtosWatchLoginUI", "already start service, ignore", null);
            return;
        }
        rtosWatchLoginUI.E = true;
        m2.j("MicroMsg.Rtos.RtosWatchLoginUI", "postStartRtosService", null);
        if (rtosWatchLoginUI.D) {
            m2.j("MicroMsg.Rtos.RtosWatchLoginUI", "Login cancel. ignore start service", null);
            return;
        }
        m2.j("MicroMsg.Rtos.RtosWatchLoginUI", "login ui startRtosService", null);
        com.tencent.mm.ipcinvoker.d0.d(z9.f182653e, new IPCInteger(1), om3.j.class, new j0(rtosWatchLoginUI));
    }
}
