package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class FavForwardQualityStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f53460d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f53461e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f53462f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f53463g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f53464h = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f53465i = 0;

    /* renamed from: j, reason: collision with root package name */
    public int f53466j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f53467k = 0;

    /* renamed from: l, reason: collision with root package name */
    public int f53468l = 0;

    /* renamed from: m, reason: collision with root package name */
    public int f53469m = 0;

    /* renamed from: n, reason: collision with root package name */
    public int f53470n = 0;

    /* renamed from: o, reason: collision with root package name */
    public long f53471o = 0;

    /* renamed from: p, reason: collision with root package name */
    public long f53472p = 0;

    @Override // ql3.a
    public int g() {
        return 28273;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53460d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53461e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53462f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53463g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53464h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53465i);
        stringBuffer.append(",");
        stringBuffer.append(this.f53466j);
        stringBuffer.append(",");
        stringBuffer.append(this.f53467k);
        stringBuffer.append(",0,0,0,0,");
        stringBuffer.append(this.f53468l);
        stringBuffer.append(",");
        stringBuffer.append(this.f53469m);
        stringBuffer.append(",");
        stringBuffer.append(this.f53470n);
        stringBuffer.append(",");
        stringBuffer.append(this.f53471o);
        stringBuffer.append(",");
        stringBuffer.append(this.f53472p);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Type:");
        stringBuffer.append(this.f53460d);
        stringBuffer.append("\r\nForwardType:");
        stringBuffer.append(this.f53461e);
        stringBuffer.append("\r\nSnsForwardResult:");
        stringBuffer.append(this.f53462f);
        stringBuffer.append("\r\nSnsForwardErrorType:");
        stringBuffer.append(this.f53463g);
        stringBuffer.append("\r\nSnsForwardErrorCode:");
        stringBuffer.append(this.f53464h);
        stringBuffer.append("\r\nMsgForwardTranCount:");
        stringBuffer.append(this.f53465i);
        stringBuffer.append("\r\nMsgForwardTranFailDataCount:");
        stringBuffer.append(this.f53466j);
        stringBuffer.append("\r\nMsgForwardTranFailThumCount:");
        stringBuffer.append(this.f53467k);
        stringBuffer.append("\r\nMsgForwardDownloadDataCount:0\r\nMsgForwardDownloadThumCount:0\r\nMsgForwardUploadFailDataCount:0\r\nMsgForwardUploadFailThumCount:0\r\nMsgSendResult:");
        stringBuffer.append(this.f53468l);
        stringBuffer.append("\r\nMsgSendErrorType:");
        stringBuffer.append(this.f53469m);
        stringBuffer.append("\r\nMsgSendErrorCode:");
        stringBuffer.append(this.f53470n);
        stringBuffer.append("\r\nFowardFavId:");
        stringBuffer.append(this.f53471o);
        stringBuffer.append("\r\nFowardMsgId:");
        stringBuffer.append(this.f53472p);
        return stringBuffer.toString();
    }
}
