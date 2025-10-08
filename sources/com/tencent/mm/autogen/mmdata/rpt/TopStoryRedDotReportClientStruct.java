package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class TopStoryRedDotReportClientStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f58403d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f58404e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f58405f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f58406g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f58407h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f58408i = 0;

    /* renamed from: j, reason: collision with root package name */
    public String f58409j = "";

    /* renamed from: k, reason: collision with root package name */
    public long f58410k = 0;

    /* renamed from: l, reason: collision with root package name */
    public long f58411l = 0;

    /* renamed from: m, reason: collision with root package name */
    public long f58412m = 0;

    @Override // ql3.a
    public int g() {
        return 16654;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58403d);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f58404e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58405f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58406g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58407h);
        stringBuffer.append(",");
        stringBuffer.append(this.f58408i);
        stringBuffer.append(",");
        stringBuffer.append(this.f58409j);
        stringBuffer.append(",");
        stringBuffer.append(this.f58410k);
        stringBuffer.append(",");
        stringBuffer.append(this.f58411l);
        stringBuffer.append(",");
        stringBuffer.append(this.f58412m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("RedDotId:");
        stringBuffer.append(this.f58403d);
        stringBuffer.append("\r\nRedDotTs:0\r\nNetType:");
        stringBuffer.append(this.f58404e);
        stringBuffer.append("\r\nOpType:");
        stringBuffer.append(this.f58405f);
        stringBuffer.append("\r\nRedDotType:");
        stringBuffer.append(this.f58406g);
        stringBuffer.append("\r\nRedDotCnt:");
        stringBuffer.append(this.f58407h);
        stringBuffer.append("\r\nRedDotConsumeTs:");
        stringBuffer.append(this.f58408i);
        stringBuffer.append("\r\nNotShowReason:");
        stringBuffer.append(this.f58409j);
        stringBuffer.append("\r\nSnsRedDotType:");
        stringBuffer.append(this.f58410k);
        stringBuffer.append("\r\nSnsRedDotCnt:");
        stringBuffer.append(this.f58411l);
        stringBuffer.append("\r\nReddotSeq:");
        stringBuffer.append(this.f58412m);
        return stringBuffer.toString();
    }
}
