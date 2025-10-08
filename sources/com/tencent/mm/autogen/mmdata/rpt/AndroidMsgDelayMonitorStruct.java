package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class AndroidMsgDelayMonitorStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f52396d;

    /* renamed from: e, reason: collision with root package name */
    public long f52397e;

    /* renamed from: g, reason: collision with root package name */
    public long f52399g;

    /* renamed from: h, reason: collision with root package name */
    public int f52400h;

    /* renamed from: i, reason: collision with root package name */
    public int f52401i;

    /* renamed from: j, reason: collision with root package name */
    public int f52402j;

    /* renamed from: k, reason: collision with root package name */
    public int f52403k;

    /* renamed from: l, reason: collision with root package name */
    public int f52404l;

    /* renamed from: m, reason: collision with root package name */
    public int f52405m;

    /* renamed from: n, reason: collision with root package name */
    public int f52406n;

    /* renamed from: o, reason: collision with root package name */
    public int f52407o;

    /* renamed from: p, reason: collision with root package name */
    public int f52408p;

    /* renamed from: q, reason: collision with root package name */
    public int f52409q;

    /* renamed from: f, reason: collision with root package name */
    public String f52398f = "";

    /* renamed from: r, reason: collision with root package name */
    public String f52410r = "";

    /* renamed from: s, reason: collision with root package name */
    public String f52411s = "";

    @Override // ql3.a
    public int g() {
        return 28549;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52396d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52397e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52398f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52399g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52400h);
        stringBuffer.append(",");
        stringBuffer.append(this.f52401i);
        stringBuffer.append(",");
        stringBuffer.append(this.f52402j);
        stringBuffer.append(",");
        stringBuffer.append(this.f52403k);
        stringBuffer.append(",");
        stringBuffer.append(this.f52404l);
        stringBuffer.append(",");
        stringBuffer.append(this.f52405m);
        stringBuffer.append(",");
        stringBuffer.append(this.f52406n);
        stringBuffer.append(",");
        stringBuffer.append(this.f52407o);
        stringBuffer.append(",");
        stringBuffer.append(this.f52408p);
        stringBuffer.append(",");
        stringBuffer.append(this.f52409q);
        stringBuffer.append(",");
        stringBuffer.append(this.f52410r);
        stringBuffer.append(",");
        stringBuffer.append(this.f52411s);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("MsgType:");
        stringBuffer.append(this.f52396d);
        stringBuffer.append("\r\nMsgDelaySecond:");
        stringBuffer.append(this.f52397e);
        stringBuffer.append("\r\nMsgTalker:");
        stringBuffer.append(this.f52398f);
        stringBuffer.append("\r\nInnerVersion:");
        stringBuffer.append(this.f52399g);
        stringBuffer.append("\r\nProcessStatus:");
        stringBuffer.append(this.f52400h);
        stringBuffer.append("\r\nFromCurrentProcessMin:");
        stringBuffer.append(this.f52401i);
        stringBuffer.append("\r\nFromLastProcessMin:");
        stringBuffer.append(this.f52402j);
        stringBuffer.append("\r\nFromLastDeepBackgroundMin:");
        stringBuffer.append(this.f52403k);
        stringBuffer.append("\r\nFromLastForegroundMin:");
        stringBuffer.append(this.f52404l);
        stringBuffer.append("\r\nFromLastScreenMin:");
        stringBuffer.append(this.f52405m);
        stringBuffer.append("\r\nFromLastNetworkMin:");
        stringBuffer.append(this.f52406n);
        stringBuffer.append("\r\nFromLastTickMin:");
        stringBuffer.append(this.f52407o);
        stringBuffer.append("\r\nTickRate:");
        stringBuffer.append(this.f52408p);
        stringBuffer.append("\r\nNetworkTickRate:");
        stringBuffer.append(this.f52409q);
        stringBuffer.append("\r\nMsgSvrId:");
        stringBuffer.append(this.f52410r);
        stringBuffer.append("\r\nExtInfo:");
        stringBuffer.append(this.f52411s);
        return stringBuffer.toString();
    }
}
