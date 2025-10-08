package com.tencent.mm.pluginsdk.ui.tools;

/* loaded from: classes13.dex */
public class d7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SynchronizedVideoPlayTextureView f181132d;

    public d7(SynchronizedVideoPlayTextureView synchronizedVideoPlayTextureView) {
        this.f181132d = synchronizedVideoPlayTextureView;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f181132d.K) {
            super/*com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView*/.stop();
        }
    }
}
