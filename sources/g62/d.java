package g62;

import com.tencent.mm.plugin.finder.live.bubble.FrameBubbleContentLayout;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FrameBubbleContentLayout f236195d;

    public d(FrameBubbleContentLayout frameBubbleContentLayout) {
        this.f236195d = frameBubbleContentLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameBubbleContentLayout frameBubbleContentLayout = this.f236195d;
        m2.j(frameBubbleContentLayout.getTAG(), "source scene exit", null);
        h sceneStateListener = frameBubbleContentLayout.getSceneStateListener();
        frameBubbleContentLayout.f105668g = sceneStateListener != null ? sceneStateListener.j() : null;
    }
}
