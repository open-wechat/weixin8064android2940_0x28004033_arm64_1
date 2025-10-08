package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class ImageIdErrorStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f55634d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f55635e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f55636f = 0;

    /* renamed from: g, reason: collision with root package name */
    public final String f55637g = "";

    @Override // ql3.a
    public int g() {
        return 29289;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55634d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55635e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55636f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55637g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("mmkvId:");
        stringBuffer.append(this.f55634d);
        stringBuffer.append("\r\ndbId:");
        stringBuffer.append(this.f55635e);
        stringBuffer.append("\r\ninnerVersion:");
        stringBuffer.append(this.f55636f);
        stringBuffer.append("\r\nextraMsg:");
        stringBuffer.append(this.f55637g);
        return stringBuffer.toString();
    }
}
