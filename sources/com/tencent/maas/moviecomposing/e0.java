package com.tencent.maas.moviecomposing;

import com.tencent.maas.moviecomposing.PlaybackSessionCallback$PlaybackSessionCallbackArg;

/* loaded from: classes6.dex */
public class e0 extends PlaybackSessionCallback$BaseCallback {

    /* renamed from: a, reason: collision with root package name */
    public final v f29932a;

    public e0(PlaybackSession playbackSession, boolean z16, v vVar) {
        super(playbackSession, z16);
        this.f29932a = vVar;
    }

    @Override // com.tencent.maas.moviecomposing.PlaybackSessionCallback$BaseCallback
    public void onInvoke(PlaybackSession playbackSession, Object obj) {
        PlaybackSessionCallback$PlaybackSessionCallbackArg.OnHandleBoxSettingsDidChangeArg onHandleBoxSettingsDidChangeArg = (PlaybackSessionCallback$PlaybackSessionCallbackArg.OnHandleBoxSettingsDidChangeArg) obj;
        if (this.f29932a == null || onHandleBoxSettingsDidChangeArg == null) {
            return;
        }
        HandleBoxSettings handleBoxSettings = onHandleBoxSettingsDidChangeArg.handleBoxSettings;
        kotlin.jvm.internal.o.g(handleBoxSettings, "handleBoxSettings");
        handleBoxSettings.toString();
    }
}
