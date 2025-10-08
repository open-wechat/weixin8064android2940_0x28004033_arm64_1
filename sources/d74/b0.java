package d74;

import com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerSurfaceView;
import com.tencent.mm.pluginsdk.ui.tools.s3;

/* loaded from: classes4.dex */
public final class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ThumbPlayerSurfaceView f208571d;

    public b0(ThumbPlayerSurfaceView thumbPlayerSurfaceView) {
        this.f208571d = thumbPlayerSurfaceView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ThumbPlayerSurfaceView thumbPlayerSurfaceView = this.f208571d;
        thumbPlayerSurfaceView.f164597x = null;
        s3 s3Var = thumbPlayerSurfaceView.f164586m.f208641a;
        if (s3Var != null) {
            s3Var.k(701, 0);
        }
    }
}
