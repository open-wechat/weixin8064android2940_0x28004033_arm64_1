package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class EmotionPageStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f53318d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final String f53319e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f53320f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f53321g = 0;

    /* renamed from: h, reason: collision with root package name */
    public final String f53322h = "";

    /* renamed from: i, reason: collision with root package name */
    public final String f53323i = "";

    /* renamed from: j, reason: collision with root package name */
    public final String f53324j = "";

    /* renamed from: k, reason: collision with root package name */
    public final String f53325k = "";

    /* renamed from: l, reason: collision with root package name */
    public final String f53326l = "";

    /* renamed from: m, reason: collision with root package name */
    public final String f53327m = "";

    /* renamed from: n, reason: collision with root package name */
    public final String f53328n = "";

    /* renamed from: o, reason: collision with root package name */
    public String f53329o = "";

    @Override // ql3.a
    public int g() {
        return 12740;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53318d);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f53319e);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f53320f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53321g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53322h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53323i);
        stringBuffer.append(",");
        stringBuffer.append(this.f53324j);
        stringBuffer.append(",");
        stringBuffer.append(this.f53325k);
        stringBuffer.append(",");
        stringBuffer.append(this.f53326l);
        stringBuffer.append(",0,0,0,0,0,");
        stringBuffer.append(this.f53327m);
        stringBuffer.append(",");
        stringBuffer.append(this.f53328n);
        stringBuffer.append(",");
        stringBuffer.append(this.f53329o);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Page:");
        stringBuffer.append(this.f53318d);
        stringBuffer.append("\r\nDesignerUIN:0\r\nPID:");
        stringBuffer.append(this.f53319e);
        stringBuffer.append("\r\nTopitcID:0\r\nScene:");
        stringBuffer.append(this.f53320f);
        stringBuffer.append("\r\nNewPage:");
        stringBuffer.append(this.f53321g);
        stringBuffer.append("\r\nMd5:");
        stringBuffer.append(this.f53322h);
        stringBuffer.append("\r\nActivityID:");
        stringBuffer.append(this.f53323i);
        stringBuffer.append("\r\nDesignerID:");
        stringBuffer.append(this.f53324j);
        stringBuffer.append("\r\nSessionID:");
        stringBuffer.append(this.f53325k);
        stringBuffer.append("\r\nLensID:");
        stringBuffer.append(this.f53326l);
        stringBuffer.append("\r\nfinderLinkExposure:0\r\nfinderLinkClick:0\r\nminiProClick:0\r\nlinkID:0\r\nlinkStatus:0\r\nlinkReportInfo:");
        stringBuffer.append(this.f53327m);
        stringBuffer.append("\r\nFeedId:");
        stringBuffer.append(this.f53328n);
        stringBuffer.append("\r\nFinderUserName:");
        stringBuffer.append(this.f53329o);
        return stringBuffer.toString();
    }
}
