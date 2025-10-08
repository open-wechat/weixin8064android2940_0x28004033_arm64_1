package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class SnsCommentReportStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public int f57582f;

    /* renamed from: g, reason: collision with root package name */
    public int f57583g;

    /* renamed from: h, reason: collision with root package name */
    public int f57584h;

    /* renamed from: k, reason: collision with root package name */
    public int f57587k;

    /* renamed from: l, reason: collision with root package name */
    public int f57588l;

    /* renamed from: m, reason: collision with root package name */
    public int f57589m;

    /* renamed from: d, reason: collision with root package name */
    public String f57580d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f57581e = "";

    /* renamed from: i, reason: collision with root package name */
    public String f57585i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f57586j = "";

    @Override // ql3.a
    public int g() {
        return 35136;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57580d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57581e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57582f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57583g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57584h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57585i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57586j);
        stringBuffer.append(",");
        stringBuffer.append(this.f57587k);
        stringBuffer.append(",");
        stringBuffer.append(this.f57588l);
        stringBuffer.append(",");
        stringBuffer.append(this.f57589m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("FeedId:");
        stringBuffer.append(this.f57580d);
        stringBuffer.append("\r\nCommentId:");
        stringBuffer.append(this.f57581e);
        stringBuffer.append("\r\nCommentType:");
        stringBuffer.append(this.f57582f);
        stringBuffer.append("\r\nCommentState:");
        stringBuffer.append(this.f57583g);
        stringBuffer.append("\r\nResult:");
        stringBuffer.append(this.f57584h);
        stringBuffer.append("\r\nEmojiMd5:");
        stringBuffer.append(this.f57585i);
        stringBuffer.append("\r\nMediaId:");
        stringBuffer.append(this.f57586j);
        stringBuffer.append("\r\nWidth:");
        stringBuffer.append(this.f57587k);
        stringBuffer.append("\r\nHeight:");
        stringBuffer.append(this.f57588l);
        stringBuffer.append("\r\nPlatform:");
        stringBuffer.append(this.f57589m);
        return stringBuffer.toString();
    }
}
