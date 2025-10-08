package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class FinderProfilePostBtnReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f54813d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f54814e = "";

    /* renamed from: f, reason: collision with root package name */
    public final String f54815f = "";

    /* renamed from: g, reason: collision with root package name */
    public final String f54816g = "";

    @Override // ql3.a
    public int g() {
        return 21923;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54813d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54814e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54815f);
        stringBuffer.append(",0,0,");
        stringBuffer.append(this.f54816g);
        stringBuffer.append(",0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionId:");
        stringBuffer.append(this.f54813d);
        stringBuffer.append("\r\nClickTabContextid:");
        stringBuffer.append(this.f54814e);
        stringBuffer.append("\r\nFinderContexId:");
        stringBuffer.append(this.f54815f);
        stringBuffer.append("\r\nCommentScene:0\r\nEventCode:0\r\nEventTime:");
        stringBuffer.append(this.f54816g);
        stringBuffer.append("\r\nEventTarget:0");
        return stringBuffer.toString();
    }
}
