package qi0;

import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.sdk.platformtools.m2;
import zh1.d0;

/* loaded from: classes13.dex */
public final class e extends d0 {

    /* renamed from: a */
    public final /* synthetic */ f f337191a;

    public e(f fVar) {
        this.f337191a = fVar;
    }

    @Override // zh1.d0, zh1.c0
    public void C0(BallInfo ballInfo) {
        m2.j("MicroMsg.LiveFloatBallHelper", "onFloatBallDeleteButtonClick ballInfo: " + ballInfo, null);
        f fVar = this.f337191a;
        fVar.b();
        fVar.d(null);
    }
}
