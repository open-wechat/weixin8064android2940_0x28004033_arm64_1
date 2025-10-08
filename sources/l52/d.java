package l52;

import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f295866d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f295867e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f295868f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f295869g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f295870h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f295871i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f295872m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f295873n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f295874o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f295875p;

    public d(q qVar, boolean z16, int i16, boolean z17, boolean z18, boolean z19, boolean z26, boolean z27, boolean z28, boolean z29) {
        this.f295866d = qVar;
        this.f295867e = z16;
        this.f295868f = i16;
        this.f295869g = z17;
        this.f295870h = z18;
        this.f295871i = z19;
        this.f295872m = z26;
        this.f295873n = z27;
        this.f295874o = z28;
        this.f295875p = z29;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q qVar = this.f295866d;
        m2.j("FinderMegaVideoMiniViewHelper", "addMiniView, no ball, ball: %s, view:%s", qVar.f87720d, qVar.m2());
        BallInfo ballInfo = qVar.f87720d;
        ballInfo.I = true;
        ballInfo.f87633J = false;
        ballInfo.H = this.f295867e ? 4 : 2048;
        ballInfo.f87638h = qVar.m2();
        BallInfo ballInfo2 = qVar.f87720d;
        ballInfo2.F = true;
        ballInfo2.f87641n = this.f295868f;
        BallInfo.BallButtonInfo ballButtonInfo = ballInfo2.f87642o;
        ballButtonInfo.f87659f = this.f295869g;
        ballButtonInfo.f87658e = this.f295870h;
        ballButtonInfo.f87661h = this.f295871i;
        ballButtonInfo.f87664n = this.f295872m;
        ballButtonInfo.f87666p = this.f295873n;
        ballButtonInfo.f87668r = this.f295874o;
        ballButtonInfo.f87657d = this.f295875p;
        qVar.z2();
        qVar.f295946q.alive();
        qVar.f295947r.alive();
        qVar.f295948s.alive();
        qVar.f295949t.alive();
        qVar.f295950u.alive();
        qVar.c1();
    }
}
