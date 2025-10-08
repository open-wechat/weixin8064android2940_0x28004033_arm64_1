package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes3.dex */
public final class RedScreenSoftwareUseStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f57020d;

    /* renamed from: e, reason: collision with root package name */
    public String f57021e = "";

    @Override // ql3.a
    public int g() {
        return 24112;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57020d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57021e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("AppType:");
        stringBuffer.append(this.f57020d);
        stringBuffer.append("\r\nPackageName:");
        stringBuffer.append(this.f57021e);
        return stringBuffer.toString();
    }
}
