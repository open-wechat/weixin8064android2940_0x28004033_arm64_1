package xj2;

import com.tencent.mm.plugin.finder.replay.FinderLiveThumbPlayerProxy;

/* loaded from: classes3.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public ho4.j0 f424180a;

    public final void a(String str) {
        FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayAudioManager", str + " AudioFocus gain!", null);
        ek2.a0 a0Var = k1.f424159r.a().f424176o;
        if (a0Var == null || (finderLiveThumbPlayerProxy = a0Var.f221889a) == null) {
            return;
        }
        finderLiveThumbPlayerProxy.setMute(false);
    }

    public final void b(String str) {
        FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayAudioManager", str + " AudioFocus lossTransient!", null);
        ek2.a0 a0Var = k1.f424159r.a().f424176o;
        if (a0Var == null || (finderLiveThumbPlayerProxy = a0Var.f221889a) == null) {
            return;
        }
        finderLiveThumbPlayerProxy.setMute(true);
    }
}
