package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class finder_page_exposeStruct extends a {

    /* renamed from: g, reason: collision with root package name */
    public int f60203g;

    /* renamed from: m, reason: collision with root package name */
    public long f60209m;

    /* renamed from: d, reason: collision with root package name */
    public String f60200d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f60201e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f60202f = "";

    /* renamed from: h, reason: collision with root package name */
    public String f60204h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f60205i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f60206j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f60207k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f60208l = "";

    @Override // ql3.a
    public int g() {
        return 21874;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f60200d);
        stringBuffer.append(",");
        stringBuffer.append(this.f60201e);
        stringBuffer.append(",");
        stringBuffer.append(this.f60202f);
        stringBuffer.append(",");
        stringBuffer.append(this.f60203g);
        stringBuffer.append(",");
        stringBuffer.append(this.f60204h);
        stringBuffer.append(",");
        stringBuffer.append(this.f60205i);
        stringBuffer.append(",");
        stringBuffer.append(this.f60206j);
        stringBuffer.append(",");
        stringBuffer.append(this.f60207k);
        stringBuffer.append(",");
        stringBuffer.append(this.f60208l);
        stringBuffer.append(",");
        stringBuffer.append(this.f60209m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("sessionid:");
        stringBuffer.append(this.f60200d);
        stringBuffer.append("\r\nfindercontextid:");
        stringBuffer.append(this.f60201e);
        stringBuffer.append("\r\ncommentscene:");
        stringBuffer.append(this.f60202f);
        stringBuffer.append("\r\nevent_code:");
        stringBuffer.append(this.f60203g);
        stringBuffer.append("\r\nevent_time:");
        stringBuffer.append(this.f60204h);
        stringBuffer.append("\r\nfinderusername:");
        stringBuffer.append(this.f60205i);
        stringBuffer.append("\r\nudf_kv:");
        stringBuffer.append(this.f60206j);
        stringBuffer.append("\r\nclicktabcontextid:");
        stringBuffer.append(this.f60207k);
        stringBuffer.append("\r\nref_commentscene:");
        stringBuffer.append(this.f60208l);
        stringBuffer.append("\r\nstayTime:");
        stringBuffer.append(this.f60209m);
        return stringBuffer.toString();
    }
}
