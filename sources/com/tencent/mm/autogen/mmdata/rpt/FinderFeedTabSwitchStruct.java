package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class FinderFeedTabSwitchStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f53994e;

    /* renamed from: f, reason: collision with root package name */
    public long f53995f;

    /* renamed from: i, reason: collision with root package name */
    public long f53998i;

    /* renamed from: j, reason: collision with root package name */
    public long f53999j;

    /* renamed from: d, reason: collision with root package name */
    public long f53993d = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f53996g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f53997h = "";

    /* renamed from: k, reason: collision with root package name */
    public String f54000k = "";

    @Override // ql3.a
    public int g() {
        return 19949;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53993d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53994e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53995f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53996g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53997h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53998i);
        stringBuffer.append(",");
        stringBuffer.append(this.f53999j);
        stringBuffer.append(",");
        stringBuffer.append(this.f54000k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("fromTab:");
        stringBuffer.append(this.f53993d);
        stringBuffer.append("\r\ntoTab:");
        stringBuffer.append(this.f53994e);
        stringBuffer.append("\r\nActionTimeStamp:");
        stringBuffer.append(this.f53995f);
        stringBuffer.append("\r\nSessionid:");
        stringBuffer.append(this.f53996g);
        stringBuffer.append("\r\nClickContextid:");
        stringBuffer.append(this.f53997h);
        stringBuffer.append("\r\nhasRedDot:");
        stringBuffer.append(this.f53998i);
        stringBuffer.append("\r\nManuallyTapped:");
        stringBuffer.append(this.f53999j);
        stringBuffer.append("\r\nContextID:");
        stringBuffer.append(this.f54000k);
        return stringBuffer.toString();
    }
}
