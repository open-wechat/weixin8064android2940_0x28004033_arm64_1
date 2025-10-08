package fi0;

import com.tencent.mm.live.core.core.trtc.screencast.LiveScreenCastForegroundService;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes9.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ LiveScreenCastForegroundService f229436d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(LiveScreenCastForegroundService liveScreenCastForegroundService) {
        super(0);
        this.f229436d = liveScreenCastForegroundService;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j("FinderLiveScreenCastForegroundService", "#onRecorderDisconnectedCallback", null);
        this.f229436d.stopSelf();
        return f0.f319900a;
    }
}
