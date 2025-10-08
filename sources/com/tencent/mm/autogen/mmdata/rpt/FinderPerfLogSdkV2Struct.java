package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class FinderPerfLogSdkV2Struct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f54637d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f54638e = "";

    @Override // ql3.a
    public int g() {
        return 34937;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54637d);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f54638e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("EventId:");
        stringBuffer.append(this.f54637d);
        stringBuffer.append("\r\nEventTime:0\r\nEventParams:");
        stringBuffer.append(this.f54638e);
        return stringBuffer.toString();
    }
}
