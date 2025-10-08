package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes2.dex */
public final class FinderExtClinkExposeStruct extends a {

    /* renamed from: h, reason: collision with root package name */
    public long f53907h;

    /* renamed from: i, reason: collision with root package name */
    public long f53908i;

    /* renamed from: l, reason: collision with root package name */
    public long f53911l;

    /* renamed from: d, reason: collision with root package name */
    public String f53903d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f53904e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f53905f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f53906g = "";

    /* renamed from: j, reason: collision with root package name */
    public final String f53909j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f53910k = "";

    /* renamed from: m, reason: collision with root package name */
    public String f53912m = "";

    @Override // ql3.a
    public int g() {
        return 21464;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53903d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53904e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53905f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53906g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53907h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53908i);
        stringBuffer.append(",");
        stringBuffer.append(this.f53909j);
        stringBuffer.append(",");
        stringBuffer.append(this.f53910k);
        stringBuffer.append(",");
        stringBuffer.append(this.f53911l);
        stringBuffer.append(",");
        stringBuffer.append(this.f53912m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Feedid:");
        stringBuffer.append(this.f53903d);
        stringBuffer.append("\r\nSessionId:");
        stringBuffer.append(this.f53904e);
        stringBuffer.append("\r\nContextid:");
        stringBuffer.append(this.f53905f);
        stringBuffer.append("\r\nUrl:");
        stringBuffer.append(this.f53906g);
        stringBuffer.append("\r\nUrlType:");
        stringBuffer.append(this.f53907h);
        stringBuffer.append("\r\nActionType:");
        stringBuffer.append(this.f53908i);
        stringBuffer.append("\r\nMiniAppId:");
        stringBuffer.append(this.f53909j);
        stringBuffer.append("\r\nclicktabcontextid:");
        stringBuffer.append(this.f53910k);
        stringBuffer.append("\r\ncommentscene:");
        stringBuffer.append(this.f53911l);
        stringBuffer.append("\r\nsessionBuffer:");
        stringBuffer.append(this.f53912m);
        return stringBuffer.toString();
    }
}
