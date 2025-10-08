package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class SystemAutorizationPopupWindowStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f58102d;

    /* renamed from: e, reason: collision with root package name */
    public long f58103e;

    /* renamed from: f, reason: collision with root package name */
    public long f58104f;

    /* renamed from: g, reason: collision with root package name */
    public String f58105g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f58106h = "";

    @Override // ql3.a
    public int g() {
        return 24958;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58102d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58103e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58104f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58105g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58106h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Action:");
        stringBuffer.append(this.f58102d);
        stringBuffer.append("\r\nPopupPrivacyType:");
        stringBuffer.append(this.f58103e);
        stringBuffer.append("\r\nPopupBiz:");
        stringBuffer.append(this.f58104f);
        stringBuffer.append("\r\nDeviceID:");
        stringBuffer.append(this.f58105g);
        stringBuffer.append("\r\nCurrentPrivacyFullStatus:");
        stringBuffer.append(this.f58106h);
        return stringBuffer.toString();
    }
}
