package com.tencent.maas.moviecomposing;

import com.tencent.maas.moviecomposing.PlaybackSessionCallback$PlaybackSessionCallbackArg;

/* loaded from: classes6.dex */
public class h0 extends PlaybackSessionCallback$BaseCallback {

    /* renamed from: a, reason: collision with root package name */
    public final w f29945a;

    public h0(PlaybackSession playbackSession, boolean z16, w wVar) {
        super(playbackSession, z16);
        this.f29945a = wVar;
    }

    @Override // com.tencent.maas.moviecomposing.PlaybackSessionCallback$BaseCallback
    public void onInvoke(PlaybackSession playbackSession, Object obj) {
        PlaybackSessionCallback$PlaybackSessionCallbackArg.OnSafeAreaTrackingArg onSafeAreaTrackingArg = (PlaybackSessionCallback$PlaybackSessionCallbackArg.OnSafeAreaTrackingArg) obj;
        w wVar = this.f29945a;
        if (wVar == null || onSafeAreaTrackingArg == null) {
            return;
        }
        boolean z16 = onSafeAreaTrackingArg.isSafe;
        String segmentID = onSafeAreaTrackingArg.segmentID;
        jq0.t tVar = (jq0.t) wVar;
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        boolean z17 = tVar.f282095h && tVar.f282094g;
        jq0.r rVar = tVar.f282088a;
        if (!z17 && (!tVar.f282093f.isEmpty()) && !z16) {
            ((jq0.l) rVar).f282070a.f282072a.performHapticFeedback(0, 2);
        }
        tVar.f282094g = !z16;
        jq0.l lVar = (jq0.l) rVar;
        lVar.a();
        boolean z18 = tVar.f282095h && tVar.f282094g;
        String safaPlaceTip = tVar.f282091d;
        if (z18) {
            kotlin.jvm.internal.o.f(safaPlaceTip, "safaPlaceTip");
            lVar.c(safaPlaceTip, true);
        } else {
            kotlin.jvm.internal.o.f(safaPlaceTip, "safaPlaceTip");
            lVar.c(safaPlaceTip, false);
        }
    }
}
