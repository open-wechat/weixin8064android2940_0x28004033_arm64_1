package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class ServiceWidgetPermissionDisableStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f57343d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f57344e = "";

    /* renamed from: f, reason: collision with root package name */
    public final String f57345f = "";

    @Override // ql3.a
    public int g() {
        return 15961;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57343d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57344e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57345f);
        stringBuffer.append(",0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("appid:");
        stringBuffer.append(this.f57343d);
        stringBuffer.append("\r\napi:");
        stringBuffer.append(this.f57344e);
        stringBuffer.append("\r\narg:");
        stringBuffer.append(this.f57345f);
        stringBuffer.append("\r\ntimestampMs:0");
        return stringBuffer.toString();
    }
}
