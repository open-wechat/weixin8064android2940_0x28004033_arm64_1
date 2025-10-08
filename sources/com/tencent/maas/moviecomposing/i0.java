package com.tencent.maas.moviecomposing;

import com.tencent.maas.moviecomposing.PlaybackSessionCallback$PlaybackSessionCallbackArg;
import kotlin.Result;
import rq0.r8;

/* loaded from: classes6.dex */
public class i0 extends PlaybackSessionCallback$BaseCallback {

    /* renamed from: a, reason: collision with root package name */
    public final x f29949a;

    public i0(PlaybackSession playbackSession, x xVar) {
        super(playbackSession);
        this.f29949a = xVar;
    }

    @Override // com.tencent.maas.moviecomposing.PlaybackSessionCallback$BaseCallback
    public void onInvoke(PlaybackSession playbackSession, Object obj) {
        PlaybackSessionCallback$PlaybackSessionCallbackArg.OnSnapshotCompleteArg onSnapshotCompleteArg = (PlaybackSessionCallback$PlaybackSessionCallbackArg.OnSnapshotCompleteArg) obj;
        x xVar = this.f29949a;
        if (xVar == null || onSnapshotCompleteArg == null) {
            return;
        }
        ((r8) xVar).f348312a.resumeWith(Result.m311constructorimpl(onSnapshotCompleteArg.bitmap));
    }
}
