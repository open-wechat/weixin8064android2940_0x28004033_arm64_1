package com.tencent.mm.plugin.appbrand.video.player.thumb;

import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.ITPPlayerListener;

/* loaded from: classes14.dex */
public final class j implements ITPPlayerListener.IOnVideoSizeChangedListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f85629d;

    public j(k kVar) {
        this.f85629d = kVar;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnVideoSizeChangedListener
    public final void onVideoSizeChanged(ITPPlayer iTPPlayer, long j16, long j17) {
        k kVar = this.f85629d;
        String str = kVar.f85632r;
        kVar.I((int) j16, (int) j17);
    }
}
