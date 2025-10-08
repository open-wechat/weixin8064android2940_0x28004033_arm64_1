package com.tencent.maas.moviecomposing;

import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.PlaybackSessionCallback$PlaybackSessionCallbackArg;
import rq0.a8;

/* loaded from: classes6.dex */
public class b0 extends PlaybackSessionCallback$BaseCallback {

    /* renamed from: a, reason: collision with root package name */
    public final r f29906a;

    public b0(PlaybackSession playbackSession, r rVar, boolean z16) {
        super(playbackSession, z16);
        this.f29906a = rVar;
    }

    @Override // com.tencent.maas.moviecomposing.PlaybackSessionCallback$BaseCallback
    public void onInvoke(PlaybackSession playbackSession, Object obj) {
        PlaybackSessionCallback$PlaybackSessionCallbackArg.MediaTimeChangeArg mediaTimeChangeArg = (PlaybackSessionCallback$PlaybackSessionCallbackArg.MediaTimeChangeArg) obj;
        r rVar = this.f29906a;
        if (rVar == null || mediaTimeChangeArg == null) {
            return;
        }
        MJTime mJTime = mediaTimeChangeArg.f29841a;
        mJTime.toMilliseconds();
        ((a8) rVar).f347772a.E.postValue(new ao0.w(mediaTimeChangeArg.f29842b, mJTime));
    }
}
