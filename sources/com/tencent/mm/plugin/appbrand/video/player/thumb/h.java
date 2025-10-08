package com.tencent.mm.plugin.appbrand.video.player.thumb;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.ITPPlayerListener;

/* loaded from: classes14.dex */
public final class h implements ITPPlayerListener.IOnPreparedListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f85627d;

    public h(k kVar) {
        this.f85627d = kVar;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnPreparedListener
    public final void onPrepared(ITPPlayer iTPPlayer) {
        k kVar = this.f85627d;
        String str = kVar.f85632r;
        if (kVar.A) {
            m2.j(this.f85627d.f85632r, "onPrepared, isPassiveDownloading, pausePlayerDownload", null);
            this.f85627d.P();
        }
        k kVar2 = this.f85627d;
        kVar2.f302952a = 2;
        kVar2.G();
        this.f85627d.K();
    }
}
