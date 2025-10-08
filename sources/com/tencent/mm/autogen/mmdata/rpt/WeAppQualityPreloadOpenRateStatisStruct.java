package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class WeAppQualityPreloadOpenRateStatisStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f59732d;

    /* renamed from: e, reason: collision with root package name */
    public long f59733e;

    /* renamed from: f, reason: collision with root package name */
    public long f59734f;

    /* renamed from: h, reason: collision with root package name */
    public long f59736h;

    /* renamed from: g, reason: collision with root package name */
    public String f59735g = "";

    /* renamed from: i, reason: collision with root package name */
    public String f59737i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f59738j = "";

    @Override // ql3.a
    public int g() {
        return 18852;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59732d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59733e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59734f);
        stringBuffer.append(",");
        stringBuffer.append(this.f59735g);
        stringBuffer.append(",");
        stringBuffer.append(this.f59736h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59737i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59738j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("visitScene:");
        stringBuffer.append(this.f59732d);
        stringBuffer.append("\r\nbusinessScene:");
        stringBuffer.append(this.f59733e);
        stringBuffer.append("\r\ninnerScene:");
        stringBuffer.append(this.f59734f);
        stringBuffer.append("\r\nAppId:");
        stringBuffer.append(this.f59735g);
        stringBuffer.append("\r\nAppType:");
        stringBuffer.append(this.f59736h);
        stringBuffer.append("\r\npath:");
        stringBuffer.append(this.f59737i);
        stringBuffer.append("\r\nopenRate:");
        stringBuffer.append(this.f59738j);
        return stringBuffer.toString();
    }
}
