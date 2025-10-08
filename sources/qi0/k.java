package qi0;

import bv4.n0;
import com.tencent.mm.plugin.ball.model.BallInfo;
import oh5.f0;
import vt.i0;
import wt.e0;
import zh1.x;

/* loaded from: classes3.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f337200d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(boolean z16) {
        super(0);
        this.f337200d = z16;
    }

    @Override // di5.a
    public Object invoke() {
        x xVarDa = ((i0) ((e0) n0.c(e0.class))).da();
        c.f337183a.getClass();
        BallInfo ballInfo = ((com.tencent.mm.plugin.ball.service.d) c.f337184b.f337192a).f87720d;
        BallInfo.BallButtonInfo ballButtonInfo = ballInfo.f87642o;
        boolean z16 = !this.f337200d;
        ballButtonInfo.f87658e = z16;
        ballButtonInfo.f87661h = z16;
        xVarDa.b(ballInfo);
        return f0.f319900a;
    }
}
