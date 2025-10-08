package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes11.dex */
public final class Skyline_Dart_Crash_ReporterStruct extends a {

    /* renamed from: n, reason: collision with root package name */
    public long f57513n;

    /* renamed from: d, reason: collision with root package name */
    public String f57503d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f57504e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f57505f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f57506g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f57507h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f57508i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f57509j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f57510k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f57511l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f57512m = "";

    /* renamed from: o, reason: collision with root package name */
    public String f57514o = "";

    @Override // ql3.a
    public int g() {
        return 27412;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57503d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57504e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57505f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57506g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57507h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57508i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57509j);
        stringBuffer.append(",");
        stringBuffer.append(this.f57510k);
        stringBuffer.append(",");
        stringBuffer.append(this.f57511l);
        stringBuffer.append(",");
        stringBuffer.append(this.f57512m);
        stringBuffer.append(",");
        stringBuffer.append(this.f57513n);
        stringBuffer.append(",");
        stringBuffer.append(this.f57514o);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Runtime:");
        stringBuffer.append(this.f57503d);
        stringBuffer.append("\r\nCurrentActivity:");
        stringBuffer.append(this.f57504e);
        stringBuffer.append("\r\nCurrentThread:");
        stringBuffer.append(this.f57505f);
        stringBuffer.append("\r\nExtraCrashMsg:");
        stringBuffer.append(this.f57506g);
        stringBuffer.append("\r\nDeviceParameters:");
        stringBuffer.append(this.f57507h);
        stringBuffer.append("\r\nCustomParameters:");
        stringBuffer.append(this.f57508i);
        stringBuffer.append("\r\nApplicationParameters:");
        stringBuffer.append(this.f57509j);
        stringBuffer.append("\r\nDateTime:");
        stringBuffer.append(this.f57510k);
        stringBuffer.append("\r\nContext:");
        stringBuffer.append(this.f57511l);
        stringBuffer.append("\r\nCrashContent:");
        stringBuffer.append(this.f57512m);
        stringBuffer.append("\r\nKillSelf:");
        stringBuffer.append(this.f57513n);
        stringBuffer.append("\r\nRevision:");
        stringBuffer.append(this.f57514o);
        return stringBuffer.toString();
    }
}
