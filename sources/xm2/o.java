package xm2;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.widget.ImageView;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.tav.core.AssetExtension;
import java.util.concurrent.ExecutionException;

/* loaded from: classes14.dex */
public final class o extends FinderThumbPlayerProxy {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
    }

    public static final /* synthetic */ int l0(o oVar) {
        super.z();
        return 0;
    }

    @Override // com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy, xm2.o9
    public boolean D() {
        u0("prepareToPlay", new g(this));
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy, xm2.o9
    public void E() {
        u0("prepareforReuse", new h(this));
    }

    @Override // com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy, pp2.k4
    public boolean H(Integer num) {
        u0("startOrPlay", new m(this, num));
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy, pp2.k4
    public boolean a(double d16, boolean z16) {
        u0("seekTo", new i(this, d16, z16));
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy, xm2.o9
    public /* bridge */ /* synthetic */ ImageView getCoverImage() {
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy
    public void l(int i16) throws ExecutionException, InterruptedException {
        c cVar = new c(this, i16);
        if (Thread.currentThread().getId() == Looper.getMainLooper().getThread().getId()) {
            cVar.run();
        } else {
            ((rd5.t0) rd5.t0.f344539d).B(cVar).get();
        }
    }

    @Override // com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy, pp2.k4
    public boolean pause() {
        u0("pause", new d(this));
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy, pp2.k4
    public boolean play() {
        u0(AssetExtension.SCENE_PLAY, new f(this));
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy, pp2.k4
    public void setCustomSurfaceTexture(SurfaceTexture texture) {
        kotlin.jvm.internal.o.g(texture, "texture");
    }

    @Override // com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy, pp2.k4
    public void setLoop(boolean z16) {
        u0("setLoop", new k(this, z16));
    }

    @Override // com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy, pp2.k4
    public void setMute(boolean z16) {
        u0("setMute", new l(this, z16));
    }

    @Override // com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy, pp2.k4
    public void stop() {
        u0("stop", new n(this));
    }

    public final void u0(String str, Runnable runnable) {
        if (Thread.currentThread().getId() != Looper.getMainLooper().getThread().getId()) {
            runnable.run();
            return;
        }
        rd5.u0 u0Var = rd5.t0.f344539d;
        ((rd5.t0) u0Var).h(new b(runnable), "FinderAsyncVideoView#" + hashCode());
    }

    @Override // com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy, pp2.k4
    public boolean w(double d16, boolean z16, int i16) {
        u0("seekTo", new j(this, d16, z16, i16));
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy, xm2.o9
    public int z() {
        u0("pauseWithCancel", new e(this));
        return 0;
    }
}
