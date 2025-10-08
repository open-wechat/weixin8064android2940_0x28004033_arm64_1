package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes3.dex */
public final class LiveRecordRelatedStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f55821d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f55822e = "";

    @Override // ql3.a
    public int g() {
        return 24671;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55821d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55822e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Event:");
        stringBuffer.append(this.f55821d);
        stringBuffer.append("\r\nParams:");
        stringBuffer.append(this.f55822e);
        return stringBuffer.toString();
    }
}
