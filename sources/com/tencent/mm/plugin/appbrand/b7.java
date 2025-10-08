package com.tencent.mm.plugin.appbrand;

import com.tencent.mm.plugin.appbrand.floatball.AppBrandFloatBallHelper$AppBrandContentFloatBallEvent;
import com.tencent.mm.plugin.appbrand.jsapi.EventLocationBackgroundStateChanged;
import com.tencent.mm.plugin.appbrand.jsapi.openvoice.AppBrandVoIP1v1FloatBallEvent;
import com.tencent.mm.plugin.appbrand.location.AppBrandLocationReport$LocationInfoData;
import com.tencent.mm.plugin.appbrand.message.WxaAppMsgChannel;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class b7 implements com.tencent.mm.plugin.appbrand.ipc.i0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k6 f72355a;

    public b7(k6 k6Var) {
        this.f72355a = k6Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.i0
    public void a(Object obj) {
        if (obj instanceof EventLocationBackgroundStateChanged) {
            if (((EventLocationBackgroundStateChanged) obj).f74074d) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "locationBackgroundStateChanged, not listening, appId[%s]", this.f72355a.f70470m);
            this.f72355a.M.f341413a.t(r11.u.ON_STOP_BACKGROUND_LOCATION_LISTENING, null);
            return;
        }
        if (obj instanceof WxaAppMsgChannel) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "onCustomDataNotify, appId[%s], WxaAppMsgChannel msg", this.f72355a.f70470m);
            com.tencent.mm.plugin.appbrand.jsapi.msgchannel.h hVar = new com.tencent.mm.plugin.appbrand.jsapi.msgchannel.h();
            com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) this.f72355a.f70473p;
            WxaAppMsgChannel wxaAppMsgChannel = (WxaAppMsgChannel) obj;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.onReceiveMsgChannelJsApiEvent", "dispatch msg channel to web \uff0c msgContent:%s", wxaAppMsgChannel.f81050i);
            HashMap map = new HashMap();
            map.put("msgId", wxaAppMsgChannel.f81045d);
            map.put("sendTime", Long.valueOf(wxaAppMsgChannel.f81051m));
            map.put("msgType", Integer.valueOf(wxaAppMsgChannel.f81049h));
            map.put("msgContent", wxaAppMsgChannel.f81050i);
            hVar.u(c0Var);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.onReceiveMsgChannelJsApiEvent", "dispatch wxa msg channel", null);
            hVar.t(map);
            hVar.m();
            return;
        }
        if (obj instanceof AppBrandVoIP1v1FloatBallEvent) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "onCustomDataNotify, appId[%s], AppBrandVoIP1v1FloatBallEvent msg", this.f72355a.f70470m);
            if (((AppBrandVoIP1v1FloatBallEvent) obj).f77607d == 1) {
                i61.m1.b();
                return;
            }
            return;
        }
        if (obj instanceof AppBrandLocationReport$LocationInfoData) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "onCustomDataNotify appId[%s], receive LocationInfoData", this.f72355a.f70470m);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "isReported:%b", Boolean.valueOf(com.tencent.mm.plugin.appbrand.location.b.a(this.f72355a.f70470m)));
            if (com.tencent.mm.plugin.appbrand.location.b.a(this.f72355a.f70470m)) {
                return;
            }
            String str = this.f72355a.f70470m;
            synchronized (com.tencent.mm.plugin.appbrand.location.b.f80614b) {
                com.tencent.mm.plugin.appbrand.location.b.f80613a.put(str, Boolean.TRUE);
            }
            com.tencent.mm.plugin.appbrand.location.b.c((AppBrandLocationReport$LocationInfoData) obj, this.f72355a.a0().f28806v);
            return;
        }
        if (obj instanceof AppBrandFloatBallHelper$AppBrandContentFloatBallEvent) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "onCustomDataNotify, appId[%s], AppBrandContentFloatBallEvent msg", this.f72355a.f70470m);
            int i16 = ((AppBrandFloatBallHelper$AppBrandContentFloatBallEvent) obj).f73632d;
            if (i16 == 1) {
                this.f72355a.M.f341413a.t(r11.u.ON_REMOVE_CONTENT_FLOAT_WINDOW, null);
            } else if (i16 == 2) {
                this.f72355a.M.f341413a.t(r11.u.ON_ADDED_CONTENT_FLOAT_WINDOW, null);
            }
        }
    }
}
