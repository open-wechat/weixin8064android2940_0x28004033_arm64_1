package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class SnsTimelineStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f57800d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f57801e = "";

    /* renamed from: f, reason: collision with root package name */
    public final String f57802f = "";

    /* renamed from: g, reason: collision with root package name */
    public final String f57803g = "";

    /* renamed from: h, reason: collision with root package name */
    public final String f57804h = "";

    /* renamed from: i, reason: collision with root package name */
    public final String f57805i = "";

    /* renamed from: j, reason: collision with root package name */
    public final String f57806j = "";

    @Override // ql3.a
    public int g() {
        return 16242;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer("0,");
        stringBuffer.append(this.f57800d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57801e);
        stringBuffer.append(",0,0,0,");
        stringBuffer.append(this.f57802f);
        stringBuffer.append(",0,0,0,0,");
        stringBuffer.append(this.f57803g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57804h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57805i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57806j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("PID:0\r\nPName:");
        stringBuffer.append(this.f57800d);
        stringBuffer.append("\r\nsessionId:");
        stringBuffer.append(this.f57801e);
        stringBuffer.append("\r\nfrontTime:0\r\nstayTotalTime:0\r\nscrollTotalTime:0\r\nreportFeedList:");
        stringBuffer.append(this.f57802f);
        stringBuffer.append("\r\nreportFeedCount:0\r\nSeq:0\r\nSubSeq:0\r\nSubSeqSum:0\r\nPerformance:");
        stringBuffer.append(this.f57803g);
        stringBuffer.append("\r\nSessionPageId:");
        stringBuffer.append(this.f57804h);
        stringBuffer.append("\r\nSessionKey:");
        stringBuffer.append(this.f57805i);
        stringBuffer.append("\r\nSvrSessionid:");
        stringBuffer.append(this.f57806j);
        return stringBuffer.toString();
    }
}
