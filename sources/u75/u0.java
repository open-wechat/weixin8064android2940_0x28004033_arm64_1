package u75;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.ui.ui;
import com.tencent.mm.ui.vd;
import com.tencent.pigeon.voipmp.ILinkVoIPDeviceAPI;

/* loaded from: classes13.dex */
public final class u0 implements ILinkVoIPDeviceAPI {

    /* renamed from: a, reason: collision with root package name */
    public Activity f371202a;

    /* renamed from: b, reason: collision with root package name */
    public final ld4.b f371203b;

    public u0() {
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f371203b = new ld4.b(context);
    }

    @Override // com.tencent.pigeon.voipmp.ILinkVoIPDeviceAPI
    public boolean allowNetWorkChangeToMobileNet() {
        return (nt0.w1.k() & 137438953472L) == 0;
    }

    @Override // com.tencent.pigeon.voipmp.ILinkVoIPDeviceAPI
    public long getRingStreamType() {
        int iFa = ((tl3.u) ((tl3.j) bv4.n0.c(tl3.j.class))).fa();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ILinkVoIPDeviceApiImpl", "getRingStreamType: " + iFa, null);
        return iFa;
    }

    @Override // com.tencent.pigeon.voipmp.ILinkVoIPDeviceAPI
    public String getSplitScreenState() {
        return "unsupport";
    }

    @Override // com.tencent.pigeon.voipmp.ILinkVoIPDeviceAPI
    public void markUserNotSupport(String wxUsername, boolean z16) {
        kotlin.jvm.internal.o.g(wxUsername, "wxUsername");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ILinkVoIPDeviceApiImpl", "markUserNotSupport() called with: wxUsername = " + wxUsername + ", videoCall = " + z16, null);
        ((z75.d0) ((s95.n) bv4.n0.c(s95.n.class))).ma(wxUsername);
        if (z16) {
            yc4.v.fa().L(com.tencent.mm.sdk.platformtools.a3.f181960a, wxUsername);
        } else {
            yc4.v.fa().N(com.tencent.mm.sdk.platformtools.a3.f181960a, wxUsername);
        }
    }

    @Override // com.tencent.pigeon.voipmp.ILinkVoIPDeviceAPI
    public void setAutoScreenOffEnabled(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ILinkVoIPDeviceApiImpl", "setAutoScreenOffEnabled(" + z16 + ')', null);
        ld4.b bVar = this.f371203b;
        if (!z16) {
            bVar.a();
            return;
        }
        bVar.f297891b.b(bVar.f297892c);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScreenSensorController", "enable()", null);
    }

    @Override // com.tencent.pigeon.voipmp.ILinkVoIPDeviceAPI
    public void setSplitScreen(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ILinkVoIPDeviceApiImpl", "setSplitScreen() called with: split = " + z16, null);
        Activity activity = this.f371202a;
        if (activity == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ILinkVoIPDeviceApiImpl", "setSplitScreen: activity is null", null);
            return;
        }
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ILinkVoIPDeviceApiImpl", "split screen", null);
            vd.g(activity.getTaskId(), 2);
            ui.i(this.f371202a, true, true);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ILinkVoIPDeviceApiImpl", "merge screen", null);
            vd.g(activity.getTaskId(), 0);
            ui.a(this.f371202a, true, true);
        }
    }
}
