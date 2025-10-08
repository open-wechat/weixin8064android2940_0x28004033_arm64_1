package u32;

import android.widget.ImageView;
import com.tencent.mm.plugin.finder.view.FinderCommentAdVideoView;

/* loaded from: classes2.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCommentAdVideoView f369352d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f369353e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f369354f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ sf2.y0 f369355g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(FinderCommentAdVideoView finderCommentAdVideoView, ImageView imageView, c75.s0 s0Var, sf2.y0 y0Var) {
        super(0);
        this.f369352d = finderCommentAdVideoView;
        this.f369353e = imageView;
        this.f369354f = s0Var;
        this.f369355g = y0Var;
    }

    @Override // di5.a
    public Object invoke() {
        FinderCommentAdVideoView finderCommentAdVideoView = this.f369352d;
        finderCommentAdVideoView.setMute(true);
        finderCommentAdVideoView.setOnFirstFrameRendered(new f(this.f369353e));
        c75.s0 s0Var = this.f369354f;
        sf2.y0 y0Var = this.f369355g;
        finderCommentAdVideoView.setOnVideoReplay(new g(s0Var, y0Var));
        finderCommentAdVideoView.setOnProgressChange(new h(new kotlin.jvm.internal.c0(), s0Var, y0Var));
        return oh5.f0.f319900a;
    }
}
