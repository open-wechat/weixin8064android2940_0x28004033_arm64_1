package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class ServiceNofityNotificationReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f57316d;

    /* renamed from: e, reason: collision with root package name */
    public long f57317e;

    /* renamed from: i, reason: collision with root package name */
    public long f57321i;

    /* renamed from: j, reason: collision with root package name */
    public long f57322j;

    /* renamed from: k, reason: collision with root package name */
    public long f57323k;

    /* renamed from: f, reason: collision with root package name */
    public String f57318f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f57319g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f57320h = "";

    /* renamed from: l, reason: collision with root package name */
    public String f57324l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f57325m = "";

    @Override // ql3.a
    public int g() {
        return 32761;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57316d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57317e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57318f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57319g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57320h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57321i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57322j);
        stringBuffer.append(",");
        stringBuffer.append(this.f57323k);
        stringBuffer.append(",");
        stringBuffer.append(this.f57324l);
        stringBuffer.append(",");
        stringBuffer.append(this.f57325m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("OpType:");
        stringBuffer.append(this.f57316d);
        stringBuffer.append("\r\nOpTimestamp:");
        stringBuffer.append(this.f57317e);
        stringBuffer.append("\r\nUserName:");
        stringBuffer.append(this.f57318f);
        stringBuffer.append("\r\nMsgId:");
        stringBuffer.append(this.f57319g);
        stringBuffer.append("\r\nContent:");
        stringBuffer.append(this.f57320h);
        stringBuffer.append("\r\nNoticeTimestamp:");
        stringBuffer.append(this.f57321i);
        stringBuffer.append("\r\nNoticeType:");
        stringBuffer.append(this.f57322j);
        stringBuffer.append("\r\nAccountType:");
        stringBuffer.append(this.f57323k);
        stringBuffer.append("\r\nliveId:");
        stringBuffer.append(this.f57324l);
        stringBuffer.append("\r\nfeedId:");
        stringBuffer.append(this.f57325m);
        return stringBuffer.toString();
    }
}
