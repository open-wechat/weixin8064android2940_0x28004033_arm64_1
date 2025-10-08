package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class SendImgErrorReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f57288d;

    /* renamed from: e, reason: collision with root package name */
    public long f57289e;

    /* renamed from: f, reason: collision with root package name */
    public long f57290f;

    /* renamed from: h, reason: collision with root package name */
    public long f57292h;

    /* renamed from: i, reason: collision with root package name */
    public long f57293i;

    /* renamed from: g, reason: collision with root package name */
    public String f57291g = "";

    /* renamed from: j, reason: collision with root package name */
    public String f57294j = "";

    @Override // ql3.a
    public int g() {
        return 27902;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57288d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57289e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57290f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57291g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57292h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57293i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57294j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ErrorCode:");
        stringBuffer.append(this.f57288d);
        stringBuffer.append("\r\nCompressType:");
        stringBuffer.append(this.f57289e);
        stringBuffer.append("\r\nSource:");
        stringBuffer.append(this.f57290f);
        stringBuffer.append("\r\nFileName:");
        stringBuffer.append(this.f57291g);
        stringBuffer.append("\r\nrotateCount:");
        stringBuffer.append(this.f57292h);
        stringBuffer.append("\r\nAvgTime:");
        stringBuffer.append(this.f57293i);
        stringBuffer.append("\r\nRev:");
        stringBuffer.append(this.f57294j);
        return stringBuffer.toString();
    }
}
