package j24;

import com.tencent.mm.plugin.story.ui.view.gallery.StoryVideoView;
import com.tencent.mm.pluginsdk.ui.tools.r3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class x1 implements r3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StoryVideoView f276447d;

    public x1(StoryVideoView storyVideoView) {
        this.f276447d = storyVideoView;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void R4(int i16, int i17) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onCompletion() {
        int i16 = StoryVideoView.T1;
        StoryVideoView storyVideoView = this.f276447d;
        String str = storyVideoView.f179440e;
        StringBuilder sb6 = new StringBuilder("localVideo onCompleted, isFakeVideo:");
        z14.h hVar = storyVideoView.P1;
        sb6.append(hVar != null ? Boolean.valueOf(hVar.a()) : null);
        sb6.append(", fakeStartTime:0");
        m2.j(str, sb6.toString(), null);
        z14.h hVar2 = storyVideoView.P1;
        if (hVar2 == null || hVar2.a()) {
        }
        storyVideoView.f179449q.a(0.0d, true);
        com.tencent.mm.pluginsdk.ui.h1 h1Var = storyVideoView.f179452t;
        if (h1Var != null) {
            h1Var.F(storyVideoView.getSessionId(), storyVideoView.getMediaId());
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onError(int i16, int i17) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onPrepared() {
        int i16 = StoryVideoView.T1;
        StoryVideoView storyVideoView = this.f276447d;
        String str = storyVideoView.f179440e;
        StringBuilder sb6 = new StringBuilder("localVideo onPrepared, isLocalVideoPause:");
        sb6.append(storyVideoView.M1);
        sb6.append(", isFakeVideo:");
        z14.h hVar = storyVideoView.P1;
        sb6.append(hVar != null ? Boolean.valueOf(hVar.a()) : null);
        sb6.append(", fakeStartTime:0, fakeEndTime:0");
        m2.j(str, sb6.toString(), null);
        if (storyVideoView.M1) {
            return;
        }
        z14.h hVar2 = storyVideoView.P1;
        if (hVar2 == null || !hVar2.a()) {
        }
        storyVideoView.f179449q.start();
        storyVideoView.f179449q.setOneTimeVideoTextureUpdateCallback(new w1(storyVideoView));
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public int p(int i16, int i17) {
        z14.h hVar = this.f276447d.P1;
        if (hVar == null) {
            return 0;
        }
        hVar.a();
        return 0;
    }
}
