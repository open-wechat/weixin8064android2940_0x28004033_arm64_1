package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class FinderExposeClickSDKReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f53901d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f53902e = "";

    @Override // ql3.a
    public int g() {
        return 25496;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53901d);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f53902e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("EventId:");
        stringBuffer.append(this.f53901d);
        stringBuffer.append("\r\nEventTime:0\r\nEventParams:");
        stringBuffer.append(this.f53902e);
        return stringBuffer.toString();
    }
}
