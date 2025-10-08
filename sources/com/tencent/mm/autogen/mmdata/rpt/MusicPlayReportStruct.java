package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class MusicPlayReportStruct extends a {

    /* renamed from: i, reason: collision with root package name */
    public long f56525i;

    /* renamed from: d, reason: collision with root package name */
    public String f56520d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f56521e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f56522f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f56523g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f56524h = "";

    /* renamed from: j, reason: collision with root package name */
    public String f56526j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f56527k = "";

    @Override // ql3.a
    public int g() {
        return 24576;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56520d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56521e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56522f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56523g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56524h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56525i);
        stringBuffer.append(",");
        stringBuffer.append(this.f56526j);
        stringBuffer.append(",");
        stringBuffer.append(this.f56527k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionId:");
        stringBuffer.append(this.f56520d);
        stringBuffer.append("\r\nSongName:");
        stringBuffer.append(this.f56521e);
        stringBuffer.append("\r\nSinger:");
        stringBuffer.append(this.f56522f);
        stringBuffer.append("\r\nWebUrl:");
        stringBuffer.append(this.f56523g);
        stringBuffer.append("\r\nDataUrl:");
        stringBuffer.append(this.f56524h);
        stringBuffer.append("\r\nLength:");
        stringBuffer.append(this.f56525i);
        stringBuffer.append("\r\nPlayTrace:");
        stringBuffer.append(this.f56526j);
        stringBuffer.append("\r\nAppid:");
        stringBuffer.append(this.f56527k);
        return stringBuffer.toString();
    }

    public MusicPlayReportStruct p(String str) {
        this.f56526j = b("PlayTrace", str, true);
        return this;
    }
}
