package com.tencent.mm.sdk.platformtools;

import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.ITPPlayerListener;

/* loaded from: classes6.dex */
public final class f6 implements ITPPlayerListener.IOnPreparedListener, ITPPlayerListener.IOnInfoListener, ITPPlayerListener.IOnStateChangeListener, ITPPlayerListener.IOnCompletionListener, ITPPlayerListener.IOnErrorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a6 f182076d;

    public f6(a6 a6Var) {
        this.f182076d = a6Var;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnCompletionListener
    public void onCompletion(ITPPlayer iTPPlayer) {
        m2.j("MicroMsg.PlaySoundNew", "onCompletion", null);
        ((rd5.t0) rd5.t0.f344539d).g(new d6(iTPPlayer, this.f182076d));
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnErrorListener
    public void onError(ITPPlayer iTPPlayer, int i16, int i17, long j16, long j17) {
        m2.j("MicroMsg.PlaySoundNew", "onError errType:" + i16 + " errorCode:" + i17 + ", arg:" + j16 + ' ' + j17, null);
        ((rd5.t0) rd5.t0.f344539d).g(new e6(iTPPlayer));
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnInfoListener
    public void onInfo(ITPPlayer iTPPlayer, int i16, long j16, long j17, Object obj) {
        m2.j("MicroMsg.PlaySoundNew", "onInfo, what:" + i16 + ' ' + j16 + ' ' + j17 + ' ' + obj, null);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnPreparedListener
    public void onPrepared(ITPPlayer iTPPlayer) {
        m2.j("MicroMsg.PlaySoundNew", "onPrepared", null);
        if (iTPPlayer != null) {
            iTPPlayer.start();
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnStateChangeListener
    public void onStateChange(int i16, int i17) {
        m2.j("MicroMsg.PlaySoundNew", "onStateChange " + i16 + ' ' + i17, null);
    }
}
