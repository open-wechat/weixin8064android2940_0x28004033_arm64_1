package com.tencent.mm.plugin.appbrand.video.player.thumb;

import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.ITPPlayerListener;

/* loaded from: classes14.dex */
public final class e implements ITPPlayerListener.IOnCompletionListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f85624d;

    public e(k kVar) {
        this.f85624d = kVar;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnCompletionListener
    public final void onCompletion(ITPPlayer iTPPlayer) {
        k kVar = this.f85624d;
        String str = kVar.f85632r;
        kVar.f302952a = 6;
        kVar.B();
    }
}
