package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes10.dex */
public final class FavCdnDownloadQualityStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f53455d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f53456e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f53457f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f53458g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f53459h = 0;

    @Override // ql3.a
    public int g() {
        return 31650;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53455d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53456e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53457f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53458g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53459h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("dataType:");
        stringBuffer.append(this.f53455d);
        stringBuffer.append("\r\ndataId:");
        stringBuffer.append(this.f53456e);
        stringBuffer.append("\r\nisThumb:");
        stringBuffer.append(this.f53457f);
        stringBuffer.append("\r\ndownloadRet:");
        stringBuffer.append(this.f53458g);
        stringBuffer.append("\r\nretryCount:");
        stringBuffer.append(this.f53459h);
        return stringBuffer.toString();
    }
}
