package ei0;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.tencent.thumbplayer.api.ITPPlayer;

/* loaded from: classes13.dex */
public final class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f221403d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SurfaceTexture f221404e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f221405f;

    public g0(v0 v0Var, SurfaceTexture surfaceTexture, String str) {
        this.f221403d = v0Var;
        this.f221404e = surfaceTexture;
        this.f221405f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v0 v0Var = this.f221403d;
        ITPPlayer iTPPlayer = v0Var.W;
        if (iTPPlayer != null) {
            iTPPlayer.setSurface(new Surface(this.f221404e));
        }
        ITPPlayer iTPPlayer2 = v0Var.W;
        if (iTPPlayer2 != null) {
            iTPPlayer2.prepareAsync();
        }
        ITPPlayer iTPPlayer3 = v0Var.W;
        if (iTPPlayer3 != null) {
            iTPPlayer3.setOnPreparedListener(new f0(v0Var, this.f221405f));
        }
    }
}
