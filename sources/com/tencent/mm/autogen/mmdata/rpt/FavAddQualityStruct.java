package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class FavAddQualityStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f53430d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f53431e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f53432f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f53433g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f53434h = 0;

    /* renamed from: i, reason: collision with root package name */
    public String f53435i = "";

    /* renamed from: j, reason: collision with root package name */
    public int f53436j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f53437k = 0;

    /* renamed from: l, reason: collision with root package name */
    public int f53438l = 0;

    /* renamed from: m, reason: collision with root package name */
    public int f53439m = 0;

    /* renamed from: n, reason: collision with root package name */
    public int f53440n = 0;

    /* renamed from: o, reason: collision with root package name */
    public int f53441o = 0;

    /* renamed from: p, reason: collision with root package name */
    public int f53442p = 0;

    /* renamed from: q, reason: collision with root package name */
    public String f53443q = "";

    /* renamed from: r, reason: collision with root package name */
    public int f53444r = 0;

    /* renamed from: s, reason: collision with root package name */
    public int f53445s = 0;

    /* renamed from: t, reason: collision with root package name */
    public int f53446t = 0;

    /* renamed from: u, reason: collision with root package name */
    public int f53447u = 0;

    /* renamed from: v, reason: collision with root package name */
    public int f53448v = 0;

    /* renamed from: w, reason: collision with root package name */
    public int f53449w = 0;

    @Override // ql3.a
    public int g() {
        return 28270;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53430d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53431e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53432f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53433g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53434h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53435i);
        stringBuffer.append(",");
        stringBuffer.append(this.f53436j);
        stringBuffer.append(",");
        stringBuffer.append(this.f53437k);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f53438l);
        stringBuffer.append(",");
        stringBuffer.append(this.f53439m);
        stringBuffer.append(",");
        stringBuffer.append(this.f53440n);
        stringBuffer.append(",");
        stringBuffer.append(this.f53441o);
        stringBuffer.append(",");
        stringBuffer.append(this.f53442p);
        stringBuffer.append(",");
        stringBuffer.append(this.f53443q);
        stringBuffer.append(",0,0,");
        stringBuffer.append(this.f53444r);
        stringBuffer.append(",");
        stringBuffer.append(this.f53445s);
        stringBuffer.append(",");
        stringBuffer.append(this.f53446t);
        stringBuffer.append(",");
        stringBuffer.append(this.f53447u);
        stringBuffer.append(",");
        stringBuffer.append(this.f53448v);
        stringBuffer.append(",");
        stringBuffer.append(this.f53449w);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Type:");
        stringBuffer.append(this.f53430d);
        stringBuffer.append("\r\nErrType:");
        stringBuffer.append(this.f53431e);
        stringBuffer.append("\r\nuseSourceId:");
        stringBuffer.append(this.f53432f);
        stringBuffer.append("\r\nsourceIdDeduplication:");
        stringBuffer.append(this.f53433g);
        stringBuffer.append("\r\nxmllegal:");
        stringBuffer.append(this.f53434h);
        stringBuffer.append("\r\nIllegalXmlContent:");
        stringBuffer.append(this.f53435i);
        stringBuffer.append("\r\nneedCheckCDN:");
        stringBuffer.append(this.f53436j);
        stringBuffer.append("\r\ncheckCDNType:");
        stringBuffer.append(this.f53437k);
        stringBuffer.append("\r\ncheckCDNCount:0\r\ncheckCDNSuccessDataCount:");
        stringBuffer.append(this.f53438l);
        stringBuffer.append("\r\ncheckCDNSuccessThumCount:");
        stringBuffer.append(this.f53439m);
        stringBuffer.append("\r\ncheckCDNFailDataCount:");
        stringBuffer.append(this.f53440n);
        stringBuffer.append("\r\ncheckCDNFailThumCount:");
        stringBuffer.append(this.f53441o);
        stringBuffer.append("\r\ncheckCDNXmllegal:");
        stringBuffer.append(this.f53442p);
        stringBuffer.append("\r\ncheckCDNIllegalXmlContent:");
        stringBuffer.append(this.f53443q);
        stringBuffer.append("\r\ncheckCDNDownloadDataFailCount:0\r\ncheckCDNDownloadThumFailCount:0\r\ncheckCDNUploadDataFailCount:");
        stringBuffer.append(this.f53444r);
        stringBuffer.append("\r\ncheckCDNUploadThumFailCount:");
        stringBuffer.append(this.f53445s);
        stringBuffer.append("\r\nFavDealType:");
        stringBuffer.append(this.f53446t);
        stringBuffer.append("\r\nFavDealResult:");
        stringBuffer.append(this.f53447u);
        stringBuffer.append("\r\nFavDealErrorType:");
        stringBuffer.append(this.f53448v);
        stringBuffer.append("\r\nFavDealErrorCode:");
        stringBuffer.append(this.f53449w);
        return stringBuffer.toString();
    }

    public FavAddQualityStruct p(String str) {
        this.f53443q = b("checkCDNIllegalXmlContent", str, true);
        return this;
    }
}
