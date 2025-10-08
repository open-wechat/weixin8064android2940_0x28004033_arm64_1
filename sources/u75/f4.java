package u75;

import com.tencent.mm.sdk.platformtools.da;
import java.util.Map;

/* loaded from: classes13.dex */
public final class f4 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public static final f4 f370950d = new f4();

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        if (kotlin.jvm.internal.o.b(g4.f370969b, "")) {
            g4.f370970c = 0L;
            g4.a(g4.f370968a);
            return false;
        }
        if (!com.tencent.mm.app.x.INSTANCE.f51246n) {
            if (System.currentTimeMillis() - g4.f370970c < 60000) {
                return true;
            }
            g4.a(g4.f370968a);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPInviteMsgDealHelper", "steve:voip callin in mRepeatCheckHandler,inviteContent:" + g4.f370969b, null);
        g4 g4Var = g4.f370968a;
        Map mapC = da.c(g4.f370969b, "sysmsg", null);
        boolean zN = wk5.i0.n("voipmt", (String) mapC.get(".sysmsg.$type"), true);
        di5.p pVar = g4.f370971d;
        if (pVar != null) {
            String str = (String) mapC.get(".sysmsg.voipmt.invite");
            pVar.invoke(str != null ? str : "", Boolean.valueOf(zN));
        }
        g4.a(g4Var);
        return false;
    }
}
