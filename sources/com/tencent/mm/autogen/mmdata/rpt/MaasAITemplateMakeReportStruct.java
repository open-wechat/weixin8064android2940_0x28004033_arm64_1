package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes6.dex */
public final class MaasAITemplateMakeReportStruct extends a {

    /* renamed from: g, reason: collision with root package name */
    public long f56109g;

    /* renamed from: h, reason: collision with root package name */
    public long f56110h;

    /* renamed from: i, reason: collision with root package name */
    public long f56111i;

    /* renamed from: j, reason: collision with root package name */
    public long f56112j;

    /* renamed from: k, reason: collision with root package name */
    public long f56113k;

    /* renamed from: n, reason: collision with root package name */
    public int f56116n;

    /* renamed from: d, reason: collision with root package name */
    public int f56106d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f56107e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f56108f = "";

    /* renamed from: l, reason: collision with root package name */
    public String f56114l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f56115m = "";

    @Override // ql3.a
    public int g() {
        return 31178;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56106d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56107e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56108f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56109g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56110h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56111i);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f56112j);
        stringBuffer.append(",");
        stringBuffer.append(this.f56113k);
        stringBuffer.append(",0,0,");
        stringBuffer.append(this.f56114l);
        stringBuffer.append(",");
        stringBuffer.append(this.f56115m);
        stringBuffer.append(",");
        stringBuffer.append(this.f56116n);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("result:");
        stringBuffer.append(this.f56106d);
        stringBuffer.append("\r\nsessionid:");
        stringBuffer.append(this.f56107e);
        stringBuffer.append("\r\nmaasSessionKey:");
        stringBuffer.append(this.f56108f);
        stringBuffer.append("\r\nclientPicProcessConsuming:");
        stringBuffer.append(this.f56109g);
        stringBuffer.append("\r\nclientPicUploadConsuming:");
        stringBuffer.append(this.f56110h);
        stringBuffer.append("\r\nAiTimeConsuming:");
        stringBuffer.append(this.f56111i);
        stringBuffer.append("\r\nSpamTimeConsuming:0\r\nclientPicDownloadConsuming:");
        stringBuffer.append(this.f56112j);
        stringBuffer.append("\r\nmaasGenerateConsuming:");
        stringBuffer.append(this.f56113k);
        stringBuffer.append("\r\nEnd2EndTimeConsuming:0\r\nQueueTimeConsuming:0\r\nfailReason:");
        stringBuffer.append(this.f56114l);
        stringBuffer.append("\r\nTaskId:");
        stringBuffer.append(this.f56115m);
        stringBuffer.append("\r\nReportScene:");
        stringBuffer.append(this.f56116n);
        return stringBuffer.toString();
    }
}
