package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class android_scanner_performanceStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f60190d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f60191e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f60192f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f60193g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f60194h = 0;

    @Override // ql3.a
    public int g() {
        return 14176;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f60190d);
        stringBuffer.append(",");
        stringBuffer.append(this.f60191e);
        stringBuffer.append(",");
        stringBuffer.append(this.f60192f);
        stringBuffer.append(",");
        stringBuffer.append(this.f60193g);
        stringBuffer.append(",0,0,0,");
        stringBuffer.append(this.f60194h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("isSuccessful:");
        stringBuffer.append(this.f60190d);
        stringBuffer.append("\r\nscanTime:");
        stringBuffer.append(this.f60191e);
        stringBuffer.append("\r\nfocusMode:");
        stringBuffer.append(this.f60192f);
        stringBuffer.append("\r\ntotalFrames:");
        stringBuffer.append(this.f60193g);
        stringBuffer.append("\r\nfocusTime:0\r\npreviewStartTime:0\r\nhasCodeTime:0\r\nscanMode:");
        stringBuffer.append(this.f60194h);
        return stringBuffer.toString();
    }
}
