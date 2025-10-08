package com.tencent.mm.pluginsdk.ui.tools;

import android.view.Surface;

/* loaded from: classes4.dex */
public class l7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Surface f181320d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ VideoPlayerTextureView f181321e;

    public l7(VideoPlayerTextureView videoPlayerTextureView, Surface surface) {
        this.f181321e = videoPlayerTextureView;
        this.f181320d = surface;
    }

    @Override // java.lang.Runnable
    public void run() {
        VideoPlayerTextureView videoPlayerTextureView = this.f181321e;
        Surface surface = this.f181320d;
        if (surface != null) {
            try {
                if (surface.isValid()) {
                    com.tencent.mm.sdk.platformtools.m2.j(videoPlayerTextureView.f181006h, "%d release surface [%d]", Integer.valueOf(videoPlayerTextureView.hashCode()), Integer.valueOf(surface.hashCode()));
                    surface.release();
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n(videoPlayerTextureView.f181006h, e16, "release Surface error", new Object[0]);
            }
        }
    }
}
