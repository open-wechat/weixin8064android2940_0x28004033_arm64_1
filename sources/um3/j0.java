package um3;

import android.content.SharedPreferences;
import android.os.Bundle;
import com.tencent.mm.plugin.rtos.ui.RtosWatchLoginUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import gl.d4;

/* loaded from: classes10.dex */
public final class j0 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RtosWatchLoginUI f374364d;

    public j0(RtosWatchLoginUI rtosWatchLoginUI) {
        this.f374364d = rtosWatchLoginUI;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        RtosWatchLoginUI rtosWatchLoginUI = this.f374364d;
        if (rtosWatchLoginUI.D) {
            m2.j("MicroMsg.Rtos.RtosWatchLoginUI", "initRtosService ignore. had cancel login.", null);
            return;
        }
        if (!rtosWatchLoginUI.F) {
            rtosWatchLoginUI.C = true;
            m2.j("MicroMsg.Rtos.RtosWatchLoginUI", "handleScanResult", null);
            Bundle bundle = new Bundle();
            bundle.putString(TPDownloadProxyEnum.USER_MAC, rtosWatchLoginUI.f149266t);
            bundle.putString("avatar", rtosWatchLoginUI.f149270x);
            com.tencent.mm.ipcinvoker.d0.d(z9.f182653e, bundle, om3.h.class, new q(rtosWatchLoginUI));
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1904, 60);
            rtosWatchLoginUI.f149271y.f338136a = 60;
            return;
        }
        SharedPreferences sharedPreferences = a3.f181960a.getSharedPreferences(a3.e() + "_rtos_account", 0);
        String string = sharedPreferences != null ? sharedPreferences.getString(TPDownloadProxyEnum.USER_MAC, "") : null;
        String string2 = sharedPreferences != null ? sharedPreferences.getString(d4.COL_USERNAME, "") : null;
        m2.j("MicroMsg.Rtos.RtosWatchLoginUI", "handleStartUpCheck mac:%s username:%s", string, string2);
        Bundle bundle2 = new Bundle();
        bundle2.putString(TPDownloadProxyEnum.USER_MAC, string);
        bundle2.putString(d4.COL_USERNAME, string2);
        com.tencent.mm.ipcinvoker.d0.d(z9.f182653e, bundle2, om3.i.class, new r(rtosWatchLoginUI));
    }
}
