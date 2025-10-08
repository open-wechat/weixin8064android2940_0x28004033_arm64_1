package om3;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class c implements sm3.q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f321038a;

    public c(com.tencent.mm.ipcinvoker.r rVar) {
        this.f321038a = rVar;
    }

    public void a(boolean z16, String deviceName) {
        kotlin.jvm.internal.o.g(deviceName, "deviceName");
        m2.j("MicroMsg.Rtos.RtosWatchLoginUI", "onChannelReady %b %s", Boolean.valueOf(z16), deviceName);
        Bundle bundle = new Bundle();
        bundle.putBoolean("result", z16);
        bundle.putString("device_name", deviceName);
        com.tencent.mm.ipcinvoker.r rVar = this.f321038a;
        if (rVar != null) {
            rVar.a(bundle);
        }
    }
}
