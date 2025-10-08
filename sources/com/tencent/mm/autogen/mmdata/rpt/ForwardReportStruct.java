package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class ForwardReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f55394d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f55395e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f55396f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f55397g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f55398h = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f55399i = 0;

    @Override // ql3.a
    public int g() {
        return 29201;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55394d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55395e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55396f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55397g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55398h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55399i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("StartActivityCostTime:");
        stringBuffer.append(this.f55394d);
        stringBuffer.append("\r\nCostTime:");
        stringBuffer.append(this.f55395e);
        stringBuffer.append("\r\nPageId:");
        stringBuffer.append(this.f55396f);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f55397g);
        stringBuffer.append("\r\nMsgType:");
        stringBuffer.append(this.f55398h);
        stringBuffer.append("\r\nisMultiSelect:");
        stringBuffer.append(this.f55399i);
        return stringBuffer.toString();
    }
}
