package hj3;

import com.tencent.mm.plugin.recordvideo.ui.editor.StoryFakeVideoPlayView;

/* loaded from: classes13.dex */
public final class a2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StoryFakeVideoPlayView f262146d;

    public a2(StoryFakeVideoPlayView storyFakeVideoPlayView) {
        this.f262146d = storyFakeVideoPlayView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zh3.f0 f0Var = this.f262146d.f146843e;
        if (f0Var != null) {
            f0Var.f444892c = 0L;
        } else {
            kotlin.jvm.internal.o.o("render");
            throw null;
        }
    }
}
