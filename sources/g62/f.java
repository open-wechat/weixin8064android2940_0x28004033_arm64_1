package g62;

import com.tencent.mm.plugin.finder.live.bubble.FrameBubbleContentLayout;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FrameBubbleContentLayout f236197d;

    public f(FrameBubbleContentLayout frameBubbleContentLayout) {
        this.f236197d = frameBubbleContentLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameBubbleContentLayout frameBubbleContentLayout = this.f236197d;
        m2.j(frameBubbleContentLayout.getTAG(), "target scene exit", null);
        h sceneStateListener = frameBubbleContentLayout.getSceneStateListener();
        frameBubbleContentLayout.f105669h = sceneStateListener != null ? sceneStateListener.a() : null;
    }
}
