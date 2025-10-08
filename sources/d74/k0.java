package d74;

import com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerSurfaceView;

/* loaded from: classes4.dex */
public final class k0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ThumbPlayerSurfaceView f208609d;

    public k0(ThumbPlayerSurfaceView thumbPlayerSurfaceView) {
        this.f208609d = thumbPlayerSurfaceView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f208609d.f164591r.setVisibility(8);
    }
}
