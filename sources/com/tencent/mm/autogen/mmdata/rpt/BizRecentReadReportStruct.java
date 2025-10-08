package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes3.dex */
public final class BizRecentReadReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f52718d;

    /* renamed from: e, reason: collision with root package name */
    public long f52719e;

    /* renamed from: f, reason: collision with root package name */
    public String f52720f = "";

    /* renamed from: g, reason: collision with root package name */
    public long f52721g;

    /* renamed from: h, reason: collision with root package name */
    public long f52722h;

    /* renamed from: i, reason: collision with root package name */
    public long f52723i;

    /* renamed from: j, reason: collision with root package name */
    public long f52724j;

    @Override // ql3.a
    public int g() {
        return 27214;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52718d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52719e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52720f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52721g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52722h);
        stringBuffer.append(",");
        stringBuffer.append(this.f52723i);
        stringBuffer.append(",0,0,");
        stringBuffer.append(this.f52724j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("actionType:");
        stringBuffer.append(this.f52718d);
        stringBuffer.append("\r\nsessionId:");
        stringBuffer.append(this.f52719e);
        stringBuffer.append("\r\nbizuin:");
        stringBuffer.append(this.f52720f);
        stringBuffer.append("\r\nmsgid:");
        stringBuffer.append(this.f52721g);
        stringBuffer.append("\r\nitemidx:");
        stringBuffer.append(this.f52722h);
        stringBuffer.append("\r\nscene:");
        stringBuffer.append(this.f52723i);
        stringBuffer.append("\r\nauthorid:0\r\nexposeMsTime:0\r\nclickMsTime:");
        stringBuffer.append(this.f52724j);
        return stringBuffer.toString();
    }
}
