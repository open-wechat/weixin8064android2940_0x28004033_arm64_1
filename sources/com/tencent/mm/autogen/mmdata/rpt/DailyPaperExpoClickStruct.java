package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class DailyPaperExpoClickStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f53039e;

    /* renamed from: f, reason: collision with root package name */
    public long f53040f;

    /* renamed from: j, reason: collision with root package name */
    public long f53044j;

    /* renamed from: d, reason: collision with root package name */
    public String f53038d = "";

    /* renamed from: g, reason: collision with root package name */
    public String f53041g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f53042h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f53043i = "";

    @Override // ql3.a
    public int g() {
        return 21559;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53038d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53039e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53040f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53041g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53042h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53043i);
        stringBuffer.append(",");
        stringBuffer.append(this.f53044j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Feedid:");
        stringBuffer.append(this.f53038d);
        stringBuffer.append("\r\nactiontimestampms:");
        stringBuffer.append(this.f53039e);
        stringBuffer.append("\r\natcion:");
        stringBuffer.append(this.f53040f);
        stringBuffer.append("\r\nDailyPaperId:");
        stringBuffer.append(this.f53041g);
        stringBuffer.append("\r\nDailyPaperWording:");
        stringBuffer.append(this.f53042h);
        stringBuffer.append("\r\nSessionBuffer:");
        stringBuffer.append(this.f53043i);
        stringBuffer.append("\r\nTagClickable:");
        stringBuffer.append(this.f53044j);
        return stringBuffer.toString();
    }
}
