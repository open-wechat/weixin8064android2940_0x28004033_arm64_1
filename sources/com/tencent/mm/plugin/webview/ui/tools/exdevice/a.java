package com.tencent.mm.plugin.webview.ui.tools.exdevice;

import android.os.Bundle;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.ExDeviceLanDeviceConnectStateEvent;
import com.tencent.mm.autogen.events.ExDeviceLanDeviceRecvDataEvent;
import com.tencent.mm.autogen.events.ExDeviceLanDeviceScanResultEvent;
import com.tencent.mm.autogen.events.ExDeviceLanDeviceStateChangeEvent;
import com.tencent.mm.autogen.events.ExDeviceOnDeviceBindStateChangeEvent;
import com.tencent.mm.plugin.webview.stub.z0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.h6;
import dl.i6;
import dl.j6;
import dl.n6;

/* loaded from: classes10.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final z0 f174095a;

    /* renamed from: b, reason: collision with root package name */
    public final String f174096b;

    /* renamed from: c, reason: collision with root package name */
    public final IListener f174097c;

    /* renamed from: d, reason: collision with root package name */
    public final IListener f174098d;

    /* renamed from: e, reason: collision with root package name */
    public final IListener f174099e;

    /* renamed from: f, reason: collision with root package name */
    public final IListener f174100f;

    /* renamed from: g, reason: collision with root package name */
    public final IListener f174101g;

    public a(int i16, z0 z0Var, String str) {
        this.f174095a = null;
        this.f174096b = "";
        final b0 b0Var = b0.f50648d;
        this.f174097c = new IListener<ExDeviceOnDeviceBindStateChangeEvent>(b0Var) { // from class: com.tencent.mm.plugin.webview.ui.tools.exdevice.WebViewExDeviceLanMgr$WVExDeviceEventListener$1
            {
                this.__eventId = 1424330308;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                return a.a(this.f174090d, (ExDeviceOnDeviceBindStateChangeEvent) iEvent);
            }
        };
        this.f174098d = new IListener<ExDeviceLanDeviceConnectStateEvent>(b0Var) { // from class: com.tencent.mm.plugin.webview.ui.tools.exdevice.WebViewExDeviceLanMgr$WVExDeviceEventListener$2
            {
                this.__eventId = -545145475;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                return a.a(this.f174091d, (ExDeviceLanDeviceConnectStateEvent) iEvent);
            }
        };
        this.f174099e = new IListener<ExDeviceLanDeviceRecvDataEvent>(b0Var) { // from class: com.tencent.mm.plugin.webview.ui.tools.exdevice.WebViewExDeviceLanMgr$WVExDeviceEventListener$3
            {
                this.__eventId = 444149556;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                return a.a(this.f174092d, (ExDeviceLanDeviceRecvDataEvent) iEvent);
            }
        };
        this.f174100f = new IListener<ExDeviceLanDeviceScanResultEvent>(b0Var) { // from class: com.tencent.mm.plugin.webview.ui.tools.exdevice.WebViewExDeviceLanMgr$WVExDeviceEventListener$4
            {
                this.__eventId = 1700482218;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                return a.a(this.f174093d, (ExDeviceLanDeviceScanResultEvent) iEvent);
            }
        };
        this.f174101g = new IListener<ExDeviceLanDeviceStateChangeEvent>(b0Var) { // from class: com.tencent.mm.plugin.webview.ui.tools.exdevice.WebViewExDeviceLanMgr$WVExDeviceEventListener$5
            {
                this.__eventId = -536673841;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                return a.a(this.f174094d, (ExDeviceLanDeviceStateChangeEvent) iEvent);
            }
        };
        this.f174095a = z0Var;
        this.f174096b = str;
    }

    public static boolean a(a aVar, IEvent iEvent) {
        if (iEvent == null) {
            aVar.getClass();
            return false;
        }
        z0 z0Var = aVar.f174095a;
        if (z0Var == null) {
            m2.e("MicroMsg.webview.WebViewExDeviceLanMgr", "callbacker is null", null);
            return false;
        }
        try {
            if (iEvent instanceof ExDeviceOnDeviceBindStateChangeEvent) {
                n6 n6Var = ((ExDeviceOnDeviceBindStateChangeEvent) iEvent).f51499g;
                if (!x8.K0(n6Var.f213650a)) {
                    Bundle bundle = new Bundle();
                    bundle.putString("exdevice_device_id", n6Var.f213650a);
                    bundle.putBoolean("exdevice_is_bound", n6Var.f213651b);
                    z0Var.callback(17, bundle);
                }
            } else if (iEvent instanceof ExDeviceLanDeviceConnectStateEvent) {
                h6 h6Var = ((ExDeviceLanDeviceConnectStateEvent) iEvent).f51493g;
                if (!x8.K0(h6Var.f212996a) && aVar.f174096b.equals(h6Var.f212998c)) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("exdevice_device_id", h6Var.f212996a);
                    bundle2.putInt("exdevice_on_state_change_state", h6Var.f212997b);
                    bundle2.putString("exdevice_device_type", "lan");
                    z0Var.callback(1004, bundle2);
                }
            } else if (iEvent instanceof ExDeviceLanDeviceRecvDataEvent) {
                i6 i6Var = ((ExDeviceLanDeviceRecvDataEvent) iEvent).f51494g;
                if (!x8.K0(i6Var.f213131b) && !x8.K0(i6Var.f213130a) && i6Var.f213132c != null) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putString("exdevice_device_id", i6Var.f213131b);
                    bundle3.putByteArray("exdevice_data", i6Var.f213132c);
                    bundle3.putString("exdevice_brand_name", i6Var.f213130a);
                    bundle3.putString("exdevice_device_type", "lan");
                    z0Var.callback(16, bundle3);
                }
            } else if (iEvent instanceof ExDeviceLanDeviceScanResultEvent) {
                m2.j("MicroMsg.webview.WebViewExDeviceLanMgr", "ExDeviceLanDeviceScanResultEvent", null);
                Bundle bundle4 = new Bundle();
                j6 j6Var = ((ExDeviceLanDeviceScanResultEvent) iEvent).f51495g;
                bundle4.putString("exdevice_device_id", j6Var.f213261a);
                bundle4.putByteArray("exdevice_broadcast_data", j6Var.f213262b);
                bundle4.putBoolean("exdevice_is_complete", false);
                bundle4.putBoolean("exdevice_is_lan_device", true);
                bundle4.putString("exdevice_device_type", "lan");
                z0Var.callback(15, bundle4);
            } else if (iEvent instanceof ExDeviceLanDeviceStateChangeEvent) {
                m2.j("MicroMsg.webview.WebViewExDeviceLanMgr", "ExDeviceLanDeviceStateChangeEvent", null);
                Bundle bundle5 = new Bundle();
                if (((ExDeviceLanDeviceStateChangeEvent) iEvent).f51496g.f213385a) {
                    bundle5.putBoolean("exdevice_lan_state", true);
                } else {
                    bundle5.putBoolean("exdevice_lan_state", false);
                }
                z0Var.callback(47, bundle5);
            }
        } catch (Exception e16) {
            m2.s("MicroMsg.webview.WebViewExDeviceLanMgr", "exception in WVExDeviceEventListener callback, %s", e16.getMessage());
        }
        return true;
    }
}
