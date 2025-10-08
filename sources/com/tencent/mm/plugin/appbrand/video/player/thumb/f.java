package com.tencent.mm.plugin.appbrand.video.player.thumb;

import com.tencent.mm.hardcoder.HardCoderJNI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.ITPPlayerListener;

/* loaded from: classes14.dex */
public final class f implements ITPPlayerListener.IOnErrorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f85625d;

    public f(k kVar) {
        this.f85625d = kVar;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnErrorListener
    public final void onError(ITPPlayer iTPPlayer, int i16, int i17, long j16, long j17) {
        k kVar = this.f85625d;
        m2.s(kVar.f85632r, "onError, errorType: " + i16 + ", errorCode: " + i17 + ", arg1: " + j16 + ", arg2: " + j17, null);
        if (1000 == i17) {
            return;
        }
        if (1100 == i16) {
            boolean z16 = false;
            if (11070000 <= i17 && i17 < 11080000) {
                z16 = true;
            }
            if (z16) {
                kVar.D(HardCoderJNI.CLIENT_CONNECT, i17 - 11070000);
                return;
            }
        }
        kVar.D((-10000) - i16, i17);
    }
}
