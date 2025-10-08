package com.tencent.mm.plugin.appbrand.av_device_usage;

import com.tencent.mm.autogen.events.LiveStateActionEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final /* synthetic */ class m extends kotlin.jvm.internal.m implements di5.a {
    public m(Object obj) {
        super(0, obj, o.class, "checkIsLivePusherInUse", "checkIsLivePusherInUse()Z", 0);
    }

    @Override // di5.a
    public Object invoke() {
        ((o) this.receiver).getClass();
        gp.b.u(a3.f181960a, false);
        LiveStateActionEvent liveStateActionEvent = new LiveStateActionEvent();
        liveStateActionEvent.e();
        liveStateActionEvent.f51824g.getClass();
        Boolean bool = Boolean.FALSE;
        m2.j("MicroMsg.DeviceOccupy", "checkLiveStatePlayingAsVisitorMic, isAnchor: %b, isAudioMicing: %b, isVideoMicing: %b", bool, bool, bool);
        return Boolean.valueOf(gp.b.m(a3.f181960a, false, null) || gp.b.o(a3.f181960a, false));
    }
}
