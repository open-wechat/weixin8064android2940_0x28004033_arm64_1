package s85;

import android.content.Context;
import com.tencent.mm.repairer.config.ilink_voip.RepairerConfigVoIPBluetoothtQuickFailForegroundFixBeforeAcceptEnable;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f353901d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(p0 p0Var, Continuation continuation) {
        super(2, continuation);
        this.f353901d = p0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f353901d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        i iVar = (i) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        iVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        p0 p0Var = this.f353901d;
        x85.h hVar = p0Var.f353954n;
        boolean zNa = true;
        if (hVar.f421547c.f14646b) {
            x85.h.b(hVar, false, 1, null);
        }
        if (p0Var.C0()) {
            bv4.m mVarC = bv4.n0.c(s95.o.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            s95.o.Rc((s95.o) mVarC, context, false, 2, null);
            com.tencent.mm.plugin.voipmp.platform.f0.f167272b.d(false, true, h.f353897a);
        }
        int iG = v55.c1.f378898a.g(new RepairerConfigVoIPBluetoothtQuickFailForegroundFixBeforeAcceptEnable());
        if (iG == -1) {
            zNa = false;
        } else if (iG != 1) {
            zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_ilink_bluetooth_fail_foreground_before_accept, false);
        }
        if (zNa) {
            z85.b bVar = z85.b.f442850a;
            m2.j("MicroMsg.VoIPMPVoIPNotificationHelper", "krxkli - cancelNotifyWithoutKillForegroundListener: ", null);
            z85.b.f442855f = false;
            ((com.tencent.mm.booter.notification.x) ed3.g.f220516a).f(41);
        }
        return oh5.f0.f319900a;
    }
}
