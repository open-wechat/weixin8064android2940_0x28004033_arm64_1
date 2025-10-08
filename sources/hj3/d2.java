package hj3;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
import com.tencent.mm.plugin.recordvideo.ui.editor.StoryFakeVideoPlayView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes13.dex */
public final class d2 implements TextureView.SurfaceTextureListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StoryFakeVideoPlayView f262160d;

    public d2(StoryFakeVideoPlayView storyFakeVideoPlayView) {
        this.f262160d = storyFakeVideoPlayView;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surface, int i16, int i17) {
        kotlin.jvm.internal.o.g(surface, "surface");
        StoryFakeVideoPlayView storyFakeVideoPlayView = this.f262160d;
        zh3.f0 f0Var = storyFakeVideoPlayView.f146843e;
        if (f0Var == null) {
            kotlin.jvm.internal.o.o("render");
            throw null;
        }
        zh3.f fVar = new zh3.f(surface, f0Var);
        storyFakeVideoPlayView.f146842d = fVar;
        fVar.b();
        zh3.f fVar2 = storyFakeVideoPlayView.f146842d;
        if (fVar2 == null) {
            kotlin.jvm.internal.o.o("glThread");
            throw null;
        }
        zh3.f0 f0Var2 = fVar2.f444886c;
        f0Var2.f444890a = i16;
        f0Var2.f444891b = i17;
        if (fVar2 == null) {
            kotlin.jvm.internal.o.o("glThread");
            throw null;
        }
        f0Var2.f444893d = 66;
        storyFakeVideoPlayView.f146845g = true;
        int i18 = StoryFakeVideoPlayView.f146841o;
        m2.j("MicroMsg.Story.StoryFakeVideoPlayView", "onSurfaceTextureAvailable", null);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
        int i16 = StoryFakeVideoPlayView.f146841o;
        m2.j("MicroMsg.Story.StoryFakeVideoPlayView", "onSurfaceTextureDestroyed", null);
        StoryFakeVideoPlayView storyFakeVideoPlayView = this.f262160d;
        storyFakeVideoPlayView.f146845g = false;
        zh3.f fVar = storyFakeVideoPlayView.f146842d;
        if (fVar == null) {
            kotlin.jvm.internal.o.o("glThread");
            throw null;
        }
        q3 q3Var = fVar.f444889f;
        if (q3Var == null) {
            m2.j("MicroMsg.Story.GLThread", "stop but handler is null", null);
            return true;
        }
        q3Var.removeCallbacksAndMessages(null);
        fVar.f444889f.post(new zh3.e(fVar));
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i16, int i17) {
        kotlin.jvm.internal.o.g(surface, "surface");
        int i18 = StoryFakeVideoPlayView.f146841o;
        m2.j("MicroMsg.Story.StoryFakeVideoPlayView", "onSurfaceTextureSizeChanged", null);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
        int i16 = StoryFakeVideoPlayView.f146841o;
        m2.j("MicroMsg.Story.StoryFakeVideoPlayView", "onSurfaceTextureUpdated", null);
    }
}
