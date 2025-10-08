package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes11.dex */
public final class FlutterExceptionReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f55340d;

    /* renamed from: g, reason: collision with root package name */
    public long f55343g;

    /* renamed from: i, reason: collision with root package name */
    public long f55345i;

    /* renamed from: j, reason: collision with root package name */
    public long f55346j;

    /* renamed from: e, reason: collision with root package name */
    public String f55341e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f55342f = "";

    /* renamed from: h, reason: collision with root package name */
    public String f55344h = "";

    /* renamed from: k, reason: collision with root package name */
    public String f55347k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f55348l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f55349m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f55350n = "";

    /* renamed from: o, reason: collision with root package name */
    public String f55351o = "";

    /* renamed from: p, reason: collision with root package name */
    public final String f55352p = "";

    @Override // ql3.a
    public int g() {
        return 36290;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55340d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55341e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55342f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55343g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55344h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55345i);
        stringBuffer.append(",");
        stringBuffer.append(this.f55346j);
        stringBuffer.append(",");
        stringBuffer.append(this.f55347k);
        stringBuffer.append(",");
        stringBuffer.append(this.f55348l);
        stringBuffer.append(",");
        stringBuffer.append(this.f55349m);
        stringBuffer.append(",");
        stringBuffer.append(this.f55350n);
        stringBuffer.append(",");
        stringBuffer.append(this.f55351o);
        stringBuffer.append(",");
        stringBuffer.append(this.f55352p);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("killSelf:");
        stringBuffer.append(this.f55340d);
        stringBuffer.append("\r\nerror:");
        stringBuffer.append(this.f55341e);
        stringBuffer.append("\r\nstackTrace:");
        stringBuffer.append(this.f55342f);
        stringBuffer.append("\r\ncrashTime:");
        stringBuffer.append(this.f55343g);
        stringBuffer.append("\r\npluginName:");
        stringBuffer.append(this.f55344h);
        stringBuffer.append("\r\ntimeSinceEngineCreate:");
        stringBuffer.append(this.f55345i);
        stringBuffer.append("\r\ntimeSinceAppStart:");
        stringBuffer.append(this.f55346j);
        stringBuffer.append("\r\nflutter_revision:");
        stringBuffer.append(this.f55347k);
        stringBuffer.append("\r\nwidgetInformation:");
        stringBuffer.append(this.f55348l);
        stringBuffer.append("\r\nlastBuildWidget:");
        stringBuffer.append(this.f55349m);
        stringBuffer.append("\r\nlastSetStateStack:");
        stringBuffer.append(this.f55350n);
        stringBuffer.append("\r\nrev:");
        stringBuffer.append(this.f55351o);
        stringBuffer.append("\r\nwechatImage:");
        stringBuffer.append(this.f55352p);
        return stringBuffer.toString();
    }
}
