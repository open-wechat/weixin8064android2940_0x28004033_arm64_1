package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class FinderLivePlayFeedEntranceLogStruct extends a {

    /* renamed from: h, reason: collision with root package name */
    public long f54455h;

    /* renamed from: i, reason: collision with root package name */
    public long f54456i;

    /* renamed from: k, reason: collision with root package name */
    public long f54458k;

    /* renamed from: l, reason: collision with root package name */
    public long f54459l;

    /* renamed from: p, reason: collision with root package name */
    public long f54463p;

    /* renamed from: d, reason: collision with root package name */
    public String f54451d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f54452e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f54453f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f54454g = "";

    /* renamed from: j, reason: collision with root package name */
    public String f54457j = "";

    /* renamed from: m, reason: collision with root package name */
    public String f54460m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f54461n = "";

    /* renamed from: o, reason: collision with root package name */
    public String f54462o = "";

    /* renamed from: q, reason: collision with root package name */
    public final String f54464q = "";

    /* renamed from: r, reason: collision with root package name */
    public final String f54465r = "";

    @Override // ql3.a
    public int g() {
        return 22648;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54451d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54452e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54453f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54454g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54455h);
        stringBuffer.append(",");
        stringBuffer.append(this.f54456i);
        stringBuffer.append(",");
        stringBuffer.append(this.f54457j);
        stringBuffer.append(",");
        stringBuffer.append(this.f54458k);
        stringBuffer.append(",");
        stringBuffer.append(this.f54459l);
        stringBuffer.append(",");
        stringBuffer.append(this.f54460m);
        stringBuffer.append(",");
        stringBuffer.append(this.f54461n);
        stringBuffer.append(",");
        stringBuffer.append(this.f54462o);
        stringBuffer.append(",");
        stringBuffer.append(this.f54463p);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f54464q);
        stringBuffer.append(",");
        stringBuffer.append(this.f54465r);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("UserName:");
        stringBuffer.append(this.f54451d);
        stringBuffer.append("\r\nLiveID:");
        stringBuffer.append(this.f54452e);
        stringBuffer.append("\r\nFeedID:");
        stringBuffer.append(this.f54453f);
        stringBuffer.append("\r\nsessionid:");
        stringBuffer.append(this.f54454g);
        stringBuffer.append("\r\nActionTS:");
        stringBuffer.append(this.f54455h);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f54456i);
        stringBuffer.append("\r\nCommentScene:");
        stringBuffer.append(this.f54457j);
        stringBuffer.append("\r\nindex:");
        stringBuffer.append(this.f54458k);
        stringBuffer.append("\r\nEnterStatus:");
        stringBuffer.append(this.f54459l);
        stringBuffer.append("\r\nContextId:");
        stringBuffer.append(this.f54460m);
        stringBuffer.append("\r\nClickTabContextId:");
        stringBuffer.append(this.f54461n);
        stringBuffer.append("\r\nSessionBuffer:");
        stringBuffer.append(this.f54462o);
        stringBuffer.append("\r\nOnlineNum:");
        stringBuffer.append(this.f54463p);
        stringBuffer.append("\r\nEnterSessionId:0\r\nchnl_extra:");
        stringBuffer.append(this.f54464q);
        stringBuffer.append("\r\nClickSubTabContextId:");
        stringBuffer.append(this.f54465r);
        return stringBuffer.toString();
    }
}
