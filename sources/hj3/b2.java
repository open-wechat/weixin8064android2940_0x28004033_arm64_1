package hj3;

import com.tencent.mm.plugin.recordvideo.ui.editor.StoryFakeVideoPlayView;

/* loaded from: classes13.dex */
public final class b2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StoryFakeVideoPlayView f262149d;

    public b2(StoryFakeVideoPlayView storyFakeVideoPlayView) {
        this.f262149d = storyFakeVideoPlayView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StoryFakeVideoPlayView storyFakeVideoPlayView = this.f262149d;
        y1 callback = storyFakeVideoPlayView.getCallback();
        if (callback != null) {
            ki3.x0 x0Var = (ki3.x0) callback;
            ki3.y0 y0Var = x0Var.f290310a;
            y0Var.f290319d.post(new ki3.w0(y0Var, x0Var.f290311b));
        }
        storyFakeVideoPlayView.setCallback(null);
    }
}
