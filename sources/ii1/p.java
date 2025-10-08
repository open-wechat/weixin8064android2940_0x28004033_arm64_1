package ii1;

import com.tencent.mm.plugin.ball.view.ContentFloatBallRecyclerView;
import com.tencent.mm.plugin.ball.view.ContentFloatBallView;
import oh5.f0;
import pb3.t0;

/* loaded from: classes13.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f270228d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ContentFloatBallRecyclerView f270229e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ContentFloatBallView f270230f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(z zVar, ContentFloatBallRecyclerView contentFloatBallRecyclerView, ContentFloatBallView contentFloatBallView) {
        super(0);
        this.f270228d = zVar;
        this.f270229e = contentFloatBallRecyclerView;
        this.f270230f = contentFloatBallView;
    }

    @Override // di5.a
    public Object invoke() {
        z zVar = this.f270228d;
        ContentFloatBallRecyclerView contentFloatBallRecyclerView = this.f270229e;
        zVar.f270241d = contentFloatBallRecyclerView;
        if (contentFloatBallRecyclerView != null) {
            contentFloatBallRecyclerView.setClipChildren(false);
        }
        ContentFloatBallRecyclerView contentFloatBallRecyclerView2 = zVar.f270241d;
        if (contentFloatBallRecyclerView2 != null) {
            contentFloatBallRecyclerView2.setClipToPadding(false);
        }
        ContentFloatBallRecyclerView contentFloatBallRecyclerView3 = zVar.f270241d;
        oh5.g gVar = zVar.f270254t;
        if (contentFloatBallRecyclerView3 != null) {
            contentFloatBallRecyclerView3.setAdapter((t0) ((oh5.n) gVar).getValue());
        }
        ContentFloatBallRecyclerView contentFloatBallRecyclerView4 = zVar.f270241d;
        if (contentFloatBallRecyclerView4 != null) {
            contentFloatBallRecyclerView4.setLayoutManager(zVar.f());
        }
        ContentFloatBallRecyclerView contentFloatBallRecyclerView5 = zVar.f270241d;
        if (contentFloatBallRecyclerView5 != null) {
            contentFloatBallRecyclerView5.setItemViewCacheSize(5);
        }
        ((t0) ((oh5.n) gVar).getValue()).A = (w) ((oh5.n) zVar.f270256v).getValue();
        ContentFloatBallRecyclerView contentFloatBallRecyclerView6 = zVar.f270241d;
        if (contentFloatBallRecyclerView6 != null) {
            contentFloatBallRecyclerView6.setClickable(true);
        }
        zVar.f270243f = this.f270230f;
        ContentFloatBallRecyclerView contentFloatBallRecyclerView7 = zVar.f270241d;
        if (contentFloatBallRecyclerView7 != null) {
            contentFloatBallRecyclerView7.setOverScrollHorizontallyListener(new r(zVar));
        }
        ContentFloatBallRecyclerView contentFloatBallRecyclerView8 = zVar.f270241d;
        if (contentFloatBallRecyclerView8 != null) {
            contentFloatBallRecyclerView8.setChildDrawingOrderCallback(new q(zVar));
        }
        return f0.f319900a;
    }
}
