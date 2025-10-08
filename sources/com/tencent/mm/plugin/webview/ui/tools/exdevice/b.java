package com.tencent.mm.plugin.webview.ui.tools.exdevice;

import android.content.Context;
import com.tencent.mm.autogen.events.ExDeviceOpenLanDeviceLibEvent;
import com.tencent.mm.autogen.events.ExDeviceStartScanLanDeviceEvent;
import com.tencent.mm.plugin.webview.stub.z0;
import com.tencent.mm.pluginsdk.ui.tools.l8;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public class b implements l8 {

    /* renamed from: d, reason: collision with root package name */
    public static b f174102d;

    /* renamed from: a, reason: collision with root package name */
    public a f174103a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f174104b = false;

    /* renamed from: c, reason: collision with root package name */
    public boolean f174105c = false;

    public static b d() {
        if (f174102d == null) {
            f174102d = new b();
        }
        return f174102d;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.l8
    public void a(Context context) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.l8
    public void b(Context context) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.l8
    public void c(Context context) {
        m2.j("MicroMsg.webview.WebViewExDeviceLanMgr", "stopPlugin, isScaning = %s", Boolean.valueOf(this.f174105c));
        if (this.f174105c) {
            ExDeviceStartScanLanDeviceEvent exDeviceStartScanLanDeviceEvent = new ExDeviceStartScanLanDeviceEvent();
            exDeviceStartScanLanDeviceEvent.f51529g.f213981a = false;
            exDeviceStartScanLanDeviceEvent.e();
            this.f174105c = false;
        }
        this.f174104b = false;
        a aVar = this.f174103a;
        if (aVar != null) {
            aVar.f174097c.dead();
            this.f174103a.f174098d.dead();
            this.f174103a.f174100f.dead();
            this.f174103a.f174099e.dead();
            this.f174103a.f174101g.dead();
            this.f174103a = null;
        }
        ExDeviceOpenLanDeviceLibEvent exDeviceOpenLanDeviceLibEvent = new ExDeviceOpenLanDeviceLibEvent();
        exDeviceOpenLanDeviceLibEvent.f51503g.f213980a = false;
        exDeviceOpenLanDeviceLibEvent.e();
    }

    public void e(z0 z0Var, String str) {
        m2.j("MicroMsg.webview.WebViewExDeviceLanMgr", "tryInit", null);
        if (this.f174103a == null) {
            a aVar = new a(0, z0Var, str);
            this.f174103a = aVar;
            aVar.f174097c.alive();
            this.f174103a.f174098d.alive();
            this.f174103a.f174100f.alive();
            this.f174103a.f174099e.alive();
            this.f174103a.f174101g.alive();
        }
        ExDeviceOpenLanDeviceLibEvent exDeviceOpenLanDeviceLibEvent = new ExDeviceOpenLanDeviceLibEvent();
        exDeviceOpenLanDeviceLibEvent.f51503g.f213980a = true;
        exDeviceOpenLanDeviceLibEvent.e();
        this.f174104b = true;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.l8
    public String getName() {
        return "WebViewExDeviceLanMgr";
    }
}
