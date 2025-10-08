package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes11.dex */
public final class OCRTranslateReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f56826d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f56827e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f56828f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f56829g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f56830h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f56831i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f56832j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f56833k = 0;

    /* renamed from: l, reason: collision with root package name */
    public long f56834l = 0;

    /* renamed from: m, reason: collision with root package name */
    public String f56835m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f56836n = "";

    @Override // ql3.a
    public int g() {
        return 15435;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56826d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56827e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56828f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56829g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56830h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56831i);
        stringBuffer.append(",");
        stringBuffer.append(this.f56832j);
        stringBuffer.append(",");
        stringBuffer.append(this.f56833k);
        stringBuffer.append(",");
        stringBuffer.append(this.f56834l);
        stringBuffer.append(",");
        stringBuffer.append(this.f56835m);
        stringBuffer.append(",");
        stringBuffer.append(this.f56836n);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Source:");
        stringBuffer.append(this.f56826d);
        stringBuffer.append("\r\nCaptureTime:");
        stringBuffer.append(this.f56827e);
        stringBuffer.append("\r\nResult:");
        stringBuffer.append(this.f56828f);
        stringBuffer.append("\r\nUploadTime:");
        stringBuffer.append(this.f56829g);
        stringBuffer.append("\r\nOCRTranslateTime:");
        stringBuffer.append(this.f56830h);
        stringBuffer.append("\r\nTotalTime:");
        stringBuffer.append(this.f56831i);
        stringBuffer.append("\r\nShowOriginCount:");
        stringBuffer.append(this.f56832j);
        stringBuffer.append("\r\nHasSaveResultImage:");
        stringBuffer.append(this.f56833k);
        stringBuffer.append("\r\nHasSaveOriginImage:");
        stringBuffer.append(this.f56834l);
        stringBuffer.append("\r\nFileID:");
        stringBuffer.append(this.f56835m);
        stringBuffer.append("\r\nAesKey:");
        stringBuffer.append(this.f56836n);
        return stringBuffer.toString();
    }
}
