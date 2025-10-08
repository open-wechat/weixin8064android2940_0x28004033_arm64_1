package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes6.dex */
public final class MPScreenShotOperationStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f56038d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f56039e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f56040f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f56041g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f56042h = 0;

    @Override // ql3.a
    public int g() {
        return 34320;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56038d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56039e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56040f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56041g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56042h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("url:");
        stringBuffer.append(this.f56038d);
        stringBuffer.append("\r\nbiz:");
        stringBuffer.append(this.f56039e);
        stringBuffer.append("\r\nmid:");
        stringBuffer.append(this.f56040f);
        stringBuffer.append("\r\nidx:");
        stringBuffer.append(this.f56041g);
        stringBuffer.append("\r\nscreenshotType:");
        stringBuffer.append(this.f56042h);
        return stringBuffer.toString();
    }
}
