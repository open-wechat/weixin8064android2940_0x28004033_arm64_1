package ti1;

import com.tencent.mm.feature.performance.r4;
import com.tencent.mm.plugin.zero.api.ILightPushService$VoipInviteInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;

/* loaded from: classes11.dex */
public final class k0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f364707d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f364708e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f364709f;

    public k0(q0 q0Var, long j16, long j17) {
        this.f364707d = q0Var;
        this.f364708e = j16;
        this.f364709f = j17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q0 q0Var = this.f364707d;
        q0Var.getClass();
        StringBuilder sb6 = new StringBuilder("voip-invite-");
        long j16 = this.f364708e;
        sb6.append(j16);
        String string = sb6.toString();
        ILightPushService$VoipInviteInfo iLightPushService$VoipInviteInfoA = q0Var.fa().f(string) ? ILightPushService$VoipInviteInfo.a(q0Var.fa().j(string)) : null;
        if (iLightPushService$VoipInviteInfoA == null) {
            m2.j("MicroMsg.proc.LightPushServiceImpl", "voipInviteInspect miss voipInviteInfo: " + j16, null);
            return;
        }
        if (iLightPushService$VoipInviteInfoA.f178408e == j16) {
            Map map = (Map) q0Var.f364729e.getValue();
            Long lValueOf = Long.valueOf(j16);
            Long lValueOf2 = Long.valueOf(iLightPushService$VoipInviteInfoA.f178409f);
            long j17 = this.f364709f;
            map.put(lValueOf, new oh5.l(lValueOf2, Long.valueOf(j17)));
            long j18 = j17 - iLightPushService$VoipInviteInfoA.f178409f;
            if (j18 >= 5000) {
                m2.s("MicroMsg.proc.LightPushServiceImpl", "voipInviteInspect slow: slowMs=" + j18, null);
                String[] strArr = new String[3];
                strArr[0] = String.valueOf(j18);
                strArr[1] = String.valueOf(iLightPushService$VoipInviteInfoA.f178408e);
                strArr[2] = ((r4) ((lf3.h) bv4.n0.c(lf3.h.class))).sa() ? "1" : "0";
                zn.a.a(1, "voipInviteSlow", null, null, strArr);
            }
        }
        m2.j("MicroMsg.proc.LightPushServiceImpl", "voipInviteInspect clear last voipInviteInfo: " + iLightPushService$VoipInviteInfoA.f178408e, null);
        q0Var.fa().remove("voip-invite-" + j16);
    }
}
