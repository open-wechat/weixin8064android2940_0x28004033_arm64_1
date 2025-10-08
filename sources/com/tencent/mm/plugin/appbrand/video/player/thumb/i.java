package com.tencent.mm.plugin.appbrand.video.player.thumb;

import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.ITPPlayerListener;

/* loaded from: classes14.dex */
public final class i implements ITPPlayerListener.IOnSeekCompleteListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f85628d;

    public i(k kVar) {
        this.f85628d = kVar;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnSeekCompleteListener
    public final void onSeekComplete(ITPPlayer iTPPlayer) {
        k kVar = this.f85628d;
        String str = kVar.f85632r;
        kVar.H();
    }
}
