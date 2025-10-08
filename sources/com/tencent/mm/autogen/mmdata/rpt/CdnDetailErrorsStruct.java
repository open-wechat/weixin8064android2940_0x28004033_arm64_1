package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class CdnDetailErrorsStruct extends a {

    /* renamed from: i, reason: collision with root package name */
    public int f52874i;

    /* renamed from: d, reason: collision with root package name */
    public int f52869d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f52870e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f52871f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f52872g = 0;

    /* renamed from: h, reason: collision with root package name */
    public String f52873h = "";

    /* renamed from: j, reason: collision with root package name */
    public long f52875j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f52876k = 0;

    /* renamed from: l, reason: collision with root package name */
    public String f52877l = "";

    /* renamed from: m, reason: collision with root package name */
    public long f52878m = 0;

    @Override // ql3.a
    public int g() {
        return 17473;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52869d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52870e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52871f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52872g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52873h);
        stringBuffer.append(",");
        stringBuffer.append(this.f52874i);
        stringBuffer.append(",");
        stringBuffer.append(this.f52875j);
        stringBuffer.append(",");
        stringBuffer.append(this.f52876k);
        stringBuffer.append(",");
        stringBuffer.append(this.f52877l);
        stringBuffer.append(",");
        stringBuffer.append(this.f52878m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("optype:");
        stringBuffer.append(this.f52869d);
        stringBuffer.append("\r\nerrtype:");
        stringBuffer.append(this.f52870e);
        stringBuffer.append("\r\nerrcode:");
        stringBuffer.append(this.f52871f);
        stringBuffer.append("\r\nmapederror:");
        stringBuffer.append(this.f52872g);
        stringBuffer.append("\r\nfilekey:");
        stringBuffer.append(this.f52873h);
        stringBuffer.append("\r\nfiletype:");
        stringBuffer.append(this.f52874i);
        stringBuffer.append("\r\nTryWritenBytes:");
        stringBuffer.append(this.f52875j);
        stringBuffer.append("\r\nAvailableBytes:");
        stringBuffer.append(this.f52876k);
        stringBuffer.append("\r\nSystemErrorDescribe:");
        stringBuffer.append(this.f52877l);
        stringBuffer.append("\r\nCurrentFileSize:");
        stringBuffer.append(this.f52878m);
        return stringBuffer.toString();
    }
}
