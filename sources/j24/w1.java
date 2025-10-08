package j24;

import android.os.SystemClock;
import com.tencent.mm.plugin.story.ui.view.gallery.StoryVideoView;
import com.tencent.mm.pluginsdk.ui.tools.v3;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public final class w1 implements v3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StoryVideoView f276439d;

    public w1(StoryVideoView storyVideoView) {
        this.f276439d = storyVideoView;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.v3
    public final void q() {
        StoryVideoView storyVideoView = this.f276439d;
        long j16 = storyVideoView.Q1;
        boolean z16 = x8.f182599a;
        storyVideoView.setFirstPlayWaitTime(SystemClock.elapsedRealtime() - j16);
        x3.i(new v1(storyVideoView), 50L);
    }
}
