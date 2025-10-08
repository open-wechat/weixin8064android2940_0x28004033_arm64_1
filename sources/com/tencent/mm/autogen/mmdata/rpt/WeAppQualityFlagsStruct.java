package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class WeAppQualityFlagsStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f59586d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f59587e = "";

    @Override // ql3.a
    public int g() {
        return 21750;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59586d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59587e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("instanceId:");
        stringBuffer.append(this.f59586d);
        stringBuffer.append("\r\nflags:");
        stringBuffer.append(this.f59587e);
        return stringBuffer.toString();
    }
}
