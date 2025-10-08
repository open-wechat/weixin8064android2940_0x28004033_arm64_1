package com.tencent.mm.plugin.webview.jsapi.exdevice;

import android.content.Context;
import com.tencent.mm.autogen.events.ExDeviceOPFromJSAPIEvent;
import com.tencent.mm.autogen.events.ExDeviceScanDeviceEvent;
import com.tencent.mm.autogen.events.ExDeviceSetSendDataDirectionEvent;
import com.tencent.mm.plugin.webview.stub.z0;
import com.tencent.mm.pluginsdk.ui.tools.l8;
import com.tencent.mm.sdk.platformtools.m2;
import dl.c7;
import dl.s6;

/* loaded from: classes.dex */
public class b implements l8 {

    /* renamed from: f, reason: collision with root package name */
    public static b f172063f;

    /* renamed from: a, reason: collision with root package name */
    public a f172064a;

    /* renamed from: c, reason: collision with root package name */
    public String f172066c;

    /* renamed from: b, reason: collision with root package name */
    public boolean f172065b = false;

    /* renamed from: d, reason: collision with root package name */
    public int f172067d = -1;

    /* renamed from: e, reason: collision with root package name */
    public boolean f172068e = false;

    public static b d() {
        if (f172063f == null) {
            f172063f = new b();
        }
        return f172063f;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.l8
    public void a(Context context) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.l8
    public void b(Context context) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.l8
    public void c(Context context) {
        m2.j("MicroMsg.webview.WebViewExDeviceMgr", "stopPlugin, isScaning = %s", Boolean.valueOf(this.f172068e));
        if (this.f172068e) {
            ExDeviceScanDeviceEvent exDeviceScanDeviceEvent = new ExDeviceScanDeviceEvent();
            s6 s6Var = exDeviceScanDeviceEvent.f51504g;
            s6Var.f214075b = false;
            s6Var.f214074a = this.f172066c;
            exDeviceScanDeviceEvent.e();
            if (!exDeviceScanDeviceEvent.f51505h.f214145a) {
                m2.e("MicroMsg.webview.WebViewExDeviceMgr", "stopScanWXDevice fail", null);
            }
            this.f172068e = false;
        }
        this.f172065b = false;
        a aVar = this.f172064a;
        if (aVar != null) {
            aVar.f172058c.dead();
            this.f172064a.f172059d.dead();
            this.f172064a.f172061f.dead();
            this.f172064a.f172060e.dead();
            this.f172064a.f172062g.dead();
            this.f172064a = null;
        }
        ExDeviceSetSendDataDirectionEvent exDeviceSetSendDataDirectionEvent = new ExDeviceSetSendDataDirectionEvent();
        c7 c7Var = exDeviceSetSendDataDirectionEvent.f51514g;
        c7Var.f212468a = "";
        c7Var.f212469b = 0;
        c7Var.f212470c = true;
        exDeviceSetSendDataDirectionEvent.e();
        m2.j("MicroMsg.webview.WebViewExDeviceMgr", "stop EcDeviceMgr for webview %s", Boolean.valueOf(exDeviceSetSendDataDirectionEvent.f51515h.f212581a));
    }

    public void e(z0 z0Var, String str) {
        m2.j("MicroMsg.webview.WebViewExDeviceMgr", "tryInit", null);
        if (this.f172064a == null) {
            a aVar = new a(z0Var, str);
            this.f172064a = aVar;
            aVar.f172058c.alive();
            this.f172064a.f172059d.alive();
            this.f172064a.f172061f.alive();
            this.f172064a.f172060e.alive();
            this.f172064a.f172062g.alive();
        }
        ExDeviceOPFromJSAPIEvent exDeviceOPFromJSAPIEvent = new ExDeviceOPFromJSAPIEvent();
        exDeviceOPFromJSAPIEvent.f51497g.f213487a = 1;
        exDeviceOPFromJSAPIEvent.e();
        this.f172065b = true;
        this.f172066c = str;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.l8
    public String getName() {
        return "WebViewExDeviceMgr";
    }
}
