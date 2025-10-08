package xm2;

import com.tencent.mm.plugin.finder.video.LiveFeedPlayerView;
import java.lang.ref.WeakReference;
import wq4.dy3;

/* loaded from: classes9.dex */
public final class u9 implements l62.d {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f425225a;

    public u9(WeakReference playerView) {
        kotlin.jvm.internal.o.g(playerView, "playerView");
        this.f425225a = playerView;
    }

    @Override // l62.d
    public void a(dy3 info) {
        kotlin.jvm.internal.o.g(info, "info");
        if (info.getInteger(1) <= 0) {
            LiveFeedPlayerView liveFeedPlayerView = (LiveFeedPlayerView) this.f425225a.get();
            if (liveFeedPlayerView == null) {
                com.tencent.mm.sdk.platformtools.m2.j("LiveFeedPlayerView", "timer finish bug reference is null!", null);
            } else {
                int i16 = LiveFeedPlayerView.f122962p0;
                liveFeedPlayerView.Q(true);
            }
        }
    }
}
