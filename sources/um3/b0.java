package um3;

import android.os.Bundle;
import com.tencent.mm.plugin.rtos.ui.RtosWatchLoginUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class b0 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ RtosWatchLoginUI f374339d;

    public b0(RtosWatchLoginUI rtosWatchLoginUI) {
        this.f374339d = rtosWatchLoginUI;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) throws Throwable {
        Bundle bundle = (Bundle) obj;
        boolean z16 = false;
        if (bundle != null && bundle.getBoolean("result", false)) {
            z16 = true;
        }
        m2.j("MicroMsg.Rtos.RtosWatchLoginUI", "Login result " + z16, null);
        RtosWatchLoginUI rtosWatchLoginUI = this.f374339d;
        if (z16) {
            rtosWatchLoginUI.f149272z = 1;
            RtosWatchLoginUI.K6(rtosWatchLoginUI);
        } else {
            rtosWatchLoginUI.f149272z = 8;
            rtosWatchLoginUI.Q6(8);
        }
    }
}
