package com.tencent.mm.plugin.webview.jsapi.exdevice;

import android.os.Bundle;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.ExDeviceOnBluetoothStateChangeEvent;
import com.tencent.mm.autogen.events.ExDeviceOnDeviceBindStateChangeEvent;
import com.tencent.mm.autogen.events.ExDeviceOnRecvDataFromDeviceEvent;
import com.tencent.mm.autogen.events.ExDeviceOnScanDeviceResultEvent;
import com.tencent.mm.autogen.events.OpFromExDeviceEvent;
import com.tencent.mm.plugin.webview.stub.z0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.kn;
import dl.n6;
import dl.o6;
import dl.p6;

/* loaded from: classes10.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final z0 f172056a;

    /* renamed from: b, reason: collision with root package name */
    public final String f172057b;

    /* renamed from: c, reason: collision with root package name */
    public final IListener f172058c;

    /* renamed from: d, reason: collision with root package name */
    public final IListener f172059d;

    /* renamed from: e, reason: collision with root package name */
    public final IListener f172060e;

    /* renamed from: f, reason: collision with root package name */
    public final IListener f172061f;

    /* renamed from: g, reason: collision with root package name */
    public final IListener f172062g;

    public a(z0 z0Var, String str) {
        this.f172056a = null;
        this.f172057b = "";
        final b0 b0Var = b0.f50648d;
        this.f172058c = new IListener<ExDeviceOnScanDeviceResultEvent>(b0Var) { // from class: com.tencent.mm.plugin.webview.jsapi.exdevice.WebViewExDeviceMgr$WVExDeviceEventListener$1
            {
                this.__eventId = -903193774;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                return a.a(this.f172051d, (ExDeviceOnScanDeviceResultEvent) iEvent);
            }
        };
        this.f172059d = new IListener<ExDeviceOnRecvDataFromDeviceEvent>(b0Var) { // from class: com.tencent.mm.plugin.webview.jsapi.exdevice.WebViewExDeviceMgr$WVExDeviceEventListener$2
            {
                this.__eventId = -1671246574;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                return a.a(this.f172052d, (ExDeviceOnRecvDataFromDeviceEvent) iEvent);
            }
        };
        this.f172060e = new IListener<ExDeviceOnDeviceBindStateChangeEvent>(b0Var) { // from class: com.tencent.mm.plugin.webview.jsapi.exdevice.WebViewExDeviceMgr$WVExDeviceEventListener$3
            {
                this.__eventId = 1424330308;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                return a.a(this.f172053d, (ExDeviceOnDeviceBindStateChangeEvent) iEvent);
            }
        };
        this.f172061f = new IListener<OpFromExDeviceEvent>(b0Var) { // from class: com.tencent.mm.plugin.webview.jsapi.exdevice.WebViewExDeviceMgr$WVExDeviceEventListener$4
            {
                this.__eventId = 1739921302;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                return a.a(this.f172054d, (OpFromExDeviceEvent) iEvent);
            }
        };
        this.f172062g = new IListener<ExDeviceOnBluetoothStateChangeEvent>(b0Var) { // from class: com.tencent.mm.plugin.webview.jsapi.exdevice.WebViewExDeviceMgr$WVExDeviceEventListener$5
            {
                this.__eventId = -1539174833;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                return a.a(this.f172055d, (ExDeviceOnBluetoothStateChangeEvent) iEvent);
            }
        };
        this.f172056a = z0Var;
        this.f172057b = str;
    }

    public static boolean a(a aVar, IEvent iEvent) {
        if (iEvent == null) {
            aVar.getClass();
            return false;
        }
        z0 z0Var = aVar.f172056a;
        if (z0Var == null) {
            m2.e("MicroMsg.webview.WebViewExDeviceMgr", "callbacker is null", null);
            return false;
        }
        try {
            if (iEvent instanceof ExDeviceOnScanDeviceResultEvent) {
                m2.j("MicroMsg.webview.WebViewExDeviceMgr", "ExDeviceOnScanDeviceResultEvent", null);
                Bundle bundle = new Bundle();
                p6 p6Var = ((ExDeviceOnScanDeviceResultEvent) iEvent).f51501g;
                bundle.putString("exdevice_device_id", p6Var.f213816a);
                bundle.putByteArray("exdevice_broadcast_data", p6Var.f213817b);
                bundle.putBoolean("exdevice_is_complete", p6Var.f213818c);
                z0Var.callback(15, bundle);
            } else if (iEvent instanceof ExDeviceOnRecvDataFromDeviceEvent) {
                m2.j("MicroMsg.webview.WebViewExDeviceMgr", "ExDeviceOnRecvDataFromDeviceEvent", null);
                o6 o6Var = ((ExDeviceOnRecvDataFromDeviceEvent) iEvent).f51500g;
                if (!x8.K0(o6Var.f213744b) && !x8.K0(o6Var.f213743a) && o6Var.f213745c != null) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("exdevice_device_id", o6Var.f213744b);
                    bundle2.putByteArray("exdevice_data", o6Var.f213745c);
                    bundle2.putString("exdevice_brand_name", o6Var.f213743a);
                    z0Var.callback(16, bundle2);
                }
            } else if (iEvent instanceof ExDeviceOnDeviceBindStateChangeEvent) {
                n6 n6Var = ((ExDeviceOnDeviceBindStateChangeEvent) iEvent).f51499g;
                if (!x8.K0(n6Var.f213650a)) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putString("exdevice_device_id", n6Var.f213650a);
                    bundle3.putBoolean("exdevice_is_bound", n6Var.f213651b);
                    z0Var.callback(17, bundle3);
                }
            } else if (iEvent instanceof OpFromExDeviceEvent) {
                kn knVar = ((OpFromExDeviceEvent) iEvent).f51937g;
                if (knVar.f213426a == 2 && !x8.K0(knVar.f213428c) && aVar.f172057b.equals(knVar.f213428c)) {
                    Bundle bundle4 = new Bundle();
                    bundle4.putString("exdevice_device_id", knVar.f213427b);
                    bundle4.putInt("exdevice_on_state_change_state", knVar.f213429d);
                    z0Var.callback(1004, bundle4);
                }
            } else if (iEvent instanceof ExDeviceOnBluetoothStateChangeEvent) {
                Bundle bundle5 = new Bundle();
                if (((ExDeviceOnBluetoothStateChangeEvent) iEvent).f51498g.f213574a == 12) {
                    bundle5.putBoolean("exdevice_bt_state", true);
                } else {
                    bundle5.putBoolean("exdevice_bt_state", false);
                }
                z0Var.callback(18, bundle5);
            }
        } catch (Exception e16) {
            m2.s("MicroMsg.webview.WebViewExDeviceMgr", "exception in WVExDeviceEventListener callback, %s", e16.getMessage());
        }
        return true;
    }
}
