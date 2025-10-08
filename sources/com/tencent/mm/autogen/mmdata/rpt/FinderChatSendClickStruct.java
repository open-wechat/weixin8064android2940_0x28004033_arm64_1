package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class FinderChatSendClickStruct extends a {

    /* renamed from: g, reason: collision with root package name */
    public long f53783g;

    /* renamed from: h, reason: collision with root package name */
    public long f53784h;

    /* renamed from: k, reason: collision with root package name */
    public long f53787k;

    /* renamed from: l, reason: collision with root package name */
    public long f53788l;

    /* renamed from: d, reason: collision with root package name */
    public String f53780d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f53781e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f53782f = "";

    /* renamed from: i, reason: collision with root package name */
    public String f53785i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f53786j = "";

    @Override // ql3.a
    public int g() {
        return 20671;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53780d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53781e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53782f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53783g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53784h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53785i);
        stringBuffer.append(",");
        stringBuffer.append(this.f53786j);
        stringBuffer.append(",");
        stringBuffer.append(this.f53787k);
        stringBuffer.append(",");
        stringBuffer.append(this.f53788l);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("finderUsername:");
        stringBuffer.append(this.f53780d);
        stringBuffer.append("\r\ntoUsername:");
        stringBuffer.append(this.f53781e);
        stringBuffer.append("\r\ntoFinderUsername:");
        stringBuffer.append(this.f53782f);
        stringBuffer.append("\r\naction:");
        stringBuffer.append(this.f53783g);
        stringBuffer.append("\r\nresult:");
        stringBuffer.append(this.f53784h);
        stringBuffer.append("\r\nsessionid:");
        stringBuffer.append(this.f53785i);
        stringBuffer.append("\r\nclicktabcontextid:");
        stringBuffer.append(this.f53786j);
        stringBuffer.append("\r\nclickScene:");
        stringBuffer.append(this.f53787k);
        stringBuffer.append("\r\nchatType:");
        stringBuffer.append(this.f53788l);
        return stringBuffer.toString();
    }
}
