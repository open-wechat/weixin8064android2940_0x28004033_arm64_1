package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class WALifeCycleTimeAxisItemStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public long f59033f;

    /* renamed from: h, reason: collision with root package name */
    public long f59035h;

    /* renamed from: j, reason: collision with root package name */
    public long f59037j;

    /* renamed from: k, reason: collision with root package name */
    public long f59038k;

    /* renamed from: d, reason: collision with root package name */
    public String f59031d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f59032e = "";

    /* renamed from: g, reason: collision with root package name */
    public String f59034g = "";

    /* renamed from: i, reason: collision with root package name */
    public String f59036i = "";

    @Override // ql3.a
    public int g() {
        return 19175;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59031d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59032e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59033f);
        stringBuffer.append(",");
        stringBuffer.append(this.f59034g);
        stringBuffer.append(",");
        stringBuffer.append(this.f59035h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59036i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59037j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59038k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("InstanceId:");
        stringBuffer.append(this.f59031d);
        stringBuffer.append("\r\nAppid:");
        stringBuffer.append(this.f59032e);
        stringBuffer.append("\r\nTimeStampInMs:");
        stringBuffer.append(this.f59033f);
        stringBuffer.append("\r\nEventName:");
        stringBuffer.append(this.f59034g);
        stringBuffer.append("\r\nEventType:");
        stringBuffer.append(this.f59035h);
        stringBuffer.append("\r\nParent:");
        stringBuffer.append(this.f59036i);
        stringBuffer.append("\r\nCategory:");
        stringBuffer.append(this.f59037j);
        stringBuffer.append("\r\nOption:");
        stringBuffer.append(this.f59038k);
        return stringBuffer.toString();
    }
}
