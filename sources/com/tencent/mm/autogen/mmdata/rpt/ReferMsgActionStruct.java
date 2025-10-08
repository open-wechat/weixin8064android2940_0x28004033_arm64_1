package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes15.dex */
public final class ReferMsgActionStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f57022d;

    /* renamed from: e, reason: collision with root package name */
    public long f57023e;

    /* renamed from: f, reason: collision with root package name */
    public long f57024f;

    /* renamed from: h, reason: collision with root package name */
    public long f57026h;

    /* renamed from: j, reason: collision with root package name */
    public long f57028j;

    /* renamed from: k, reason: collision with root package name */
    public long f57029k;

    /* renamed from: l, reason: collision with root package name */
    public long f57030l;

    /* renamed from: m, reason: collision with root package name */
    public long f57031m;

    /* renamed from: n, reason: collision with root package name */
    public long f57032n;

    /* renamed from: o, reason: collision with root package name */
    public long f57033o;

    /* renamed from: g, reason: collision with root package name */
    public long f57025g = 0;

    /* renamed from: i, reason: collision with root package name */
    public String f57027i = "";

    @Override // ql3.a
    public int g() {
        return 18754;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57022d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57023e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57024f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57025g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57026h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57027i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57028j);
        stringBuffer.append(",");
        stringBuffer.append(this.f57029k);
        stringBuffer.append(",");
        stringBuffer.append(this.f57030l);
        stringBuffer.append(",");
        stringBuffer.append(this.f57031m);
        stringBuffer.append(",");
        stringBuffer.append(this.f57032n);
        stringBuffer.append(",");
        stringBuffer.append(this.f57033o);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("action:");
        stringBuffer.append(this.f57022d);
        stringBuffer.append("\r\nmsgid:");
        stringBuffer.append(this.f57023e);
        stringBuffer.append("\r\nmsgType:");
        stringBuffer.append(this.f57024f);
        stringBuffer.append("\r\nappMsgType:");
        stringBuffer.append(this.f57025g);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f57026h);
        stringBuffer.append("\r\nchat_name:");
        stringBuffer.append(this.f57027i);
        stringBuffer.append("\r\nref_source:");
        stringBuffer.append(this.f57028j);
        stringBuffer.append("\r\nref_range:");
        stringBuffer.append(this.f57029k);
        stringBuffer.append("\r\nsendMsgid:");
        stringBuffer.append(this.f57030l);
        stringBuffer.append("\r\nsendMsgType:");
        stringBuffer.append(this.f57031m);
        stringBuffer.append("\r\nsendAppMsgType:");
        stringBuffer.append(this.f57032n);
        stringBuffer.append("\r\nref_occasion:");
        stringBuffer.append(this.f57033o);
        return stringBuffer.toString();
    }
}
