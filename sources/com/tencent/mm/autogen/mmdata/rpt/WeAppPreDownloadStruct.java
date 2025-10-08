package com.tencent.mm.autogen.mmdata.rpt;

import fl.l;
import fl.m;
import ql3.a;

/* loaded from: classes8.dex */
public final class WeAppPreDownloadStruct extends a {

    /* renamed from: g, reason: collision with root package name */
    public l f59442g;

    /* renamed from: h, reason: collision with root package name */
    public m f59443h;

    /* renamed from: d, reason: collision with root package name */
    public String f59439d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f59440e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f59441f = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f59444i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f59445j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f59446k = 0;

    /* renamed from: l, reason: collision with root package name */
    public long f59447l = 0;

    /* renamed from: m, reason: collision with root package name */
    public long f59448m = 0;

    /* renamed from: n, reason: collision with root package name */
    public long f59449n = 0;

    @Override // ql3.a
    public int g() {
        return 16602;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59439d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59440e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59441f);
        stringBuffer.append(",");
        l lVar = this.f59442g;
        stringBuffer.append(lVar != null ? lVar.f230863d : -1);
        stringBuffer.append(",");
        m mVar = this.f59443h;
        stringBuffer.append(mVar != null ? mVar.f230877d : -1);
        stringBuffer.append(",");
        stringBuffer.append(this.f59444i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59445j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59446k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59447l);
        stringBuffer.append(",");
        stringBuffer.append(this.f59448m);
        stringBuffer.append(",");
        stringBuffer.append(this.f59449n);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionId:");
        stringBuffer.append(this.f59439d);
        stringBuffer.append("\r\nAppId:");
        stringBuffer.append(this.f59440e);
        stringBuffer.append("\r\nAppVersion:");
        stringBuffer.append(this.f59441f);
        stringBuffer.append("\r\nAppState:");
        stringBuffer.append(this.f59442g);
        stringBuffer.append("\r\nAppType:");
        stringBuffer.append(this.f59443h);
        stringBuffer.append("\r\nisPreload:");
        stringBuffer.append(this.f59444i);
        stringBuffer.append("\r\nPreloadKey:");
        stringBuffer.append(this.f59445j);
        stringBuffer.append("\r\nPreloadValue:");
        stringBuffer.append(this.f59446k);
        stringBuffer.append("\r\nisDownloadCode:");
        stringBuffer.append(this.f59447l);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f59448m);
        stringBuffer.append("\r\nhasSplashScreen:");
        stringBuffer.append(this.f59449n);
        return stringBuffer.toString();
    }
}
