package fg2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import pp2.k4;
import pp2.q6;

/* loaded from: classes9.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k4 f229177d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f229178e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i0 f229179f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f229180g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(k4 k4Var, BaseFinderFeed baseFinderFeed, i0 i0Var, int i16) {
        super(0);
        this.f229177d = k4Var;
        this.f229178e = baseFinderFeed;
        this.f229179f = i0Var;
        this.f229180g = i16;
    }

    @Override // di5.a
    public Object invoke() {
        k4 k4Var = this.f229177d;
        View videoView = k4Var.getVideoView();
        BaseFinderFeed baseFinderFeed = this.f229178e;
        videoView.setTag(R.id.ryy, Long.valueOf(baseFinderFeed.getItemId()));
        q6 q6Var = k4Var instanceof q6 ? (q6) k4Var : null;
        int i16 = this.f229180g;
        i0 i0Var = this.f229179f;
        if (q6Var != null) {
            q6Var.setFluentSwitchCompleteCallback(new s(i0Var, i16, k4Var));
        }
        k4Var.setIMMVideoViewCallback(new t(k4Var, baseFinderFeed, i0Var, i16));
        k4Var.setMute(true);
        k4.o(k4Var, null, 1, null);
        return oh5.f0.f319900a;
    }
}
