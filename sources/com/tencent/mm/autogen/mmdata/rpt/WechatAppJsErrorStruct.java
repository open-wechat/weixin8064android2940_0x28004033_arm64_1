package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class WechatAppJsErrorStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f60047d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f60048e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f60049f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f60050g = 0;

    /* renamed from: h, reason: collision with root package name */
    public final String f60051h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f60052i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f60053j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f60054k = "";

    /* renamed from: l, reason: collision with root package name */
    public long f60055l = 0;

    /* renamed from: m, reason: collision with root package name */
    public String f60056m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f60057n = "";

    /* renamed from: o, reason: collision with root package name */
    public String f60058o = "";

    /* renamed from: p, reason: collision with root package name */
    public long f60059p = 0;

    /* renamed from: q, reason: collision with root package name */
    public final String f60060q = "";

    /* renamed from: r, reason: collision with root package name */
    public String f60061r = "";

    @Override // ql3.a
    public int g() {
        return 13582;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f60047d);
        stringBuffer.append(",");
        stringBuffer.append(this.f60048e);
        stringBuffer.append(",");
        stringBuffer.append(this.f60049f);
        stringBuffer.append(",");
        stringBuffer.append(this.f60050g);
        stringBuffer.append(",");
        stringBuffer.append(this.f60051h);
        stringBuffer.append(",");
        stringBuffer.append(this.f60052i);
        stringBuffer.append(",");
        stringBuffer.append(this.f60053j);
        stringBuffer.append(",");
        stringBuffer.append(this.f60054k);
        stringBuffer.append(",");
        stringBuffer.append(this.f60055l);
        stringBuffer.append(",");
        stringBuffer.append(this.f60056m);
        stringBuffer.append(",");
        stringBuffer.append(this.f60057n);
        stringBuffer.append(",");
        stringBuffer.append(this.f60058o);
        stringBuffer.append(",");
        stringBuffer.append(this.f60059p);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f60060q);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f60061r);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("appid:");
        stringBuffer.append(this.f60047d);
        stringBuffer.append("\r\nappversion:");
        stringBuffer.append(this.f60048e);
        stringBuffer.append("\r\nappstate:");
        stringBuffer.append(this.f60049f);
        stringBuffer.append("\r\nerrorType:");
        stringBuffer.append(this.f60050g);
        stringBuffer.append("\r\nerrorName:");
        stringBuffer.append(this.f60051h);
        stringBuffer.append("\r\nerrorMessage:");
        stringBuffer.append(this.f60052i);
        stringBuffer.append("\r\nerrorStack:");
        stringBuffer.append(this.f60053j);
        stringBuffer.append("\r\nsdkversion:");
        stringBuffer.append(this.f60054k);
        stringBuffer.append("\r\napptype:");
        stringBuffer.append(this.f60055l);
        stringBuffer.append("\r\nroute:");
        stringBuffer.append(this.f60056m);
        stringBuffer.append("\r\nquery:");
        stringBuffer.append(this.f60057n);
        stringBuffer.append("\r\nsdkupdatetime:");
        stringBuffer.append(this.f60058o);
        stringBuffer.append("\r\nsceneId:");
        stringBuffer.append(this.f60059p);
        stringBuffer.append("\r\nisUnhandledRejection:0\r\nsource:");
        stringBuffer.append(this.f60060q);
        stringBuffer.append("\r\npluginversion:0\r\nnetworkType:");
        stringBuffer.append(this.f60061r);
        return stringBuffer.toString();
    }
}
