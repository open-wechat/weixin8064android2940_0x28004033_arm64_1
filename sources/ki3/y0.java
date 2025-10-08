package ki3;

import com.tencent.mm.plugin.recordvideo.ui.editor.StoryFakeVideoPlayView;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class y0 implements r2 {

    /* renamed from: d, reason: collision with root package name */
    public final StoryFakeVideoPlayView f290319d;

    /* renamed from: e, reason: collision with root package name */
    public fn0.b f290320e;

    /* renamed from: f, reason: collision with root package name */
    public final x0 f290321f;

    public y0(StoryFakeVideoPlayView videoPlayView, ui3.z status) {
        kotlin.jvm.internal.o.g(videoPlayView, "videoPlayView");
        kotlin.jvm.internal.o.g(status, "status");
        this.f290319d = videoPlayView;
        this.f290321f = new x0(this, status);
    }

    @Override // ki3.r2
    public boolean onBackPress() {
        this.f290319d.a();
        return false;
    }

    @Override // ki3.r2
    public void onPause() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EditPhotoToVideoPlugin", "onPause", null);
        StoryFakeVideoPlayView storyFakeVideoPlayView = this.f290319d;
        storyFakeVideoPlayView.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Story.StoryFakeVideoPlayView", "pause", null);
        storyFakeVideoPlayView.f146844f = hj3.z1.f262269f;
    }

    @Override // ki3.r2
    public void onResume() {
        ArrayList arrayList;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EditPhotoToVideoPlugin", "onResume", null);
        fn0.b bVar = this.f290320e;
        boolean z16 = false;
        if (bVar != null && (arrayList = bVar.f231933k) != null && !arrayList.isEmpty()) {
            z16 = true;
        }
        if (z16) {
            StoryFakeVideoPlayView storyFakeVideoPlayView = this.f290319d;
            storyFakeVideoPlayView.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Story.StoryFakeVideoPlayView", "resume", null);
            storyFakeVideoPlayView.f146844f = hj3.z1.f262268e;
        }
    }

    @Override // ki3.r2
    public void release() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EditPhotoToVideoPlugin", "release", null);
        this.f290319d.a();
        this.f290320e = null;
    }

    @Override // ki3.r2
    public void reset() {
        this.f290319d.a();
        this.f290320e = null;
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        this.f290319d.setVisibility(i16);
    }
}
