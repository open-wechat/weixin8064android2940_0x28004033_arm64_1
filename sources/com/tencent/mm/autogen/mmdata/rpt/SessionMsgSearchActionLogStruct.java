package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class SessionMsgSearchActionLogStruct extends a {

    /* renamed from: g, reason: collision with root package name */
    public long f57369g;

    /* renamed from: h, reason: collision with root package name */
    public long f57370h;

    /* renamed from: j, reason: collision with root package name */
    public long f57372j;

    /* renamed from: k, reason: collision with root package name */
    public long f57373k;

    /* renamed from: l, reason: collision with root package name */
    public long f57374l;

    /* renamed from: m, reason: collision with root package name */
    public long f57375m;

    /* renamed from: n, reason: collision with root package name */
    public long f57376n;

    /* renamed from: p, reason: collision with root package name */
    public long f57378p;

    /* renamed from: q, reason: collision with root package name */
    public long f57379q;

    /* renamed from: s, reason: collision with root package name */
    public long f57381s;

    /* renamed from: t, reason: collision with root package name */
    public long f57382t;

    /* renamed from: u, reason: collision with root package name */
    public long f57383u;

    /* renamed from: d, reason: collision with root package name */
    public String f57366d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f57367e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f57368f = 0;

    /* renamed from: i, reason: collision with root package name */
    public String f57371i = "";

    /* renamed from: o, reason: collision with root package name */
    public String f57377o = "";

    /* renamed from: r, reason: collision with root package name */
    public long f57380r = 0;

    @Override // ql3.a
    public int g() {
        return 25884;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57366d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57367e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57368f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57369g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57370h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57371i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57372j);
        stringBuffer.append(",");
        stringBuffer.append(this.f57373k);
        stringBuffer.append(",");
        stringBuffer.append(this.f57374l);
        stringBuffer.append(",");
        stringBuffer.append(this.f57375m);
        stringBuffer.append(",");
        stringBuffer.append(this.f57376n);
        stringBuffer.append(",");
        stringBuffer.append(this.f57377o);
        stringBuffer.append(",");
        stringBuffer.append(this.f57378p);
        stringBuffer.append(",");
        stringBuffer.append(this.f57379q);
        stringBuffer.append(",");
        stringBuffer.append(this.f57380r);
        stringBuffer.append(",");
        stringBuffer.append(this.f57381s);
        stringBuffer.append(",");
        stringBuffer.append(this.f57382t);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f57383u);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("sessionid:");
        stringBuffer.append(this.f57366d);
        stringBuffer.append("\r\nsearchsessionid:");
        stringBuffer.append(this.f57367e);
        stringBuffer.append("\r\naction:");
        stringBuffer.append(this.f57368f);
        stringBuffer.append("\r\ntab:");
        stringBuffer.append(this.f57369g);
        stringBuffer.append("\r\nmsgtype:");
        stringBuffer.append(this.f57370h);
        stringBuffer.append("\r\nquery:");
        stringBuffer.append(this.f57371i);
        stringBuffer.append("\r\nsearchcost:");
        stringBuffer.append(this.f57372j);
        stringBuffer.append("\r\nsub_tab:");
        stringBuffer.append(this.f57373k);
        stringBuffer.append("\r\nIfImageDone:");
        stringBuffer.append(this.f57374l);
        stringBuffer.append("\r\nIfAllImageDone:");
        stringBuffer.append(this.f57375m);
        stringBuffer.append("\r\nresultCnt:");
        stringBuffer.append(this.f57376n);
        stringBuffer.append("\r\nusername:");
        stringBuffer.append(this.f57377o);
        stringBuffer.append("\r\nloadingcost:");
        stringBuffer.append(this.f57378p);
        stringBuffer.append("\r\nimagecnt:");
        stringBuffer.append(this.f57379q);
        stringBuffer.append("\r\nImageIdentify:");
        stringBuffer.append(this.f57380r);
        stringBuffer.append("\r\nclickPosition:");
        stringBuffer.append(this.f57381s);
        stringBuffer.append("\r\nclickPositionSameType:");
        stringBuffer.append(this.f57382t);
        stringBuffer.append("\r\nfindercnt:0\r\nverticalSearchEntrance:");
        stringBuffer.append(this.f57383u);
        return stringBuffer.toString();
    }
}
