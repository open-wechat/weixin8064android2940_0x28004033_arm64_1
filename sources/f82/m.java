package f82;

import android.app.Activity;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.live.core.view.FinderLiveSurfaceView;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.rz3;

/* loaded from: classes3.dex */
public final class m extends xh0.v {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f227276d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f227277e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ yh0.c f227278f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ni0.s f227279g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.a f227280h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ d15.v f227281i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ View f227282m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ View f227283n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ j0 f227284o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Activity f227285p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ FinderLiveSurfaceView f227286q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f227287r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ aj0.c f227288s;

    public m(long j16, boolean z16, yh0.c cVar, ni0.s sVar, di5.a aVar, d15.v vVar, View view, View view2, j0 j0Var, Activity activity, FinderLiveSurfaceView finderLiveSurfaceView, FrameLayout frameLayout, aj0.c cVar2) {
        this.f227276d = j16;
        this.f227277e = z16;
        this.f227278f = cVar;
        this.f227279g = sVar;
        this.f227280h = aVar;
        this.f227281i = vVar;
        this.f227282m = view;
        this.f227283n = view2;
        this.f227284o = j0Var;
        this.f227285p = activity;
        this.f227286q = finderLiveSurfaceView;
        this.f227287r = frameLayout;
        this.f227288s = cVar2;
    }

    @Override // xh0.v
    public void a(int i16, int i17) {
        this.f227284o.Ba(this.f227279g, this.f227288s, i16, i17);
    }

    @Override // xh0.v
    public void b() {
        StringBuilder sb6 = new StringBuilder("onFirstFrameRender Cost=");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j16 = this.f227276d;
        sb6.append(jElapsedRealtime - j16);
        sb6.append("ms  isImageType=");
        boolean z16 = this.f227277e;
        sb6.append(z16);
        m2.j("FinderLiveSurfaceViewService", sb6.toString(), null);
        this.f227278f.E(this.f227279g);
        up2.e eVar = up2.g.f374700a;
        if (eVar != null) {
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            eVar.f374695s = jElapsedRealtime2;
            eVar.f374694r = jElapsedRealtime2 - j16;
            m2.j("ViewFluentReporter", "tickSecondFrameEnd cost: " + eVar.f374694r, null);
        }
        di5.a aVar = this.f227280h;
        if (aVar != null) {
            aVar.invoke();
        }
        if (!z16) {
            View view = this.f227283n;
            view.postDelayed(new l(view, this.f227284o, this.f227285p, this.f227279g, this.f227286q, this.f227282m, this.f227281i), 200L);
            return;
        }
        d15.f fVar = d15.v.f207547g;
        this.f227281i.b(false);
        View view2 = this.f227282m;
        if (view2 != null) {
            view2.animate().alpha(0.0f).setStartDelay(120L).setDuration(120L).withEndAction(new k(this.f227283n, this.f227284o, this.f227285p, this.f227279g, this.f227286q, this.f227287r, view2)).start();
        }
    }

    @Override // xh0.v
    public void c() {
        m2.j("FinderLiveSurfaceViewService", "onWarningReconnect:", null);
        d15.v vVar = this.f227281i;
        Object objD = vVar.d("liveSdkChannelParams");
        rz3 rz3Var = objD instanceof rz3 ? (rz3) objD : null;
        Object objD2 = vVar.d("playerInfoData");
        xh0.g0 g0Var = objD2 instanceof xh0.g0 ? (xh0.g0) objD2 : null;
        g82.b.f236753a.c("changeSurfaceViewToLiveRoom", this.f227278f, rz3Var, this.f227284o.ya(this.f227285p, g0Var != null ? g0Var.f423643d : 0L, g0Var != null ? g0Var.f423642c : 0L));
    }
}
