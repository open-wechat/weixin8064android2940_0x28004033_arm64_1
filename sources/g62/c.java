package g62;

import com.tencent.mm.plugin.finder.live.bubble.FrameBubbleContentLayout;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FrameBubbleContentLayout f236194d;

    public c(FrameBubbleContentLayout frameBubbleContentLayout) {
        this.f236194d = frameBubbleContentLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameBubbleContentLayout frameBubbleContentLayout = this.f236194d;
        m2.j(frameBubbleContentLayout.getTAG(), "source scene enter", null);
        frameBubbleContentLayout.f105670i = 1;
        h sceneStateListener = frameBubbleContentLayout.getSceneStateListener();
        if (sceneStateListener != null) {
            sceneStateListener.g(frameBubbleContentLayout.f105669h);
        }
    }
}
