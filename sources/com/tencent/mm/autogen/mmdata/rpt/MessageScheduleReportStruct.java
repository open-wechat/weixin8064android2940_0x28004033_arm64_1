package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class MessageScheduleReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f56289d;

    /* renamed from: e, reason: collision with root package name */
    public long f56290e;

    /* renamed from: f, reason: collision with root package name */
    public long f56291f;

    /* renamed from: g, reason: collision with root package name */
    public long f56292g;

    /* renamed from: h, reason: collision with root package name */
    public String f56293h = "";

    /* renamed from: i, reason: collision with root package name */
    public long f56294i;

    /* renamed from: j, reason: collision with root package name */
    public long f56295j;

    @Override // ql3.a
    public int g() {
        return 26723;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56289d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56290e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56291f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56292g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56293h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56294i);
        stringBuffer.append(",");
        stringBuffer.append(this.f56295j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Action:");
        stringBuffer.append(this.f56289d);
        stringBuffer.append("\r\nChatType:");
        stringBuffer.append(this.f56290e);
        stringBuffer.append("\r\nalarm_time_recommended_type:");
        stringBuffer.append(this.f56291f);
        stringBuffer.append("\r\nalarm_time_final_recommended_type:");
        stringBuffer.append(this.f56292g);
        stringBuffer.append("\r\nchatname:");
        stringBuffer.append(this.f56293h);
        stringBuffer.append("\r\nalarm_time_recommended:");
        stringBuffer.append(this.f56294i);
        stringBuffer.append("\r\nalarm_time_final:");
        stringBuffer.append(this.f56295j);
        return stringBuffer.toString();
    }
}
