package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes11.dex */
public final class FlutterCrashReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f55299d;

    /* renamed from: g, reason: collision with root package name */
    public long f55302g;

    /* renamed from: i, reason: collision with root package name */
    public long f55304i;

    /* renamed from: j, reason: collision with root package name */
    public long f55305j;

    /* renamed from: e, reason: collision with root package name */
    public String f55300e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f55301f = "";

    /* renamed from: h, reason: collision with root package name */
    public String f55303h = "";

    /* renamed from: k, reason: collision with root package name */
    public String f55306k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f55307l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f55308m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f55309n = "";

    /* renamed from: o, reason: collision with root package name */
    public String f55310o = "";

    @Override // ql3.a
    public int g() {
        return 29367;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55299d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55300e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55301f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55302g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55303h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55304i);
        stringBuffer.append(",");
        stringBuffer.append(this.f55305j);
        stringBuffer.append(",");
        stringBuffer.append(this.f55306k);
        stringBuffer.append(",");
        stringBuffer.append(this.f55307l);
        stringBuffer.append(",");
        stringBuffer.append(this.f55308m);
        stringBuffer.append(",");
        stringBuffer.append(this.f55309n);
        stringBuffer.append(",");
        stringBuffer.append(this.f55310o);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("killSelf:");
        stringBuffer.append(this.f55299d);
        stringBuffer.append("\r\nerror:");
        stringBuffer.append(this.f55300e);
        stringBuffer.append("\r\nstackTrace:");
        stringBuffer.append(this.f55301f);
        stringBuffer.append("\r\ncrashTime:");
        stringBuffer.append(this.f55302g);
        stringBuffer.append("\r\npluginName:");
        stringBuffer.append(this.f55303h);
        stringBuffer.append("\r\ntimeSinceEngineCreate:");
        stringBuffer.append(this.f55304i);
        stringBuffer.append("\r\ntimeSinceAppStart:");
        stringBuffer.append(this.f55305j);
        stringBuffer.append("\r\nflutter_revision:");
        stringBuffer.append(this.f55306k);
        stringBuffer.append("\r\nwidgetInformation:");
        stringBuffer.append(this.f55307l);
        stringBuffer.append("\r\nlastBuildWidget:");
        stringBuffer.append(this.f55308m);
        stringBuffer.append("\r\nlastSetStateStack:");
        stringBuffer.append(this.f55309n);
        stringBuffer.append("\r\nrev:");
        stringBuffer.append(this.f55310o);
        return stringBuffer.toString();
    }
}
