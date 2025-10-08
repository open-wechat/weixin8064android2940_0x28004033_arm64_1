package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class UserPrivacySettingClientReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f58602d;

    /* renamed from: e, reason: collision with root package name */
    public final String f58603e = "";

    /* renamed from: f, reason: collision with root package name */
    public final String f58604f = "";

    /* renamed from: g, reason: collision with root package name */
    public final String f58605g = "";

    /* renamed from: h, reason: collision with root package name */
    public final String f58606h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f58607i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f58608j = "";

    @Override // ql3.a
    public int g() {
        return 24370;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58602d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58603e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58604f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58605g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58606h);
        stringBuffer.append(",");
        stringBuffer.append(this.f58607i);
        stringBuffer.append(",");
        stringBuffer.append(this.f58608j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Action:");
        stringBuffer.append(this.f58602d);
        stringBuffer.append("\r\nAppID:");
        stringBuffer.append(this.f58603e);
        stringBuffer.append("\r\nAppName:");
        stringBuffer.append(this.f58604f);
        stringBuffer.append("\r\nAppType:");
        stringBuffer.append(this.f58605g);
        stringBuffer.append("\r\nScopeList:");
        stringBuffer.append(this.f58606h);
        stringBuffer.append("\r\nDeviceID:");
        stringBuffer.append(this.f58607i);
        stringBuffer.append("\r\nCurrentPrivacyFullStatus:");
        stringBuffer.append(this.f58608j);
        return stringBuffer.toString();
    }
}
