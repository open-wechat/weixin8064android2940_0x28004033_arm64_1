package wd2;

import android.animation.Animator;
import android.content.Context;
import android.view.View;
import com.tencent.mm.live.core.view.LiveVideoView;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.finder.live.fragment.FinderLiveVisitorFragment;
import qb2.nc;

/* loaded from: classes3.dex */
public final class k extends d15.h {

    /* renamed from: e, reason: collision with root package name */
    public boolean f390926e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ zh1.x f390927f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ qi0.n f390928g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ xh0.w f390929h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ FinderLiveVisitorFragment f390930i;

    public k(zh1.x xVar, qi0.n nVar, xh0.w wVar, FinderLiveVisitorFragment finderLiveVisitorFragment) {
        this.f390927f = xVar;
        this.f390928g = nVar;
        this.f390929h = wVar;
        this.f390930i = finderLiveVisitorFragment;
    }

    @Override // d15.h
    public void a(Animator animation, d15.v performer) {
        kotlin.jvm.internal.o.g(animation, "animation");
        kotlin.jvm.internal.o.g(performer, "performer");
        super.a(animation, performer);
        this.f390926e = true;
        h(performer.f207551b, performer);
    }

    @Override // d15.h
    public void g(Context context, d15.v performer) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(performer, "performer");
        super.g(context, performer);
        View view = this.f390928g.f337212h;
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type com.tencent.mm.live.core.view.FluentSwitchRelativeLayout");
        wi0.a aVar = (wi0.a) view;
        Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        LiveVideoView liveVideoView = new LiveVideoView(context2);
        aVar.addView(liveVideoView);
        xh0.t tVar = (xh0.t) this.f390929h;
        tVar.K(0);
        tVar.I(liveVideoView, new j(aVar, this, performer));
        FinderLiveVisitorFragment fragment = this.f390930i;
        kotlin.jvm.internal.o.g(fragment, "fragment");
        ((o6) d05.z.f207384a.b(fragment).a(o6.class)).I3();
        ei0.v0 v0Var = nc.f334685c;
        if (v0Var == null || v0Var.M() == null) {
            return;
        }
        qi0.c cVar = qi0.c.f337183a;
        BallInfo ballInfo = ((com.tencent.mm.plugin.ball.service.d) qi0.c.f337184b.f337192a).f87720d;
        if (ballInfo != null) {
            performer.f("key_ball_info", ballInfo);
            zh1.x xVar = this.f390927f;
            if (xVar != null) {
                xVar.l(ballInfo, 0.001f);
            }
        }
    }

    public final void h(View view, d15.v vVar) {
        zh1.x xVar;
        Object objD = vVar.d("key_ball_info");
        BallInfo ballInfo = objD instanceof BallInfo ? (BallInfo) objD : null;
        if (ballInfo != null && (xVar = this.f390927f) != null) {
            xVar.l(ballInfo, 1.0f);
        }
        if (view != null) {
            view.post(new h(vVar));
        } else {
            vVar.b(false);
        }
    }
}
