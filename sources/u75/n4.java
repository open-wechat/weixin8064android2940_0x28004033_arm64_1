package u75;

import android.content.Context;
import java.util.List;

@cv4.b
/* loaded from: classes13.dex */
public final class n4 extends bv4.w implements s95.m {
    @Override // s95.m
    public void Qa(Context context, List inviteUserList, boolean z16, String wxGroupId, boolean z17, boolean z18) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(inviteUserList, "inviteUserList");
        kotlin.jvm.internal.o.g(wxGroupId, "wxGroupId");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFeatureServiceImpl", "createNew() called with: inviteUserList = " + inviteUserList + ", videoMode = " + z16 + ", wxGroupId = " + wxGroupId, null);
        s95.m.l8(t2.f371180d, context, inviteUserList, z16, wxGroupId, z18, false, 32, null);
    }

    @Override // s95.m
    public void S() {
        t2 t2Var = t2.f371180d;
        kotlinx.coroutines.l.d(t2.f371188o, null, null, new k2(null), 3, null);
    }

    @Override // s95.m
    public void Wb() {
        t2.f371180d.Wb();
    }

    @Override // s95.m
    public boolean X0() {
        t2 t2Var = t2.f371180d;
        return t2.f371183g.f14646b;
    }

    @Override // s95.m
    public boolean a1() {
        t2.f371180d.getClass();
        return z75.c.f442582e;
    }

    @Override // s95.m
    public void cg(Context context, String toUser, boolean z16, boolean z17, di5.l callback) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(toUser, "toUser");
        kotlin.jvm.internal.o.g(callback, "callback");
        t2.f371180d.cg(context, toUser, z16, z17, callback);
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountInitialized(context);
        if (((s95.o) bv4.n0.c(s95.o.class)).E8()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("voipmp.systemauth", "VoIPMPSystemAuthNativeServiceAndroid launchOnAccountInitialized ...", null);
        com.tencent.mm.plugin.voipmp.platform.p0.f167284a = z75.l0.f442617a;
        com.tencent.mm.plugin.voipmp.platform.k0.f167280a = z75.m0.f442622a;
        z75.j0.f442609b.a().getClass();
        kotlin.jvm.internal.o.f(com.tencent.mm.plugin.vqm.a.f167286b, "getInstance(...)");
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        if (((s95.o) bv4.n0.c(s95.o.class)).E8()) {
            return;
        }
        super.onAccountReleased(context);
        com.tencent.mm.sdk.platformtools.m2.j("vqm", "release account ...", null);
        z75.j0.f442609b.a().a();
    }

    @Override // s95.m
    public void q7(byte[] buffer, boolean z16, int i16, boolean z17) {
        kotlin.jvm.internal.o.g(buffer, "buffer");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFeatureServiceImpl", "receiveNotify: cancel " + z16 + ", autoBusy " + i16, null);
        t2.f371180d.q7(buffer, z16, i16, z17);
    }
}
