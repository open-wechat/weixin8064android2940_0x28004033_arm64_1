package qw2;

import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class r0 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f340640d;

    public r0(v0 v0Var) {
        this.f340640d = v0Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        p31.q0 q0Var;
        p31.o0 o0Var;
        m2.j("MicroMsg.GameLiveAppbrandProcessService", "invoke startPush callback", null);
        q1 q1Var = this.f340640d.f340649d;
        if (q1Var != null) {
            l31.t tVar = (l31.t) q1Var;
            String strH = tVar.H();
            if (!((HashMap) p31.q0.f324044g).containsKey(strH) || (q0Var = (p31.q0) ((HashMap) p31.q0.f324044g).get(strH)) == null || ((o0Var = q0Var.f324049d) != p31.o0.Running && o0Var != p31.o0.Paused)) {
                q0Var = null;
            }
            if (q0Var != null) {
                m2.j("MicroMsg.WAGamePageViewRendererWC", "stop running recorder", null);
                l31.p pVar = new l31.p(tVar);
                m2.j("MicroMsg.GameRecorderMgr", "hy: trigger stop", null);
                q0Var.f324046a.postToWorker(new p31.g0(q0Var, pVar));
                new i31.a().x(((h7) tVar.F()).c1(), 112, "game is living, not support record now");
            }
            tVar.f279266g.b(false, 2, new l31.q(tVar));
        }
    }
}
