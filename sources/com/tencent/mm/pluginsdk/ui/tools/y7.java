package com.tencent.mm.pluginsdk.ui.tools;

import android.view.Surface;

/* loaded from: classes4.dex */
public class y7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Surface f181519d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ VideoTextureView f181520e;

    public y7(VideoTextureView videoTextureView, Surface surface) {
        this.f181520e = videoTextureView;
        this.f181519d = surface;
    }

    @Override // java.lang.Runnable
    public void run() {
        Surface surface = this.f181519d;
        if (surface != null) {
            try {
                if (surface.isValid()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoTextureView", "%d release surface [%d]", Integer.valueOf(this.f181520e.hashCode()), Integer.valueOf(surface.hashCode()));
                    surface.release();
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.VideoTextureView", e16, "release Surface error", new Object[0]);
            }
        }
    }
}
