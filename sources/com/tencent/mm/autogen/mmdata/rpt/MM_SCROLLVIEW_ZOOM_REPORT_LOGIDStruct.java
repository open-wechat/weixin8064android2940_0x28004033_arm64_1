package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes3.dex */
public final class MM_SCROLLVIEW_ZOOM_REPORT_LOGIDStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f56033d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f56034e = 0;

    /* renamed from: f, reason: collision with root package name */
    public String f56035f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f56036g = "";

    /* renamed from: h, reason: collision with root package name */
    public int f56037h;

    @Override // ql3.a
    public int g() {
        return 28134;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56033d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56034e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56035f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56036g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56037h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Scene:");
        stringBuffer.append(this.f56033d);
        stringBuffer.append("\r\nMediaType:");
        stringBuffer.append(this.f56034e);
        stringBuffer.append("\r\nActionAndScales:");
        stringBuffer.append(this.f56035f);
        stringBuffer.append("\r\nSnsFeedId:");
        stringBuffer.append(this.f56036g);
        stringBuffer.append("\r\nPicIndex:");
        stringBuffer.append(this.f56037h);
        return stringBuffer.toString();
    }
}
