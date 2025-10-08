package g62;

import com.tencent.mm.plugin.finder.live.bubble.FrameBubbleContentLayout;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FrameBubbleContentLayout f236196d;

    public e(FrameBubbleContentLayout frameBubbleContentLayout) {
        this.f236196d = frameBubbleContentLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameBubbleContentLayout frameBubbleContentLayout = this.f236196d;
        m2.j(frameBubbleContentLayout.getTAG(), "target scene enter", null);
        frameBubbleContentLayout.f105670i = 2;
        h sceneStateListener = frameBubbleContentLayout.getSceneStateListener();
        if (sceneStateListener != null) {
            sceneStateListener.o(frameBubbleContentLayout.f105668g);
        }
    }
}
