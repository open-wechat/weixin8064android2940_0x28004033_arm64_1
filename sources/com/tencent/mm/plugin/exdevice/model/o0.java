package com.tencent.mm.plugin.exdevice.model;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.RemoteException;
import com.tencent.mm.autogen.events.BackupProcessMgrExitEvent;
import com.tencent.mm.autogen.events.ExDeviceBindHardDeviceEvent;
import com.tencent.mm.autogen.events.ExDeviceCancelNetworkDeviceTaskEvent;
import com.tencent.mm.autogen.events.ExDeviceCheckDeviceHasAbilityEvent;
import com.tencent.mm.autogen.events.ExDeviceCheckDeviceIsBoundEvent;
import com.tencent.mm.autogen.events.ExDeviceCheckNetworkDeviceUploadCdnEvent;
import com.tencent.mm.autogen.events.ExDeviceConnectDeviceEvent;
import com.tencent.mm.autogen.events.ExDeviceConnectLanDeviceEvent;
import com.tencent.mm.autogen.events.ExDeviceConnectStrategyActionEvent;
import com.tencent.mm.autogen.events.ExDeviceGetBoundDevicesEvent;
import com.tencent.mm.autogen.events.ExDeviceGetBoundIotDevicesEvent;
import com.tencent.mm.autogen.events.ExDeviceGetCurrentSSIDEvent;
import com.tencent.mm.autogen.events.ExDeviceGetDeviceInfosEvent;
import com.tencent.mm.autogen.events.ExDeviceGetLanDeviceInfosEvent;
import com.tencent.mm.autogen.events.ExDeviceGetNetworkDeviceInfoEvent;
import com.tencent.mm.autogen.events.ExDeviceGetTicketEvent;
import com.tencent.mm.autogen.events.ExDeviceHaveBindNetworkDeviceEvent;
import com.tencent.mm.autogen.events.ExDeviceIBeaconRangingEvent;
import com.tencent.mm.autogen.events.ExDeviceLanDeviceConnectStateEvent;
import com.tencent.mm.autogen.events.ExDeviceOPFromJSAPIEvent;
import com.tencent.mm.autogen.events.ExDeviceOnDeviceBindStateChangeEvent;
import com.tencent.mm.autogen.events.ExDeviceOnRecvDataFromDeviceEvent;
import com.tencent.mm.autogen.events.ExDeviceOpInChattingUIEvent;
import com.tencent.mm.autogen.events.ExDeviceOpenLanDeviceLibEvent;
import com.tencent.mm.autogen.events.ExDeviceScanDeviceEvent;
import com.tencent.mm.autogen.events.ExDeviceSendDataToDeviceEvent;
import com.tencent.mm.autogen.events.ExDeviceSendDataToLanDeviceEvent;
import com.tencent.mm.autogen.events.ExDeviceSendDataToNetworkDeviceEvent;
import com.tencent.mm.autogen.events.ExDeviceSetSendDataDirectionEvent;
import com.tencent.mm.autogen.events.ExDeviceSettingShowEvent;
import com.tencent.mm.autogen.events.ExDeviceSimpleBTBindDeviceEvent;
import com.tencent.mm.autogen.events.ExDeviceSimpleBTConnectDeviceEvent;
import com.tencent.mm.autogen.events.ExDeviceSimpleBTOnScanResultEvent;
import com.tencent.mm.autogen.events.ExDeviceSimpleBTScanDeviceEvent;
import com.tencent.mm.autogen.events.ExDeviceSimpleBTSendDataToDeviceEvent;
import com.tencent.mm.autogen.events.ExDeviceSimpleBTUploadDataToServerEvent;
import com.tencent.mm.autogen.events.ExDeviceStartScanLanDeviceEvent;
import com.tencent.mm.autogen.events.ExDeviceStopScanNetworkDeviceEvent;
import com.tencent.mm.autogen.events.ExDeviceSupportMsgTypeEvent;
import com.tencent.mm.autogen.events.ExDeviceUnBindHardDeviceEvent;
import com.tencent.mm.autogen.events.MMSwitchBackgroundPushEvent;
import com.tencent.mm.autogen.events.MMSwitchViewPushEvent;
import com.tencent.mm.autogen.events.OpFromExDeviceEvent;
import com.tencent.mm.autogen.events.StopAllChannelEvent;
import com.tencent.mm.autogen.events.StopAllChannelWithParamsEvent;
import com.tencent.mm.autogen.events.VoipCallingStatusEvent;
import com.tencent.mm.plugin.exdevice.jni.Java2CExDevice;
import com.tencent.mm.plugin.exdevice.service.ExDeviceService;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.storage.i8;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import dl.a5;
import dl.a6;
import dl.b6;
import dl.c6;
import dl.c7;
import dl.d7;
import dl.f6;
import dl.f7;
import dl.g7;
import dl.h5;
import dl.h6;
import dl.h7;
import dl.i5;
import dl.i7;
import dl.j5;
import dl.k5;
import dl.kn;
import dl.m7;
import dl.n5;
import dl.n6;
import dl.n7;
import dl.o5;
import dl.o6;
import dl.o7;
import dl.p5;
import dl.p7;
import dl.q5;
import dl.q6;
import dl.q7;
import dl.s6;
import dl.u00;
import dl.u5;
import dl.u7;
import dl.v5;
import dl.v6;
import dl.w5;
import dl.w6;
import dl.z5;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.n73;
import wq4.tl3;

/* loaded from: classes10.dex */
public class o0 {
    public final IListener A;
    public final IListener B;
    public final IListener C;
    public final IListener D;
    public final IListener E;
    public final IListener F;
    public final IListener G;
    public final IListener H;
    public final IListener I;

    /* renamed from: J */
    public final IListener f93466J;
    public final IListener K;
    public final IListener L;
    public final IListener M;
    public final IListener N;
    public final IListener O;
    public final IListener P;
    public final IListener Q;
    public j1 R;
    public z0 S;
    public boolean T;
    public final q3 U;
    public n0 V;

    /* renamed from: a */
    public final List f93467a;

    /* renamed from: b */
    public final Map f93468b;

    /* renamed from: c */
    public final IListener f93469c;

    /* renamed from: d */
    public final IListener f93470d;

    /* renamed from: e */
    public final IListener f93471e;

    /* renamed from: f */
    public final IListener f93472f;

    /* renamed from: g */
    public final IListener f93473g;

    /* renamed from: h */
    public final IListener f93474h;

    /* renamed from: i */
    public final IListener f93475i;

    /* renamed from: j */
    public final at4.a f93476j;

    /* renamed from: k */
    public final IListener f93477k;

    /* renamed from: l */
    public final IListener f93478l;

    /* renamed from: m */
    public final IListener f93479m;

    /* renamed from: n */
    public final IListener f93480n;

    /* renamed from: o */
    public final IListener f93481o;

    /* renamed from: p */
    public final IListener f93482p;

    /* renamed from: q */
    public final IListener f93483q;

    /* renamed from: r */
    public final IListener f93484r;

    /* renamed from: s */
    public final IListener f93485s;

    /* renamed from: t */
    public final IListener f93486t;

    /* renamed from: u */
    public final IListener f93487u;

    /* renamed from: v */
    public final IListener f93488v;

    /* renamed from: w */
    public final IListener f93489w;

    /* renamed from: x */
    public final IListener f93490x;

    /* renamed from: y */
    public final IListener f93491y;

    /* renamed from: z */
    public final IListener f93492z;

    public o0() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f93469c = new IListener<MMSwitchViewPushEvent>(b0Var) { // from class: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$1
            {
                this.__eventId = -983389737;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:107:0x029d  */
            @Override // com.tencent.mm.sdk.event.IListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public boolean callback(com.tencent.mm.sdk.event.IEvent r18) {
                /*
                    Method dump skipped, instructions count: 677
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        this.f93470d = new IListener<MMSwitchBackgroundPushEvent>(b0Var) { // from class: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$2
            {
                this.__eventId = -1526700946;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                this.f93266d.getClass();
                ((MMSwitchBackgroundPushEvent) iEvent).f51833g.getClass();
                yv1.h1.c().b(new aw1.i(0));
                return true;
            }
        };
        this.f93471e = new IListener<ExDeviceOpInChattingUIEvent>(b0Var) { // from class: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$3
            {
                this.__eventId = 1724825537;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ExDeviceOpInChattingUIEvent exDeviceOpInChattingUIEvent = (ExDeviceOpInChattingUIEvent) iEvent;
                o0 o0Var = this.f93277d;
                o0Var.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "handleOpInChattingUIEvent", null);
                if (x8.K0(exDeviceOpInChattingUIEvent.f51502g.f213903b)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceEventManager", "ExDeviceOpInChattingUIEventListener, userName is null", null);
                    return false;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "This biz is binded a device, notify chatting view to dimiss connect fail tips", null);
                q6 q6Var = exDeviceOpInChattingUIEvent.f51502g;
                o0Var.m(q6Var.f213903b, -1);
                int i16 = q6Var.f213902a;
                if (i16 == 0 || i16 == 3) {
                    a2 a2Var = a2.INSTANCE;
                    if (a2Var.c(false)) {
                        a2Var.e(q6Var.f213904c, new h0(o0Var, exDeviceOpInChattingUIEvent));
                        return true;
                    }
                }
                return o0Var.i(q6Var.f213902a, q6Var.f213903b);
            }
        };
        this.f93472f = new IListener<ExDeviceBindHardDeviceEvent>(b0Var) { // from class: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$4
            {
                this.__eventId = 672409123;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                com.tencent.mm.modelbase.n1 n1Var;
                ExDeviceBindHardDeviceEvent exDeviceBindHardDeviceEvent = (ExDeviceBindHardDeviceEvent) iEvent;
                this.f93288d.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "receive ExDeviceBindHardDeviceEvent", null);
                a5 a5Var = exDeviceBindHardDeviceEvent.f51460g;
                int i16 = a5Var.f212280c;
                int i17 = a5Var.f212279b;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "now optype is %d, subscribeFlag is %d", Integer.valueOf(i16), Integer.valueOf(i17));
                a5 a5Var2 = exDeviceBindHardDeviceEvent.f51460g;
                if (i16 == 1) {
                    e2 e2Var = new e2(a5Var2.f212278a, i17);
                    rg0.j1.n().f345592b.g(e2Var);
                    exDeviceBindHardDeviceEvent.f51461h.f212376a = e2Var;
                } else if (i16 == 2 && (n1Var = a5Var2.f212281d) != null) {
                    rg0.j1.n().f345592b.d((e2) n1Var);
                }
                return true;
            }
        };
        this.f93473g = new IListener<ExDeviceUnBindHardDeviceEvent>(b0Var) { // from class: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$5
            {
                this.__eventId = 1139134730;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ExDeviceUnBindHardDeviceEvent exDeviceUnBindHardDeviceEvent = (ExDeviceUnBindHardDeviceEvent) iEvent;
                this.f93292d.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "receive ExDeviceUnBindHardDeviceEvent", null);
                l3.fa().e(0);
                if (x8.K0(exDeviceUnBindHardDeviceEvent.f51533g.f214338a)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceEventManager", "brandName is null, can not unbind device", null);
                    return false;
                }
                tl3 tl3Var = new tl3();
                tl3Var.f410857e = "";
                tl3Var.f410856d = exDeviceUnBindHardDeviceEvent.f51533g.f214338a;
                rg0.j1.n().f345592b.g(new r2(tl3Var, 1));
                return true;
            }
        };
        this.f93474h = new IListener<StopAllChannelEvent>(b0Var) { // from class: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$6
            {
                this.__eventId = -1986067706;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                this.f93293d.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "receive StopAllChannelEvent", null);
                l3.fa().f(false);
                d0 d0VarFa = l3.fa();
                yv1.r rVar = d0VarFa.f93320a;
                if (rVar != null && rVar.f439964e) {
                    try {
                        gu4.f0.g(d0VarFa.f93320a, "exdevice", true, oq4.l.e("exdevice"));
                    } catch (Exception unused) {
                    }
                }
                return true;
            }
        };
        this.f93475i = new IListener<StopAllChannelWithParamsEvent>(b0Var) { // from class: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$7
            {
                this.__eventId = 1874814330;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                this.f93294d.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "receive StopAllChannelWithParamsEvent", null);
                d0 d0VarFa = l3.fa();
                ((StopAllChannelWithParamsEvent) iEvent).f52210g.getClass();
                d0VarFa.f(true);
                return true;
            }
        };
        this.f93476j = new k0(this);
        this.f93477k = new IListener<ExDeviceGetBoundDevicesEvent>(b0Var) { // from class: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$9
            {
                this.__eventId = 897978462;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                o0.a(this.f93295d, ((ExDeviceGetBoundDevicesEvent) iEvent).f51477g.f213979a, false);
                return true;
            }
        };
        this.f93478l = new IListener<ExDeviceGetBoundIotDevicesEvent>(b0Var) { // from class: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$10
            {
                this.__eventId = -1926883670;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                o0.a(this.f93256d, ((ExDeviceGetBoundIotDevicesEvent) iEvent).f51478g.f214073a, true);
                return true;
            }
        };
        this.f93479m = new IListener<ExDeviceIBeaconRangingEvent>(b0Var) { // from class: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$11
            {
                this.__eventId = -128356652;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ExDeviceIBeaconRangingEvent exDeviceIBeaconRangingEvent = (ExDeviceIBeaconRangingEvent) iEvent;
                this.f93257d.getClass();
                if (exDeviceIBeaconRangingEvent == null) {
                    return true;
                }
                f6 f6Var = exDeviceIBeaconRangingEvent.f51491g;
                String str = f6Var.f212787a;
                boolean z16 = f6Var.f212788b;
                d0 d0VarFa = l3.fa();
                d0VarFa.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceConnectManager", "ranging, uuid = %s, op = %s", str, String.valueOf(z16));
                ((rd5.t0) rd5.t0.f344539d).h(new v(d0VarFa, str, z16), "MicroMsg.exdevice.ExdeviceConnectManager|ranging");
                return true;
            }
        };
        this.f93480n = new IListener<ExDeviceScanDeviceEvent>(b0Var) { // from class: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$12
            {
                this.__eventId = 874941134;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ExDeviceScanDeviceEvent exDeviceScanDeviceEvent = (ExDeviceScanDeviceEvent) iEvent;
                o0 o0Var = this.f93258d;
                o0Var.getClass();
                s6 s6Var = exDeviceScanDeviceEvent.f51504g;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "handleScanDeviceEvent: brandName=%s, op=%s, btVersion=%s", s6Var.f214074a, Boolean.valueOf(s6Var.f214075b), Integer.valueOf(exDeviceScanDeviceEvent.f51504g.f214076c));
                int i16 = exDeviceScanDeviceEvent.f51504g.f214076c;
                if (i16 != 0 && i16 != 1) {
                    if (!ej1.a.d(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceEventManager", "invalid btVersion %s, return fail", Integer.valueOf(i16));
                        exDeviceScanDeviceEvent.f51505h.f214145a = false;
                        return false;
                    }
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.exdevice.ExdeviceEventManager", "invalid btVersion %s, use defalut BLE", Integer.valueOf(i16));
                    i16 = 0;
                }
                if (exDeviceScanDeviceEvent.f51504g.f214075b) {
                    w2 w2VarE = w2.e();
                    String str = exDeviceScanDeviceEvent.f51504g.f214074a;
                    f0 f0Var = new f0(o0Var);
                    w2VarE.getClass();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ScanDeviceLogic", "startScanDevice, brandName=%s", str);
                    if (x8.K0(str)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ScanDeviceLogic", "brand name is null", null);
                    } else {
                        w2VarE.f93548e = str;
                        w2VarE.f93547d = f0Var;
                        w2VarE.f93550g.clear();
                        Iterator it = w2VarE.f93551h.iterator();
                        while (it.hasNext()) {
                            com.tencent.mm.modelbase.n1 n1Var = (com.tencent.mm.modelbase.n1) it.next();
                            if (n1Var != null) {
                                rg0.j1.n().f345592b.d(n1Var);
                            }
                        }
                        w2VarE.f93551h.clear();
                        synchronized (w2.f93544o) {
                            w2.f93545p.clear();
                        }
                        if (w2VarE.f93549f) {
                            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.exdevice.ScanDeviceLogic", "still scanning. just change brand name and callback", null);
                        } else {
                            w2VarE.f93549f = true;
                            rg0.j1.n().f345592b.a(542, w2VarE);
                            l3.fa().d(i16, w2VarE);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ScanDeviceLogic", "should start scan, startTimer", null);
                            w2VarE.f93552i.c(12000L, 12000L);
                        }
                    }
                } else {
                    w2.e().h(i16);
                }
                exDeviceScanDeviceEvent.f51505h.f214145a = true;
                return true;
            }
        };
        this.f93481o = new IListener<ExDeviceGetTicketEvent>(b0Var) { // from class: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$13
            {
                this.__eventId = 1053529393;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ExDeviceGetTicketEvent exDeviceGetTicketEvent = (ExDeviceGetTicketEvent) iEvent;
                o0 o0Var = this.f93259d;
                o0Var.getClass();
                b6 b6Var = exDeviceGetTicketEvent.f51487g;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "handleGetTicketEvent: brandName=%s, deviceId=%s, type=%d", b6Var.f212377a, b6Var.f212378b, Integer.valueOf(b6Var.f212379c));
                n73 n73Var = new n73();
                b6 b6Var2 = exDeviceGetTicketEvent.f51487g;
                n73Var.f405451d = b6Var2.f212379c;
                boolean z16 = false;
                n73Var.f405452e = 0;
                tl3 tl3Var = new tl3();
                n73Var.f405453f = tl3Var;
                tl3Var.f410857e = b6Var2.f212378b;
                tl3Var.f410856d = b6Var2.f212377a;
                LinkedList linkedList = new LinkedList();
                linkedList.add(n73Var);
                e0 e0Var = new e0(o0Var, exDeviceGetTicketEvent);
                t2 t2Var = new t2(linkedList, b6Var2.f212377a, b6Var2.f212380d);
                rg0.j1.n().f345592b.a(543, e0Var);
                if (!rg0.j1.n().f345592b.h(t2Var, 0)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceEventManager", "network().getNetSceneQueue().doScene failed!!!", null);
                    rg0.j1.n().f345592b.s(543, e0Var);
                    c6 c6Var = exDeviceGetTicketEvent.f51488h;
                    z16 = true;
                    c6Var.f212466a = true;
                    c6Var.f212467b = null;
                    Runnable runnable = exDeviceGetTicketEvent.f181874d;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
                return z16;
            }
        };
        this.f93482p = new IListener<ExDeviceConnectDeviceEvent>(b0Var) { // from class: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$14
            {
                this.__eventId = -570028653;
            }

            /* JADX WARN: Removed duplicated region for block: B:35:0x00d1  */
            @Override // com.tencent.mm.sdk.event.IListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public boolean callback(com.tencent.mm.sdk.event.IEvent r18) {
                /*
                    Method dump skipped, instructions count: 286
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$14.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        this.f93483q = new IListener<ExDeviceConnectStrategyActionEvent>(b0Var) { // from class: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$15
            {
                this.__eventId = -286594752;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ExDeviceConnectStrategyActionEvent exDeviceConnectStrategyActionEvent = (ExDeviceConnectStrategyActionEvent) iEvent;
                this.f93261d.getClass();
                zv1.c cVarYa = l3.ya();
                p5 p5Var = exDeviceConnectStrategyActionEvent.f51475g;
                zv1.b bVarM1 = cVarYa.m1(p5Var.f213814a, p5Var.f213815b);
                q5 q5Var = exDeviceConnectStrategyActionEvent.f51476h;
                if (bVarM1 == null || (bVarM1.field_connStrategy & 16) != 0) {
                    q5Var.f213901a = false;
                } else {
                    p5 p5Var2 = exDeviceConnectStrategyActionEvent.f51475g;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "CONNECT_STRATEGY_IGNORE_ON_CHAT disable, (%s) do not disconnect ble device(%s)", p5Var2.f213814a, p5Var2.f213815b);
                    q5Var.f213901a = true;
                }
                return true;
            }
        };
        this.f93484r = new IListener<ExDeviceSendDataToDeviceEvent>(b0Var) { // from class: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$16
            {
                this.__eventId = 2061259934;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ExDeviceSendDataToDeviceEvent exDeviceSendDataToDeviceEvent = (ExDeviceSendDataToDeviceEvent) iEvent;
                o0 o0Var = this.f93262d;
                o0Var.getClass();
                v6 v6Var = exDeviceSendDataToDeviceEvent.f51507g;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "handleSendDataToDeviceEvent: brandName=%s, deviceId=%s", v6Var.f214335a, v6Var.f214336b);
                v6 v6Var2 = exDeviceSendDataToDeviceEvent.f51507g;
                boolean zM0 = x8.M0(v6Var2.f214337c);
                w6 w6Var = exDeviceSendDataToDeviceEvent.f51508h;
                if (zM0) {
                    w6Var.f214446a = false;
                    return false;
                }
                zv1.b bVarD1 = l3.ya().d1(v6Var2.f214336b);
                if (bVarD1 == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceEventManager", "hdInfo error", null);
                    w6Var.f214446a = false;
                    return false;
                }
                if (!(yv1.h1.a().c(bVarD1.field_mac) == 2)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceEventManager", "haven't connect", null);
                    w6Var.f214446a = false;
                    return false;
                }
                if (!yv1.h1.a().g(bVarD1.field_mac)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceEventManager", "haven't authed", null);
                    w6Var.f214446a = false;
                    return false;
                }
                if (w2.e().f93549f) {
                    w2.e().h(o0Var.c(bVarD1));
                }
                yv1.h1.c().b(new aw1.g(v6Var2.f214337c, 10001, bVarD1.field_mac));
                w6Var.f214446a = true;
                return true;
            }
        };
        this.f93485s = new IListener<ExDeviceOPFromJSAPIEvent>(b0Var) { // from class: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$17
            {
                this.__eventId = 530273677;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                d0 d0VarFa;
                yv1.r rVar;
                ExDeviceOPFromJSAPIEvent exDeviceOPFromJSAPIEvent = (ExDeviceOPFromJSAPIEvent) iEvent;
                this.f93263d.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "handleDeviceOPFromJSAPIEvent: %d", Integer.valueOf(exDeviceOPFromJSAPIEvent.f51497g.f213487a));
                if (exDeviceOPFromJSAPIEvent.f51497g.f213487a == 1 && ((rVar = (d0VarFa = l3.fa()).f93320a) == null || !rVar.f439964e)) {
                    if (d0VarFa.f93320a == null) {
                        d0VarFa.f93320a = new yv1.r();
                    }
                    yv1.r rVar2 = d0VarFa.f93320a;
                    rVar2.f439963d = new b0(d0VarFa, 0);
                    rVar2.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
                }
                return true;
            }
        };
        this.f93486t = new IListener<ExDeviceGetDeviceInfosEvent>(b0Var) { // from class: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$18
            {
                this.__eventId = 1224343208;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws JSONException {
                ExDeviceGetDeviceInfosEvent exDeviceGetDeviceInfosEvent = (ExDeviceGetDeviceInfosEvent) iEvent;
                this.f93264d.getClass();
                v5 v5Var = exDeviceGetDeviceInfosEvent.f51481g;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "handleGetDeviceInfosEvent: brandName=%s, context=%s", v5Var.f214334b, v5Var.f214333a);
                LinkedList linkedListR0 = l3.ya().R0(exDeviceGetDeviceInfosEvent.f51481g.f214334b);
                JSONArray jSONArray = new JSONArray();
                try {
                    Iterator it = linkedListR0.iterator();
                    while (it.hasNext()) {
                        zv1.b bVar = (zv1.b) it.next();
                        if (!linkedListR0.isEmpty()) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("deviceId", bVar.field_deviceID);
                            if (yv1.h1.a().c(bVar.field_mac) == 2) {
                                jSONObject.put("state", "connected");
                            } else {
                                jSONObject.put("state", "disconnected");
                            }
                            jSONArray.put(jSONObject);
                        }
                    }
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceEventManager", "Ex in handleGetDeviceInfosEvent, %s", e16.getMessage());
                }
                w5 w5Var = exDeviceGetDeviceInfosEvent.f51482h;
                w5Var.f214445b = jSONArray;
                w5Var.f214444a = true;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "GetDeviceInfos: %s", jSONArray.toString());
                return true;
            }
        };
        this.f93487u = new IListener<ExDeviceSetSendDataDirectionEvent>(b0Var) { // from class: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$19
            {
                this.__eventId = 1654375478;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ExDeviceSetSendDataDirectionEvent exDeviceSetSendDataDirectionEvent = (ExDeviceSetSendDataDirectionEvent) iEvent;
                this.f93265d.getClass();
                c7 c7Var = exDeviceSetSendDataDirectionEvent.f51514g;
                String str = c7Var.f212468a;
                Integer numValueOf = Integer.valueOf(c7Var.f212469b);
                c7 c7Var2 = exDeviceSetSendDataDirectionEvent.f51514g;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "handleSetSendDataDirectionEvent: %s, %s, %s", str, numValueOf, Boolean.valueOf(c7Var2.f212470c));
                boolean z16 = c7Var2.f212470c;
                d7 d7Var = exDeviceSetSendDataDirectionEvent.f51515h;
                if (z16) {
                    mv1.s.a().f307319f.clear();
                    d7Var.f212581a = true;
                } else if (x8.K0(c7Var2.f212468a)) {
                    d7Var.f212581a = false;
                } else {
                    mv1.s sVarA = mv1.s.a();
                    String str2 = c7Var2.f212468a;
                    int i16 = c7Var2.f212469b;
                    sVarA.getClass();
                    if (!x8.K0(str2)) {
                        sVarA.f307319f.put(str2, Integer.valueOf(i16));
                    }
                    d7Var.f212581a = true;
                }
                return true;
            }
        };
        this.f93488v = new IListener<ExDeviceSimpleBTScanDeviceEvent>(b0Var) { // from class: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$20
            {
                this.__eventId = 1180032426;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ExDeviceSimpleBTScanDeviceEvent exDeviceSimpleBTScanDeviceEvent = (ExDeviceSimpleBTScanDeviceEvent) iEvent;
                o0 o0Var = this.f93267d;
                o0Var.getClass();
                if (exDeviceSimpleBTScanDeviceEvent == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceEventManager", "event is not instanceof ExDeviceSimpleBTScanDeviceEvent", null);
                    return false;
                }
                boolean zF = o0Var.f();
                m7 m7Var = exDeviceSimpleBTScanDeviceEvent.f51524g;
                if (zF) {
                    m7Var.getClass();
                } else {
                    m7Var.getClass();
                }
                return true;
            }
        };
        this.f93489w = new IListener<ExDeviceSimpleBTConnectDeviceEvent>(b0Var) { // from class: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$21
            {
                this.__eventId = 253852983;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ExDeviceSimpleBTConnectDeviceEvent exDeviceSimpleBTConnectDeviceEvent = (ExDeviceSimpleBTConnectDeviceEvent) iEvent;
                o0 o0Var = this.f93268d;
                o0Var.getClass();
                if (exDeviceSimpleBTConnectDeviceEvent == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceEventManager", "event is not instanceof ExDeviceSimpleBTConnectDeviceEvent", null);
                    return false;
                }
                h7 h7Var = exDeviceSimpleBTConnectDeviceEvent.f51519g;
                boolean zD = h7Var.f213000b ? o0Var.d(h7Var.f212999a) : o0Var.e(h7Var.f212999a);
                i7 i7Var = exDeviceSimpleBTConnectDeviceEvent.f51520h;
                if (zD) {
                    i7Var.getClass();
                } else {
                    i7Var.getClass();
                }
                return true;
            }
        };
        this.f93490x = new IListener<ExDeviceSimpleBTSendDataToDeviceEvent>(b0Var) { // from class: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$22
            {
                this.__eventId = 580981370;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ExDeviceSimpleBTSendDataToDeviceEvent exDeviceSimpleBTSendDataToDeviceEvent = (ExDeviceSimpleBTSendDataToDeviceEvent) iEvent;
                o0 o0Var = this.f93269d;
                o0Var.getClass();
                if (exDeviceSimpleBTSendDataToDeviceEvent == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceEventManager", "event is not instanceof ExDeviceSimpleBTSendDataToDeviceEvent", null);
                    return false;
                }
                n7 n7Var = exDeviceSimpleBTSendDataToDeviceEvent.f51525g;
                n7Var.getClass();
                n7Var.getClass();
                boolean zG = o0Var.g(null, null);
                o7 o7Var = exDeviceSimpleBTSendDataToDeviceEvent.f51526h;
                if (zG) {
                    o7Var.getClass();
                } else {
                    o7Var.getClass();
                }
                return true;
            }
        };
        this.f93491y = new IListener<ExDeviceSimpleBTBindDeviceEvent>(b0Var) { // from class: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$23
            {
                this.__eventId = 1772972010;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ExDeviceSimpleBTBindDeviceEvent exDeviceSimpleBTBindDeviceEvent = (ExDeviceSimpleBTBindDeviceEvent) iEvent;
                this.f93270d.getClass();
                boolean z16 = false;
                if (exDeviceSimpleBTBindDeviceEvent == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceEventManager", "event is not instanceof ExDeviceSimpleBTBindDeviceEvent", null);
                    return false;
                }
                f7 f7Var = exDeviceSimpleBTBindDeviceEvent.f51517g;
                f7Var.getClass();
                zv1.b bVarE1 = l3.ya().e1(ew1.i.h(null));
                g7 g7Var = exDeviceSimpleBTBindDeviceEvent.f51518h;
                if (bVarE1 != null) {
                    f7Var.getClass();
                    g7Var.getClass();
                } else {
                    f7Var.getClass();
                    if (x8.K0(null)) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceEventManager", "mac is null or nil", null);
                    } else {
                        int iO = rg0.j1.n().f345592b.o();
                        if (iO == 4 || iO == 6) {
                            if (rg0.j1.n().f345592b.h(new f2(ew1.i.h(null), null, "3", 0L), 0)) {
                                z16 = true;
                            } else {
                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceEventManager", "do NetSceneBindUnauthDevice fail", null);
                            }
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceEventManager", "net work state is not connected, current state is %d", Integer.valueOf(iO));
                        }
                    }
                    if (z16) {
                        g7Var.getClass();
                    } else {
                        g7Var.getClass();
                    }
                }
                return true;
            }
        };
        new IListener<ExDeviceSimpleBTUploadDataToServerEvent>(b0Var) { // from class: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$24
            {
                this.__eventId = -1008604268;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws Throwable {
                ExDeviceSimpleBTUploadDataToServerEvent exDeviceSimpleBTUploadDataToServerEvent = (ExDeviceSimpleBTUploadDataToServerEvent) iEvent;
                o0 o0Var = this.f93271d;
                o0Var.getClass();
                if (exDeviceSimpleBTUploadDataToServerEvent == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceEventManager", "event is not instanceof ExDeviceSimpleBTUploadDataToServerEvent", null);
                    return false;
                }
                p7 p7Var = exDeviceSimpleBTUploadDataToServerEvent.f51527g;
                p7Var.getClass();
                p7Var.getClass();
                boolean zH = o0Var.h(null, null, null);
                q7 q7Var = exDeviceSimpleBTUploadDataToServerEvent.f51528h;
                if (zH) {
                    q7Var.getClass();
                } else {
                    q7Var.getClass();
                }
                return true;
            }
        };
        this.f93492z = new IListener<ExDeviceCheckDeviceIsBoundEvent>(b0Var) { // from class: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$25
            {
                this.__eventId = 669171147;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ExDeviceCheckDeviceIsBoundEvent exDeviceCheckDeviceIsBoundEvent = (ExDeviceCheckDeviceIsBoundEvent) iEvent;
                this.f93272d.getClass();
                h5 h5Var = exDeviceCheckDeviceIsBoundEvent.f51467g;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "handleExDeviceCheckDeviceIsBoundEvent: deviceType(%s), deviceId(%s)", h5Var.f212994a, h5Var.f212995b);
                h5 h5Var2 = exDeviceCheckDeviceIsBoundEvent.f51467g;
                String str = h5Var2.f212994a;
                i5 i5Var = exDeviceCheckDeviceIsBoundEvent.f51468h;
                if (str == null || h5Var2.f212995b == null) {
                    i5Var.f213129a = false;
                } else {
                    i5Var.f213129a = l3.ya().S0(h5Var2.f212995b, h5Var2.f212994a) != null;
                }
                return true;
            }
        };
        this.A = new IListener<ExDeviceCheckDeviceHasAbilityEvent>(b0Var) { // from class: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$26
            {
                this.__eventId = -1236022299;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ExDeviceCheckDeviceHasAbilityEvent exDeviceCheckDeviceHasAbilityEvent = (ExDeviceCheckDeviceHasAbilityEvent) iEvent;
                this.f93273d.getClass();
                exDeviceCheckDeviceHasAbilityEvent.f51465g.getClass();
                exDeviceCheckDeviceHasAbilityEvent.f51465g.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "handleExDeviceCheckDeviceHasAbilityEvent: deviceType(%s), deviceId(%s)", null, null);
                exDeviceCheckDeviceHasAbilityEvent.f51466h.getClass();
                return true;
            }
        };
        this.B = new IListener<ExDeviceGetCurrentSSIDEvent>(b0Var) { // from class: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$27
            {
                this.__eventId = -1330130397;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ExDeviceGetCurrentSSIDEvent exDeviceGetCurrentSSIDEvent = (ExDeviceGetCurrentSSIDEvent) iEvent;
                this.f93274d.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "handleExDeviceGetCurrentSSIDEvent: opCode = %b", Boolean.valueOf(exDeviceGetCurrentSSIDEvent.f51479g.f214144a));
                boolean z16 = exDeviceGetCurrentSSIDEvent.f51479g.f214144a;
                u5 u5Var = exDeviceGetCurrentSSIDEvent.f51480h;
                if (z16) {
                    String strE = com.tencent.mm.sdk.platformtools.v0.f182545a.e(false);
                    if (x8.K0(strE)) {
                        u5Var.f214210a = false;
                        u5Var.f214211b = null;
                    } else {
                        u5Var.f214210a = true;
                        u5Var.f214211b = strE.replaceAll("\"", "");
                    }
                } else {
                    u5Var.f214210a = false;
                    u5Var.f214211b = null;
                }
                return true;
            }
        };
        this.C = new IListener<BackupProcessMgrExitEvent>(b0Var) { // from class: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$28
            {
                this.__eventId = 176812961;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                this.f93275d.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "Wechat exit, stop ExDeviceService.", null);
                Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                if (x8.R0(context, z9.f182653e)) {
                    try {
                        d0 d0VarFa = l3.fa();
                        yv1.r rVar = d0VarFa.f93320a;
                        if (rVar != null) {
                            if (rVar.f439964e) {
                                try {
                                    gu4.f0.g(d0VarFa.f93320a, "exdevice", true, oq4.l.e("exdevice"));
                                } catch (Exception unused) {
                                }
                            }
                        }
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.exdevice.ExDeviceServiceHelper", "unbindService() Service is not start by bindService.%s", e16.getMessage());
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.exdevice.ExDeviceServiceHelper", e16, "", new Object[0]);
                    }
                    gu4.f0.f(new Intent(context, (Class<?>) ExDeviceService.class), "exdevice", true, oq4.l.e("exdevice"));
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExDeviceServiceHelper", "exdevice is not alive", null);
                }
                return true;
            }
        };
        this.D = new IListener<ExDeviceHaveBindNetworkDeviceEvent>(b0Var) { // from class: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$29
            {
                this.__eventId = -1795454092;
            }

            /* JADX WARN: Removed duplicated region for block: B:131:0x01e5  */
            /* JADX WARN: Removed duplicated region for block: B:135:0x0203  */
            /* JADX WARN: Removed duplicated region for block: B:191:0x02d4  */
            @Override // com.tencent.mm.sdk.event.IListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public boolean callback(com.tencent.mm.sdk.event.IEvent r21) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 739
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$29.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        this.E = new IListener<ExDeviceSupportMsgTypeEvent>(b0Var) { // from class: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$30
            {
                this.__eventId = -757470571;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ExDeviceSupportMsgTypeEvent exDeviceSupportMsgTypeEvent = (ExDeviceSupportMsgTypeEvent) iEvent;
                u7 u7Var = exDeviceSupportMsgTypeEvent.f51532h;
                exDeviceSupportMsgTypeEvent.f51531g.getClass();
                this.f93278d.getClass();
                i8 i8VarCh = sn0.g0.ch(null, 0L);
                if (i8VarCh != null && i8VarCh.getMsgId() != 0) {
                    int type = i8VarCh.getType();
                    String strJ = i8VarCh.j();
                    if (i8VarCh.n2()) {
                        rn0.q qVarU = rn0.q.u(strJ);
                        if (qVarU == null) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceEventManager", "get content is null", null);
                        } else {
                            int i16 = qVarU.f347435i;
                            if (i16 == 3 || i16 == 76 || i16 == 92 || i16 != 4) {
                            }
                        }
                    } else if (type != 3) {
                    }
                }
                u7Var.getClass();
                return true;
            }
        };
        this.F = new IListener<ExDeviceGetNetworkDeviceInfoEvent>(b0Var) { // from class: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$31
            {
                this.__eventId = 2118494885;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ExDeviceGetNetworkDeviceInfoEvent exDeviceGetNetworkDeviceInfoEvent = (ExDeviceGetNetworkDeviceInfoEvent) iEvent;
                o0 o0Var = this.f93279d;
                o0Var.getClass();
                z5 z5Var = exDeviceGetNetworkDeviceInfoEvent.f51485g;
                z0 z0Var = new z0(z5Var.f214704a, z5Var.f214708e);
                o0Var.S = z0Var;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceSendDataToNetworkDevice", "startScanWCLanDevice...", null);
                Java2CExDevice.startScanWCLanDeviceV2(new byte[0], 1000);
                z0Var.f93575d = false;
                new e4(new x0(z0Var), false).c(3000L, 3000L);
                z0 z0Var2 = o0Var.S;
                z5 z5Var2 = exDeviceGetNetworkDeviceInfoEvent.f51485g;
                long j16 = z5Var2.f214704a;
                String str = z5Var2.f214705b;
                String str2 = z5Var2.f214706c;
                String str3 = z5Var2.f214707d;
                String str4 = z5Var2.f214708e;
                z0Var2.getClass();
                ArrayList arrayList = new ArrayList();
                z0Var2.f93579h = j16;
                z0Var2.f93580i = str4;
                z0Var2.f93581m = str;
                z0Var2.f93582n = str2;
                z0Var2.f93583o = str3;
                ArrayList arrayList2 = (ArrayList) z0Var2.f93592x;
                int size = arrayList2.size();
                for (int i16 = 0; i16 < size; i16++) {
                    HashMap map = new HashMap();
                    map.put("deviceType", ((zv1.b) arrayList2.get(i16)).field_deviceType);
                    map.put("deviceID", ((zv1.b) arrayList2.get(i16)).field_deviceID);
                    map.put("displayName", p.c((zv1.b) arrayList2.get(i16)));
                    map.put("iconUrl", ((zv1.b) arrayList2.get(i16)).f248199z);
                    map.put("ability", ((zv1.b) arrayList2.get(i16)).H);
                    map.put("abilityInf", ((zv1.b) arrayList2.get(i16)).I);
                    arrayList.add(map);
                }
                z0 z0Var3 = o0Var.S;
                long j17 = z5Var2.f214704a;
                String str5 = z5Var2.f214705b;
                String str6 = z5Var2.f214706c;
                String str7 = z5Var2.f214707d;
                String str8 = z5Var2.f214708e;
                z0Var3.f93579h = j17;
                z0Var3.f93580i = str8;
                z0Var3.f93581m = str5;
                z0Var3.f93582n = str6;
                z0Var3.f93583o = str7;
                List list = z0Var3.f93593y;
                int size2 = arrayList.size();
                a6 a6Var = exDeviceGetNetworkDeviceInfoEvent.f51486h;
                if (size2 > 0 || (list != null && ((ArrayList) list).size() > 0)) {
                    a6Var.f212282a = arrayList;
                    a6Var.f212283b = list;
                    a6Var.f212284c = true;
                } else {
                    a6Var.f212284c = false;
                }
                return true;
            }
        };
        this.G = new IListener<ExDeviceSendDataToNetworkDeviceEvent>(b0Var) { // from class: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$32
            {
                this.__eventId = -1115513124;
            }

            /* JADX WARN: Removed duplicated region for block: B:115:0x04c8 A[PHI: r11 r17
  0x04c8: PHI (r11v9 java.lang.String) = 
  (r11v2 java.lang.String)
  (r11v3 java.lang.String)
  (r11v3 java.lang.String)
  (r11v7 java.lang.String)
  (r11v7 java.lang.String)
  (r11v7 java.lang.String)
  (r11v10 java.lang.String)
 binds: [B:114:0x04c1, B:85:0x03c1, B:82:0x039b, B:87:0x03cd, B:97:0x0413, B:112:0x04a4, B:75:0x0360] A[DONT_GENERATE, DONT_INLINE]
  0x04c8: PHI (r17v6 dl.a7) = (r17v3 dl.a7), (r17v3 dl.a7), (r17v3 dl.a7), (r17v4 dl.a7), (r17v4 dl.a7), (r17v4 dl.a7), (r17v7 dl.a7) binds: [B:114:0x04c1, B:85:0x03c1, B:82:0x039b, B:87:0x03cd, B:97:0x0413, B:112:0x04a4, B:75:0x0360] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:117:0x04cb  */
            /* JADX WARN: Removed duplicated region for block: B:118:0x04d2  */
            /* JADX WARN: Removed duplicated region for block: B:153:0x0556  */
            /* JADX WARN: Removed duplicated region for block: B:157:0x0585  */
            /* JADX WARN: Removed duplicated region for block: B:165:0x05f7  */
            /* JADX WARN: Removed duplicated region for block: B:88:0x03cf  */
            @Override // com.tencent.mm.sdk.event.IListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public boolean callback(com.tencent.mm.sdk.event.IEvent r31) throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 1792
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$32.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        this.H = new IListener<ExDeviceStopScanNetworkDeviceEvent>(b0Var) { // from class: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$33
            {
                this.__eventId = -1380313906;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ExDeviceStopScanNetworkDeviceEvent exDeviceStopScanNetworkDeviceEvent = (ExDeviceStopScanNetworkDeviceEvent) iEvent;
                o0 o0Var = this.f93281d;
                o0Var.getClass();
                z0 z0Var = o0Var.S;
                if (!z0Var.f93575d) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceSendDataToNetworkDevice", "stopScanNetworkDevice...", null);
                    Java2CExDevice.stopScanWCLanDeviceV2();
                    z0Var.f93575d = true;
                }
                k kVar = z0Var.G;
                if (kVar != null) {
                    kVar.f93408j = true;
                    kVar.f93405g.clear();
                }
                rg0.j1.e().j(new y0(z0Var));
                rg0.j1.n().f345592b.s(1717, z0Var);
                rg0.j1.n().f345592b.s(6844, z0Var);
                c2.a().d(14, z0Var.C);
                c2.a().d(12, z0Var.D);
                c2.a().d(13, z0Var.E);
                c2.a().d(15, z0Var.F);
                exDeviceStopScanNetworkDeviceEvent.f51530g.f214077a = true;
                return true;
            }
        };
        this.I = new IListener<ExDeviceCheckNetworkDeviceUploadCdnEvent>(b0Var) { // from class: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$34
            {
                this.__eventId = 168329187;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                boolean z16;
                ExDeviceCheckNetworkDeviceUploadCdnEvent exDeviceCheckNetworkDeviceUploadCdnEvent = (ExDeviceCheckNetworkDeviceUploadCdnEvent) iEvent;
                o0 o0Var = this.f93282d;
                o0Var.getClass();
                k5 k5Var = exDeviceCheckNetworkDeviceUploadCdnEvent.f51470h;
                z0 z0Var = o0Var.S;
                j5 j5Var = exDeviceCheckNetworkDeviceUploadCdnEvent.f51469g;
                long j16 = j5Var.f213259a;
                if (j5Var.f213260b) {
                    k kVar = z0Var.G;
                    z16 = kVar != null && kVar.f93399a == j16 && kVar.f93407i;
                } else {
                    z16 = z0Var.f93578g;
                }
                k5Var.f213384a = z16;
                return true;
            }
        };
        this.f93466J = new IListener<ExDeviceSettingShowEvent>(b0Var) { // from class: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$35
            {
                this.__eventId = 343760486;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ExDeviceSettingShowEvent exDeviceSettingShowEvent = (ExDeviceSettingShowEvent) iEvent;
                this.f93283d.getClass();
                List listR1 = l3.ya().r1();
                rg0.j1.i();
                int iR = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_EXDEVICE_BIND_IOT_DEVICE_COUNT_INT_SYNC, 0);
                if (!((com.tencent.mm.plugin.backup.roambackup.o1) ((tt.x) bv4.n0.c(tt.x.class))).ya()) {
                    rg0.j1.i();
                    int iR2 = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_EXDEVICE_BIND_STORAGE_DEVICE_COUNT_INT_SYNC, 0);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "userIotDeviceCount=%s, storageDeviceCount=%s", Integer.valueOf(iR), Integer.valueOf(iR2));
                    iR = Math.max(0, iR - iR2);
                }
                boolean z16 = iR > 0;
                if (!listR1.isEmpty() || z16) {
                    exDeviceSettingShowEvent.f51516g.f212686a = true;
                } else {
                    exDeviceSettingShowEvent.f51516g.f212686a = (((com.tencent.mm.plugin.backup.roambackup.o1) ((tt.x) bv4.n0.c(tt.x.class))).ya() ? ((ArrayList) kh1.v.f289500a.a()).size() : 0) > 0;
                }
                return true;
            }
        };
        this.K = new IListener<ExDeviceCancelNetworkDeviceTaskEvent>(b0Var) { // from class: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$36
            {
                this.__eventId = 1915961636;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ExDeviceCancelNetworkDeviceTaskEvent exDeviceCancelNetworkDeviceTaskEvent = (ExDeviceCancelNetworkDeviceTaskEvent) iEvent;
                o0 o0Var = this.f93284d;
                o0Var.getClass();
                String str = exDeviceCancelNetworkDeviceTaskEvent.f51462g.f212465a;
                z0 z0Var = o0Var.S;
                z0Var.f93586r.remove(str);
                HashMap map = z0Var.A;
                if (map.get(str) != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceSendDataToNetworkDevice", "cancelWCLanDeviceTask cmdId: " + map.get(str), null);
                    Java2CExDevice.cancelWCLanDeviceTaskV2(((Integer) map.get(str)).intValue());
                }
                exDeviceCancelNetworkDeviceTaskEvent.f51463h.getClass();
                return true;
            }
        };
        this.L = new IListener<ExDeviceOpenLanDeviceLibEvent>(b0Var) { // from class: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$37
            {
                this.__eventId = -948960575;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ExDeviceOpenLanDeviceLibEvent exDeviceOpenLanDeviceLibEvent = (ExDeviceOpenLanDeviceLibEvent) iEvent;
                o0 o0Var = this.f93285d;
                o0Var.getClass();
                if (o0Var.R == null) {
                    o0Var.R = new j1();
                }
                j1 j1Var = o0Var.R;
                boolean z16 = exDeviceOpenLanDeviceLibEvent.f51503g.f213980a;
                j1Var.getClass();
                if (z16) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceWCLanSDKUtil", "initWCLanDeviceLib...", null);
                    Java2CExDevice.initWCLanDeviceLibV2();
                    c2.a().c(14, j1Var.f93387d);
                    c2.a().c(10, j1Var.f93384a);
                    c2.a().c(13, j1Var.f93385b);
                    c2.a().c(16, j1Var.f93386c);
                    return true;
                }
                rg0.j1.e().j(new i1(j1Var));
                BroadcastReceiver broadcastReceiver = j1Var.f93392i;
                if (broadcastReceiver != null) {
                    j1Var.f93391h.unregisterReceiver(broadcastReceiver);
                    j1Var.f93392i = null;
                }
                c2.a().d(14, j1Var.f93387d);
                c2.a().d(10, j1Var.f93384a);
                c2.a().d(13, j1Var.f93385b);
                c2.a().d(16, j1Var.f93386c);
                return true;
            }
        };
        this.M = new IListener<ExDeviceStartScanLanDeviceEvent>(b0Var) { // from class: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$38
            {
                this.__eventId = -356307183;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                o0 o0Var = this.f93286d;
                o0Var.getClass();
                j1 j1Var = o0Var.R;
                boolean z16 = ((ExDeviceStartScanLanDeviceEvent) iEvent).f51529g.f213981a;
                j1Var.getClass();
                if (z16) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceWCLanSDKUtil", "startScanWCLanDevice...", null);
                    Java2CExDevice.startScanWCLanDeviceV2(new byte[0], 1000);
                    return true;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceWCLanSDKUtil", "stopScanWCLanDevice...", null);
                Java2CExDevice.stopScanWCLanDeviceV2();
                return true;
            }
        };
        this.N = new IListener<ExDeviceConnectLanDeviceEvent>(b0Var) { // from class: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$39
            {
                this.__eventId = 572502140;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws JSONException {
                ExDeviceConnectLanDeviceEvent exDeviceConnectLanDeviceEvent = (ExDeviceConnectLanDeviceEvent) iEvent;
                o0 o0Var = this.f93287d;
                o0Var.getClass();
                n5 n5Var = exDeviceConnectLanDeviceEvent.f51473g;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "ExDeviceConnectLanDeviceEvent: brandName=%s, deviceId=%s, type=%b", n5Var.f213648b, n5Var.f213647a, Boolean.valueOf(n5Var.f213649c));
                n5 n5Var2 = exDeviceConnectLanDeviceEvent.f51473g;
                boolean zAa = ((xt.o) ((yt.u2) bv4.n0.c(yt.u2.class))).aa(n5Var2.f213648b);
                boolean z16 = false;
                o5 o5Var = exDeviceConnectLanDeviceEvent.f51474h;
                if (zAa) {
                    zv1.b bVarD1 = l3.ya().d1(n5Var2.f213647a);
                    if (bVarD1 == null) {
                        o5Var.f213742a = false;
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceEventManager", "hdInfo null, %s", n5Var2.f213647a);
                    } else if (bVarD1.field_brandName.equals(n5Var2.f213648b)) {
                        j1 j1Var = o0Var.R;
                        String str = n5Var2.f213647a;
                        boolean z17 = n5Var2.f213649c;
                        if (str != null) {
                            HashMap map = j1Var.f93388e;
                            if (map.containsKey(str)) {
                                byte[] bArr = (byte[]) map.get(str);
                                j1Var.f93395l = true;
                                if (z17) {
                                    try {
                                        String string = new JSONObject(new String(bArr)).getString("deviceType");
                                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceWCLanSDKUtil", "connectWCLanDevice deviceId: ".concat(str), null);
                                        if (Java2CExDevice.connectWCLanDeviceV2(bArr, false) != 0) {
                                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceWCLanSDKUtil", "connectWCLanDevice error!", null);
                                        } else {
                                            ExDeviceLanDeviceConnectStateEvent exDeviceLanDeviceConnectStateEvent = new ExDeviceLanDeviceConnectStateEvent();
                                            h6 h6Var = exDeviceLanDeviceConnectStateEvent.f51493g;
                                            h6Var.f212996a = str;
                                            h6Var.f212997b = 1;
                                            h6Var.f212998c = string;
                                            exDeviceLanDeviceConnectStateEvent.e();
                                        }
                                    } catch (Exception e16) {
                                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.exdevice.ExdeviceWCLanSDKUtil", e16, "", new Object[0]);
                                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceWCLanSDKUtil", "JSON decode failed in connectWCLanDevice!", null);
                                    }
                                } else {
                                    j1Var.a(false, str);
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceWCLanSDKUtil", "disconnectWCLanDevice...", null);
                                    Java2CExDevice.disconnectWCLanDeviceV2(bArr);
                                }
                                z16 = true;
                            }
                            o5Var.f213742a = z16;
                        } else {
                            j1Var.getClass();
                        }
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceWCLanSDKUtil", "mDevClassInfo is null in connectWCLanDevice", null);
                        o5Var.f213742a = z16;
                    } else {
                        o5Var.f213742a = false;
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceEventManager", "brand name not match. %s != %s", bVarD1.field_brandName, n5Var2.f213648b);
                    }
                } else {
                    o5Var.f213742a = false;
                }
                return z16;
            }
        };
        this.O = new IListener<ExDeviceSendDataToLanDeviceEvent>(b0Var) { // from class: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$40
            {
                this.__eventId = 1842678161;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0073  */
            /* JADX WARN: Removed duplicated region for block: B:20:0x008a  */
            /* JADX WARN: Removed duplicated region for block: B:31:0x00df  */
            @Override // com.tencent.mm.sdk.event.IListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public boolean callback(com.tencent.mm.sdk.event.IEvent r9) throws org.json.JSONException {
                /*
                    r8 = this;
                    com.tencent.mm.autogen.events.ExDeviceSendDataToLanDeviceEvent r9 = (com.tencent.mm.autogen.events.ExDeviceSendDataToLanDeviceEvent) r9
                    com.tencent.mm.plugin.exdevice.model.o0 r0 = r8.f93289d
                    r0.getClass()
                    dl.x6 r1 = r9.f51509g
                    java.lang.String r2 = r1.f214555a
                    java.lang.String r1 = r1.f214556b
                    java.lang.Object[] r1 = new java.lang.Object[]{r2, r1}
                    java.lang.String r2 = "MicroMsg.exdevice.ExdeviceEventManager"
                    java.lang.String r3 = "ExDeviceSendDataToLanDeviceEvent: brandName=%s, deviceId=%s"
                    com.tencent.mm.sdk.platformtools.m2.j(r2, r3, r1)
                    dl.x6 r1 = r9.f51509g
                    java.lang.String r3 = r1.f214555a
                    java.lang.Class<yt.u2> r4 = yt.u2.class
                    bv4.m r4 = bv4.n0.c(r4)
                    yt.u2 r4 = (yt.u2) r4
                    xt.o r4 = (xt.o) r4
                    boolean r3 = r4.aa(r3)
                    r4 = 0
                    dl.y6 r9 = r9.f51510h
                    if (r3 == 0) goto Le8
                    java.lang.String r3 = r1.f214557c
                    boolean r3 = com.tencent.mm.sdk.platformtools.x8.K0(r3)
                    if (r3 == 0) goto L39
                    goto Le8
                L39:
                    zv1.c r3 = com.tencent.mm.plugin.exdevice.model.l3.ya()
                    java.lang.String r5 = r1.f214556b
                    zv1.b r3 = r3.d1(r5)
                    r5 = 0
                    if (r3 != 0) goto L4f
                    java.lang.String r0 = "hdInfo error"
                    com.tencent.mm.sdk.platformtools.m2.e(r2, r0, r5)
                    r9.f214627a = r4
                    goto Lea
                L4f:
                    com.tencent.mm.plugin.exdevice.model.j1 r0 = r0.R
                    java.lang.String r2 = r1.f214556b
                    java.lang.String r1 = r1.f214557c
                    if (r2 == 0) goto L6a
                    java.util.HashMap r3 = r0.f93389f
                    boolean r6 = r3.containsKey(r2)
                    if (r6 == 0) goto L6d
                    java.lang.Object r3 = r3.get(r2)
                    java.lang.Boolean r3 = (java.lang.Boolean) r3
                    boolean r3 = r3.booleanValue()
                    goto L6e
                L6a:
                    r0.getClass()
                L6d:
                    r3 = r4
                L6e:
                    r6 = 1
                    java.lang.String r7 = "MicroMsg.exdevice.ExdeviceWCLanSDKUtil"
                    if (r3 != 0) goto L8a
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r1 = "deviceId "
                    r0.<init>(r1)
                    r0.append(r2)
                    java.lang.String r1 = " not connected!"
                    r0.append(r1)
                    java.lang.String r0 = r0.toString()
                    com.tencent.mm.sdk.platformtools.m2.e(r7, r0, r5)
                    goto Le4
                L8a:
                    if (r2 == 0) goto Ldf
                    java.util.HashMap r0 = r0.f93388e
                    boolean r3 = r0.containsKey(r2)
                    if (r3 == 0) goto Ldf
                    java.lang.Object r0 = r0.get(r2)
                    byte[] r0 = (byte[]) r0
                    org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> Ld1
                    r2.<init>()     // Catch: java.lang.Exception -> Ld1
                    java.lang.String r3 = "data"
                    r2.put(r3, r1)     // Catch: java.lang.Exception -> Ld1
                    org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> Ld1
                    r1.<init>()     // Catch: java.lang.Exception -> Ld1
                    java.lang.String r3 = "wxmsg_jsapi"
                    r1.put(r3, r2)     // Catch: java.lang.Exception -> Ld1
                    org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> Ld1
                    r2.<init>()     // Catch: java.lang.Exception -> Ld1
                    java.lang.String r3 = "services"
                    r2.put(r3, r1)     // Catch: java.lang.Exception -> Ld1
                    java.lang.String r1 = r2.toString()
                    byte[] r1 = r1.getBytes()
                    int r0 = com.tencent.mm.plugin.exdevice.jni.Java2CExDevice.useWCLanDeviceServiceV2(r0, r1)
                    if (r0 == 0) goto Lca
                    r4 = r6
                    goto Le4
                Lca:
                    java.lang.String r0 = "useWCLanDeviceService error!"
                    com.tencent.mm.sdk.platformtools.m2.e(r7, r0, r5)
                    goto Le4
                Ld1:
                    r0 = move-exception
                    java.lang.String r1 = ""
                    java.lang.Object[] r2 = new java.lang.Object[r4]
                    com.tencent.mm.sdk.platformtools.m2.n(r7, r0, r1, r2)
                    java.lang.String r0 = "JSON encode failed in useWCLanDeviceService"
                    com.tencent.mm.sdk.platformtools.m2.e(r7, r0, r5)
                    goto Le4
                Ldf:
                    java.lang.String r0 = "mDevClassInfo is null in useWCLanDeviceService"
                    com.tencent.mm.sdk.platformtools.m2.e(r7, r0, r5)
                Le4:
                    r9.f214627a = r4
                    r4 = r6
                    goto Lea
                Le8:
                    r9.f214627a = r4
                Lea:
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$40.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        this.P = new IListener<ExDeviceGetLanDeviceInfosEvent>(b0Var) { // from class: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$41
            {
                this.__eventId = 289348103;
            }

            /* JADX WARN: Removed duplicated region for block: B:26:0x0099 A[Catch: Exception -> 0x00a8, TRY_ENTER, TryCatch #0 {Exception -> 0x00a8, blocks: (B:6:0x0046, B:7:0x004a, B:9:0x0050, B:12:0x005d, B:15:0x0063, B:17:0x006b, B:19:0x007d, B:21:0x0085, B:26:0x0099, B:28:0x00a4, B:27:0x009f, B:22:0x0090), top: B:34:0x0046 }] */
            /* JADX WARN: Removed duplicated region for block: B:27:0x009f A[Catch: Exception -> 0x00a8, TryCatch #0 {Exception -> 0x00a8, blocks: (B:6:0x0046, B:7:0x004a, B:9:0x0050, B:12:0x005d, B:15:0x0063, B:17:0x006b, B:19:0x007d, B:21:0x0085, B:26:0x0099, B:28:0x00a4, B:27:0x009f, B:22:0x0090), top: B:34:0x0046 }] */
            @Override // com.tencent.mm.sdk.event.IListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public boolean callback(com.tencent.mm.sdk.event.IEvent r12) throws org.json.JSONException {
                /*
                    r11 = this;
                    com.tencent.mm.autogen.events.ExDeviceGetLanDeviceInfosEvent r12 = (com.tencent.mm.autogen.events.ExDeviceGetLanDeviceInfosEvent) r12
                    com.tencent.mm.plugin.exdevice.model.o0 r0 = r11.f93290d
                    r0.getClass()
                    dl.x5 r1 = r12.f51483g
                    java.lang.String r2 = r1.f214554b
                    android.content.Context r1 = r1.f214553a
                    java.lang.Object[] r1 = new java.lang.Object[]{r2, r1}
                    java.lang.String r2 = "MicroMsg.exdevice.ExdeviceEventManager"
                    java.lang.String r3 = "ExDeviceGetLanDeviceInfosEvent: brandName=%s, context=%s"
                    com.tencent.mm.sdk.platformtools.m2.j(r2, r3, r1)
                    dl.x5 r1 = r12.f51483g
                    java.lang.String r3 = r1.f214554b
                    java.lang.Class<yt.u2> r4 = yt.u2.class
                    bv4.m r4 = bv4.n0.c(r4)
                    yt.u2 r4 = (yt.u2) r4
                    xt.o r4 = (xt.o) r4
                    boolean r3 = r4.aa(r3)
                    r4 = 0
                    r5 = 1
                    dl.y5 r12 = r12.f51484h
                    if (r3 != 0) goto L37
                    r0 = 0
                    r12.f214626b = r0
                    r12.f214625a = r4
                    goto Lc7
                L37:
                    zv1.c r3 = com.tencent.mm.plugin.exdevice.model.l3.ya()
                    java.lang.String r1 = r1.f214554b
                    java.util.LinkedList r1 = r3.R0(r1)
                    org.json.JSONArray r3 = new org.json.JSONArray
                    r3.<init>()
                    java.util.Iterator r6 = r1.iterator()     // Catch: java.lang.Exception -> La8
                L4a:
                    boolean r7 = r6.hasNext()     // Catch: java.lang.Exception -> La8
                    if (r7 == 0) goto Lb6
                    java.lang.Object r7 = r6.next()     // Catch: java.lang.Exception -> La8
                    zv1.b r7 = (zv1.b) r7     // Catch: java.lang.Exception -> La8
                    boolean r8 = r1.isEmpty()     // Catch: java.lang.Exception -> La8
                    if (r8 == 0) goto L5d
                    goto L4a
                L5d:
                    java.lang.String r8 = r7.field_connProto     // Catch: java.lang.Exception -> La8
                    if (r8 != 0) goto L63
                    java.lang.String r8 = ""
                L63:
                    java.lang.String r9 = "4"
                    boolean r8 = r8.contains(r9)     // Catch: java.lang.Exception -> La8
                    if (r8 == 0) goto L4a
                    org.json.JSONObject r8 = new org.json.JSONObject     // Catch: java.lang.Exception -> La8
                    r8.<init>()     // Catch: java.lang.Exception -> La8
                    java.lang.String r9 = "deviceId"
                    java.lang.String r10 = r7.field_deviceID     // Catch: java.lang.Exception -> La8
                    r8.put(r9, r10)     // Catch: java.lang.Exception -> La8
                    com.tencent.mm.plugin.exdevice.model.j1 r9 = r0.R     // Catch: java.lang.Exception -> La8
                    java.lang.String r7 = r7.field_deviceID     // Catch: java.lang.Exception -> La8
                    if (r7 == 0) goto L90
                    java.util.HashMap r9 = r9.f93389f     // Catch: java.lang.Exception -> La8
                    boolean r10 = r9.containsKey(r7)     // Catch: java.lang.Exception -> La8
                    if (r10 == 0) goto L93
                    java.lang.Object r7 = r9.get(r7)     // Catch: java.lang.Exception -> La8
                    java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Exception -> La8
                    boolean r7 = r7.booleanValue()     // Catch: java.lang.Exception -> La8
                    goto L94
                L90:
                    r9.getClass()     // Catch: java.lang.Exception -> La8
                L93:
                    r7 = r4
                L94:
                    java.lang.String r9 = "state"
                    if (r7 == 0) goto L9f
                    java.lang.String r7 = "connected"
                    r8.put(r9, r7)     // Catch: java.lang.Exception -> La8
                    goto La4
                L9f:
                    java.lang.String r7 = "disconnected"
                    r8.put(r9, r7)     // Catch: java.lang.Exception -> La8
                La4:
                    r3.put(r8)     // Catch: java.lang.Exception -> La8
                    goto L4a
                La8:
                    r0 = move-exception
                    java.lang.String r0 = r0.getMessage()
                    java.lang.Object[] r0 = new java.lang.Object[]{r0}
                    java.lang.String r1 = "Ex in handleGetDeviceInfosEvent, %s"
                    com.tencent.mm.sdk.platformtools.m2.e(r2, r1, r0)
                Lb6:
                    r12.f214626b = r3
                    r12.f214625a = r5
                    java.lang.String r12 = r3.toString()
                    java.lang.Object[] r12 = new java.lang.Object[]{r12}
                    java.lang.String r0 = "GetDeviceInfos: %s"
                    com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r12)
                Lc7:
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$41.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        this.Q = new IListener<VoipCallingStatusEvent>(b0Var) { // from class: com.tencent.mm.plugin.exdevice.model.ExdeviceEventManager$42
            {
                this.__eventId = 1965200980;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                String strL2;
                String str;
                int i16;
                VoipCallingStatusEvent voipCallingStatusEvent = (VoipCallingStatusEvent) iEvent;
                this.f93291d.getClass();
                StringBuilder sb6 = new StringBuilder("handleVoipCallingStatusEvent isOutCall: ");
                sb6.append(voipCallingStatusEvent.f52283g.f214194a);
                sb6.append(" isVideoCall: ");
                u00 u00Var = voipCallingStatusEvent.f52283g;
                sb6.append(u00Var.f214196c);
                sb6.append(" status: ");
                sb6.append(u00Var.f214197d);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", sb6.toString(), null);
                boolean z16 = u00Var.f214194a;
                String str2 = u00Var.f214195b;
                strL2 = "";
                if (u00Var.f214197d != 7 || str2 == null || str2.isEmpty()) {
                    str = "";
                } else {
                    com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str2, true);
                    strL2 = d3VarN != null ? d3VarN.l2() : "";
                    ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
                    String str3 = strL2;
                    strL2 = com.tencent.mm.vfs.w6.i(com.tencent.mm.modelavatar.b1.da().g(str2, false), false);
                    str = str3;
                }
                mm3.e eVar = (mm3.e) bv4.n0.c(mm3.e.class);
                int i17 = u00Var.f214197d;
                boolean z17 = u00Var.f214196c;
                sm3.l lVar = (sm3.l) eVar;
                lVar.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Rtos.RtosServiceImpl", "handleRtosVoIPEvent status " + i17 + ", isVideo " + z17 + ", isOutCall: " + z16, null);
                if (!x8.K0(lVar.f357508f) && !x8.K0(lVar.f357507e) && ((i16 = lVar.f357509g.f338139d) == 1 || i16 == 10)) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("voip_status", i17);
                    bundle.putBoolean("voip_is_video", z17);
                    bundle.putString("voip_talkername", str2);
                    bundle.putString("voip_nickname", str);
                    bundle.putString("voip_avatar", strL2);
                    bundle.putBoolean("voip_is_outcall", z16);
                    com.tencent.mm.ipcinvoker.d0.f(z9.f182653e, bundle, om3.u.class);
                }
                return false;
            }
        };
        this.T = false;
        this.f93467a = new LinkedList();
        this.f93468b = new HashMap();
        this.U = new q3("wifi_device_heart_beat");
    }

    public static boolean a(o0 o0Var, boolean z16, boolean z17) {
        o0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "------handleGetBoundDeviceEvent------ check if need to get bound device after auth", null);
        if (z17) {
            a2 a2Var = a2.INSTANCE;
            if (!a2Var.d(z16)) {
                return true;
            }
            a2Var.h();
            return true;
        }
        a2 a2Var2 = a2.INSTANCE;
        if (!a2Var2.c(z16)) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "do get bound device", null);
        a2Var2.e(null, null);
        return true;
    }

    public static void n(String str, String str2, int i16, String str3) {
        OpFromExDeviceEvent opFromExDeviceEvent = new OpFromExDeviceEvent();
        kn knVar = opFromExDeviceEvent.f51937g;
        knVar.f213426a = 2;
        knVar.f213428c = str;
        knVar.f213429d = i16;
        knVar.getClass();
        knVar.f213427b = str3;
        opFromExDeviceEvent.b(Looper.getMainLooper());
    }

    public final boolean b() {
        LinkedList linkedListO0 = l3.ya().O0();
        if (linkedListO0.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "get harddevice info is null or empty", null);
            return false;
        }
        l3.fa().e(2);
        Iterator it = linkedListO0.iterator();
        while (it.hasNext()) {
            zv1.b bVar = (zv1.b) it.next();
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(bVar.field_brandName, true);
            if (d3VarN == null || !d3VarN.u2()) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceEventManager", "%s is not my contact now, may be has been deleted", bVar.field_brandName);
            } else {
                int i16 = bVar.field_connStrategy;
                if ((i16 & 4) == 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "Connect Strategy is %d, no need to sync in main ui", Integer.valueOf(i16));
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "now try to connect %s", bVar.field_brandName);
                    l3.fa().a(bVar.field_brandName, bVar.field_mac, 0, true);
                }
            }
        }
        return true;
    }

    public final int c(zv1.b bVar) {
        String str = bVar.field_connProto;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        if (str.contains("1")) {
            return 1;
        }
        String str2 = bVar.field_connProto;
        return (str2 != null ? str2 : "").contains("3") ? 0 : -1;
    }

    public boolean d(String str) {
        boolean zFe = false;
        if (!j()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceEventManager", "isBTOpenAndBLESupported return false", null);
            return false;
        }
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceEventManager", "mac is null or nil", null);
            return false;
        }
        d1 d1VarMa = l3.ma();
        long jH = ew1.i.h(str);
        i0 i0Var = new i0(this);
        yv1.v vVarE = d1VarMa.f93328e.e(jH);
        if (vVarE != null && 2 == vVarE.f439990e) {
            i0Var.a(jH, 2, 2, 0, vVarE.f439992g);
            return true;
        }
        d0 d0VarFa = l3.fa();
        b1 b1Var = new b1(d1VarMa, i0Var);
        yv1.r rVar = d0VarFa.f93320a;
        if (rVar == null || !rVar.f439964e) {
            if (d0VarFa.f93320a == null) {
                d0VarFa.f93320a = new yv1.r();
            }
            yv1.r rVar2 = d0VarFa.f93320a;
            rVar2.f439963d = new r(d0VarFa, 0, jH, b1Var);
            rVar2.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceConnectManager", "try start connect", null);
        yv1.n0 n0Var = yv1.h1.c().f93461a;
        if (n0Var != null) {
            try {
                zFe = ((yv1.k1) n0Var).f439925a.Fe(jH, 0, b1Var);
            } catch (RemoteException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.exdevice.RDeviceTaskDispatcher", e16, "", new Object[0]);
            }
            if (zFe) {
                return true;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceConnectManager", "connect failed!!!", null);
        return true;
    }

    public boolean e(String str) {
        boolean zDf = false;
        if (!j()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceEventManager", "isBTOpenAndBLESupported return false", null);
            return false;
        }
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceEventManager", "mac is null or nil", null);
            return false;
        }
        d1 d1VarMa = l3.ma();
        long jH = ew1.i.h(str);
        d1VarMa.getClass();
        if (l3.fa().f93320a == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceConnectManager", "exdevice process is dead, just leave", null);
            return true;
        }
        if (yv1.h1.c().f93461a == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceConnectManager", "dispatcher is null.", null);
            return true;
        }
        yv1.k1 k1Var = (yv1.k1) yv1.h1.c().f93461a;
        k1Var.getClass();
        try {
            zDf = k1Var.f439925a.df(jH);
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.exdevice.RDeviceTaskDispatcher", e16, "", new Object[0]);
        }
        if (zDf) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceConnectManager", "simpleBluetoothDisconnect failed!!!", null);
        return true;
    }

    public boolean f() {
        boolean zPe = false;
        if (!j()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceEventManager", "isBTOpenAndBLESupported return false", null);
            return false;
        }
        if (!ej1.a.a()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceEventManager", "checkConnectPermission failed", null);
        }
        d1 d1VarMa = l3.ma();
        if (!d1VarMa.f93327d) {
            d0 d0VarFa = l3.fa();
            yv1.f0 f0Var = d1VarMa.f93329f;
            yv1.r rVar = d0VarFa.f93320a;
            if (rVar == null || !rVar.f439964e) {
                if (d0VarFa.f93320a == null) {
                    d0VarFa.f93320a = new yv1.r();
                }
                yv1.r rVar2 = d0VarFa.f93320a;
                rVar2.f439963d = new q(d0VarFa, 0, f0Var);
                rVar2.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
            } else if (yv1.h1.c().f93461a == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceConnectManager", "dispatcher is null.", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceConnectManager", "try start scan", null);
                yv1.k1 k1Var = (yv1.k1) yv1.h1.c().f93461a;
                k1Var.getClass();
                try {
                    zPe = k1Var.f439925a.pe(0, f0Var);
                } catch (RemoteException e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.exdevice.RDeviceTaskDispatcher", e16, "", new Object[0]);
                }
                if (!zPe) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceConnectManager", "scan failed!!!", null);
                }
            }
            d1VarMa.f93327d = true;
        }
        return true;
    }

    public boolean g(String str, byte[] bArr) {
        boolean zC9 = false;
        if (x8.K0(str) || x8.M0(bArr)) {
            Object[] objArr = new Object[2];
            objArr[0] = x8.K0(str) ? "null" : TPDownloadProxyEnum.USER_MAC;
            objArr[1] = Integer.valueOf(x8.M0(bArr) ? 0 : bArr.length);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceEventManager", "input error. mac = %s, dataLen = %d", objArr);
            return false;
        }
        Object[] objArr2 = new Object[2];
        objArr2[0] = x8.K0(str) ? "null" : str;
        objArr2[1] = Integer.valueOf(x8.M0(bArr) ? 0 : bArr.length);
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceEventManager", "handleExDeviceSimpleBTSendDataToDevice. mac = %s, dataLen = %d", objArr2);
        long jH = ew1.i.h(str);
        yv1.v vVarE = l3.ma().f93328e.e(jH);
        if (vVarE == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceEventManager", "can not find the hardevice connect state", null);
            return false;
        }
        if (vVarE.f439990e != 2) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceEventManager", "device is not connected.", null);
            return false;
        }
        d1 d1VarMa = l3.ma();
        j0 j0Var = new j0(this);
        d1VarMa.getClass();
        if (bArr == null || bArr.length <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("com.tencent.mm.plugin.exdevice.model.d1", "no data for transmit", null);
        } else if (yv1.h1.c().f93461a == null) {
            com.tencent.mm.sdk.platformtools.m2.e("com.tencent.mm.plugin.exdevice.model.d1", "can not send data", null);
        } else {
            yv1.k1 k1Var = (yv1.k1) yv1.h1.c().f93461a;
            k1Var.getClass();
            try {
                zC9 = k1Var.f439925a.c9(jH, bArr, j0Var);
            } catch (RemoteException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.exdevice.RDeviceTaskDispatcher", e16, "", new Object[0]);
            }
            if (!zC9) {
                com.tencent.mm.sdk.platformtools.m2.e("com.tencent.mm.plugin.exdevice.model.d1", "simpleBluetoothSendData error", null);
            }
        }
        return zC9;
    }

    public boolean h(String str, String str2, byte[] bArr) throws Throwable {
        if (x8.K0(str) || x8.K0(str2) || x8.M0(bArr)) {
            Object[] objArr = new Object[3];
            if (x8.K0(str)) {
                str = "null";
            }
            objArr[0] = str;
            if (x8.K0(str2)) {
                str2 = "null";
            }
            objArr[1] = str2;
            objArr[2] = Integer.valueOf(x8.M0(bArr) ? 0 : bArr.length);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceEventManager", "input error. mac = %s, brandName = %s, dataLen = %d", objArr);
            return false;
        }
        x8.K0(str);
        x8.K0(str2);
        if (!x8.M0(bArr)) {
            int length = bArr.length;
        }
        zv1.b bVarE1 = l3.ya().e1(ew1.i.h(str));
        if (bVarE1 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceEventManager", "device(mac=%s) not found in brand(brandName=%s)", str, str2);
            return false;
        }
        bj1.a aVarB = bj1.a.b(bArr);
        if (1 != aVarB.f16425d) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceEventManager", "not step profile type %d != %d", 1L, Long.valueOf(aVarB.f16425d));
            return false;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        ((l14.w) ((m14.e) bv4.n0.c(m14.e.class))).aa(bVarE1.field_deviceID, bVarE1.field_deviceType, (int) (calendar.getTimeInMillis() / 1000), (int) (System.currentTimeMillis() / 1000), ((bj1.i) aVarB).f16456g, "", 1);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x02a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean i(int r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 865
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.exdevice.model.o0.i(int, java.lang.String):boolean");
    }

    public final boolean j() {
        if (!ej1.a.d(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceEventManager", "now sdk version not support ble device : %d", Integer.valueOf(Build.VERSION.SDK_INT));
            return false;
        }
        if (ej1.a.e()) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceEventManager", "Bluetooth is not open, Just leave", null);
        return false;
    }

    public final boolean k(String str, List list) throws JSONException {
        String host = Uri.parse(str).getHost();
        JSONArray jSONArray = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "is url...", null);
        Iterator it = list.iterator();
        boolean z16 = false;
        while (it.hasNext()) {
            zv1.b bVar = (zv1.b) it.next();
            String str2 = bVar.H;
            String str3 = bVar.I;
            if (str3 != null && str3.length() > 0 && str2 != null && str2.contains("wxmsg_url")) {
                try {
                    jSONArray = new JSONObject(str3).getJSONArray("wxmsg_url");
                } catch (JSONException e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.exdevice.ExdeviceEventManager", e16, "", new Object[0]);
                }
                int length = jSONArray.length();
                int i16 = 0;
                while (true) {
                    if (i16 >= length) {
                        break;
                    }
                    try {
                    } catch (JSONException e17) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.exdevice.ExdeviceEventManager", e17, "", new Object[0]);
                    }
                    if (jSONArray.getString(i16).equals(host)) {
                        z16 = true;
                        break;
                    }
                    i16++;
                }
                if (z16) {
                    break;
                }
            }
        }
        return z16;
    }

    public final boolean l(List list, int i16) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            LinkedList linkedListI = ew1.i.i(((zv1.f) it.next()).field_supportMsgTypeList);
            if (linkedListI != null) {
                Iterator it5 = linkedListI.iterator();
                while (it5.hasNext()) {
                    if (((Integer) it5.next()).intValue() == i16) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public void m(String str, int i16) {
        OpFromExDeviceEvent opFromExDeviceEvent = new OpFromExDeviceEvent();
        kn knVar = opFromExDeviceEvent.f51937g;
        knVar.f213426a = 1;
        knVar.f213428c = str;
        knVar.f213430e = i16;
        opFromExDeviceEvent.b(Looper.getMainLooper());
    }

    public void o(String str, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "notifyOnDeviceBindStateChange. deviceId=%s, isBound=%s", str, Boolean.valueOf(z16));
        ExDeviceOnDeviceBindStateChangeEvent exDeviceOnDeviceBindStateChangeEvent = new ExDeviceOnDeviceBindStateChangeEvent();
        n6 n6Var = exDeviceOnDeviceBindStateChangeEvent.f51499g;
        n6Var.f213650a = str;
        n6Var.f213651b = z16;
        exDeviceOnDeviceBindStateChangeEvent.b(Looper.getMainLooper());
    }

    public void p(String str, String str2, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "notifyOnRecvDataFromDevice. deviceId=%s, brandName=%s", str, str2);
        ExDeviceOnRecvDataFromDeviceEvent exDeviceOnRecvDataFromDeviceEvent = new ExDeviceOnRecvDataFromDeviceEvent();
        o6 o6Var = exDeviceOnRecvDataFromDeviceEvent.f51500g;
        o6Var.f213744b = str;
        o6Var.f213743a = str2;
        o6Var.f213745c = bArr;
        exDeviceOnRecvDataFromDeviceEvent.b(Looper.getMainLooper());
    }

    public void q(String str, String str2, boolean z16) {
        LinkedList linkedList;
        synchronized (this.f93467a) {
            linkedList = new LinkedList(this.f93467a);
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            ((m0) it.next()).y3(str, str2, z16);
        }
        linkedList.clear();
        Iterator it5 = ((HashMap) this.f93468b).values().iterator();
        while (it5.hasNext()) {
            ((m0) it5.next()).y3(str, str2, z16);
        }
        ExDeviceSimpleBTOnScanResultEvent exDeviceSimpleBTOnScanResultEvent = new ExDeviceSimpleBTOnScanResultEvent();
        exDeviceSimpleBTOnScanResultEvent.f51523g.getClass();
        exDeviceSimpleBTOnScanResultEvent.f51523g.getClass();
        exDeviceSimpleBTOnScanResultEvent.f51523g.getClass();
        exDeviceSimpleBTOnScanResultEvent.b(Looper.getMainLooper());
    }
}
