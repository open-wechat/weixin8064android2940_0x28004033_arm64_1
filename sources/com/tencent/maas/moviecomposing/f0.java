package com.tencent.maas.moviecomposing;

import com.tencent.mm.sdk.platformtools.m2;
import rq0.b7;
import rq0.b8;
import rq0.y8;

/* loaded from: classes6.dex */
public class f0 extends PlaybackSessionCallback$BaseCallback {

    /* renamed from: a, reason: collision with root package name */
    public final z f29936a;

    public f0(PlaybackSession playbackSession, z zVar, boolean z16) {
        super(playbackSession, z16);
        this.f29936a = zVar;
    }

    @Override // com.tencent.maas.moviecomposing.PlaybackSessionCallback$BaseCallback
    public void onInvoke(PlaybackSession playbackSession, Object obj) {
        z zVar = this.f29936a;
        if (zVar != null) {
            b7 b7Var = b7.f347808g;
            y8 y8Var = ((b8) zVar).f347814a;
            y8Var.B = b7Var;
            y8Var.f348524z.postValue(b7Var);
            m2.j("MovieComp.PlaybackControlUIC", "playbackSession did finish", null);
        }
    }
}
