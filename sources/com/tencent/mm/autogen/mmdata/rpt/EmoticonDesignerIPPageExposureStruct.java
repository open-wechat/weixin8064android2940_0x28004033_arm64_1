package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class EmoticonDesignerIPPageExposureStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f53279d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f53280e = "";

    /* renamed from: f, reason: collision with root package name */
    public final String f53281f = "";

    @Override // ql3.a
    public int g() {
        return 27617;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53279d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53280e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53281f);
        stringBuffer.append(",0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionId:");
        stringBuffer.append(this.f53279d);
        stringBuffer.append("\r\nIPSetKey:");
        stringBuffer.append(this.f53280e);
        stringBuffer.append("\r\nDesUin:");
        stringBuffer.append(this.f53281f);
        stringBuffer.append("\r\nSendClick:0");
        return stringBuffer.toString();
    }
}
