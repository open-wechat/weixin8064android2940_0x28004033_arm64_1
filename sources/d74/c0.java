package d74;

import com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerSurfaceView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ThumbPlayerSurfaceView f208573d;

    public c0(ThumbPlayerSurfaceView thumbPlayerSurfaceView) {
        this.f208573d = thumbPlayerSurfaceView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ThumbPlayerSurfaceView thumbPlayerSurfaceView = this.f208573d;
        m2.j(thumbPlayerSurfaceView.f164580d, "first video frame rendered new", null);
        thumbPlayerSurfaceView.f164590q.c();
    }
}
