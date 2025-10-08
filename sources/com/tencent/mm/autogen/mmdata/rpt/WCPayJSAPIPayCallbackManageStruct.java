package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes10.dex */
public final class WCPayJSAPIPayCallbackManageStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f59170d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f59171e = 0;

    /* renamed from: f, reason: collision with root package name */
    public String f59172f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f59173g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f59174h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f59175i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f59176j = "";

    @Override // ql3.a
    public int g() {
        return 16310;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59170d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59171e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59172f);
        stringBuffer.append(",");
        stringBuffer.append(this.f59173g);
        stringBuffer.append(",");
        stringBuffer.append(this.f59174h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59175i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59176j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("PayType:");
        stringBuffer.append(this.f59170d);
        stringBuffer.append("\r\nCallbackType:");
        stringBuffer.append(this.f59171e);
        stringBuffer.append("\r\nSourceH5Url:");
        stringBuffer.append(this.f59172f);
        stringBuffer.append("\r\nSourceAppUsername:");
        stringBuffer.append(this.f59173g);
        stringBuffer.append("\r\nSourceAppPath:");
        stringBuffer.append(this.f59174h);
        stringBuffer.append("\r\nTargetAppUsername:");
        stringBuffer.append(this.f59175i);
        stringBuffer.append("\r\nTargetAppPath:");
        stringBuffer.append(this.f59176j);
        return stringBuffer.toString();
    }
}
