package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class WeAppOpenForceSyncOrAsyncGetResourceStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f59406d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f59407e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f59408f = "";

    /* renamed from: g, reason: collision with root package name */
    public long f59409g;

    /* renamed from: h, reason: collision with root package name */
    public long f59410h;

    /* renamed from: i, reason: collision with root package name */
    public long f59411i;

    /* renamed from: j, reason: collision with root package name */
    public long f59412j;

    @Override // ql3.a
    public int g() {
        return 30477;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59406d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59407e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59408f);
        stringBuffer.append(",");
        stringBuffer.append(this.f59409g);
        stringBuffer.append(",");
        stringBuffer.append(this.f59410h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59411i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59412j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("InstanceId:");
        stringBuffer.append(this.f59406d);
        stringBuffer.append("\r\nAppid:");
        stringBuffer.append(this.f59407e);
        stringBuffer.append("\r\nUsername:");
        stringBuffer.append(this.f59408f);
        stringBuffer.append("\r\nDebugMode:");
        stringBuffer.append(this.f59409g);
        stringBuffer.append("\r\nAppVersion:");
        stringBuffer.append(this.f59410h);
        stringBuffer.append("\r\nResourceType:");
        stringBuffer.append(this.f59411i);
        stringBuffer.append("\r\nForceTypeAndReason:");
        stringBuffer.append(this.f59412j);
        return stringBuffer.toString();
    }
}
