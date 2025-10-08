package ii1;

import com.tencent.mm.plugin.ball.view.ContentFloatBallView;
import oh5.f0;
import rd5.t0;
import rd5.u0;

/* loaded from: classes13.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f270208d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f270209e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f270210f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f270211g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(z zVar, boolean z16, boolean z17, di5.a aVar) {
        super(0);
        this.f270208d = zVar;
        this.f270209e = z16;
        this.f270210f = z17;
        this.f270211g = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        u0 u0Var = t0.f344539d;
        g gVar = new g(this.f270208d, this.f270209e, this.f270210f, this.f270211g);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        t0Var.z(gVar, 400L, false);
        z.B = false;
        this.f270208d.q(false, 0.0f);
        this.f270208d.k();
        ContentFloatBallView contentFloatBallView = this.f270208d.f270243f;
        if (contentFloatBallView == null) {
            return null;
        }
        contentFloatBallView.B(true, false);
        return f0.f319900a;
    }
}
