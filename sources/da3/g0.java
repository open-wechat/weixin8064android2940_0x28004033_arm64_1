package da3;

import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.plugin.ball.model.BallInfo;

/* loaded from: classes9.dex */
public class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicPlayerEvent f209459d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j0 f209460e;

    public g0(j0 j0Var, MusicPlayerEvent musicPlayerEvent) {
        this.f209460e = j0Var;
        this.f209459d = musicPlayerEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zC = iv0.m.c();
        j0 j0Var = this.f209460e;
        if (zC) {
            com.tencent.mm.sdk.platformtools.m2.j(j0Var.f209473n, "delay stop and playing music again", null);
            return;
        }
        if (j0Var.B1()) {
            BallInfo ballInfoZ1 = j0Var.z1();
            if (ballInfoZ1 == null || !ballInfoZ1.I) {
                j0Var.r2();
                return;
            }
            int i16 = ballInfoZ1.f87634d;
            MusicPlayerEvent musicPlayerEvent = this.f209459d;
            if (i16 != 23) {
                j0Var.A1().f87677m = musicPlayerEvent.f51857g.f213155a == 2 ? 10 : 11;
                j0Var.G0();
                j0Var.a0();
                return;
            }
            if (musicPlayerEvent.f51857g.f213155a == 7) {
                j0Var.l2(musicPlayerEvent);
            } else {
                j0Var.q2(musicPlayerEvent);
            }
        }
    }
}
