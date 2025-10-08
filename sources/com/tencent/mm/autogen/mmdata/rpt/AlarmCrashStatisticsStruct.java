package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes11.dex */
public final class AlarmCrashStatisticsStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f52377d;

    /* renamed from: e, reason: collision with root package name */
    public String f52378e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f52379f = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f52380g = "";

    @Override // ql3.a
    public int g() {
        return 19574;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52377d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52378e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52379f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52380g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Requestcode:");
        stringBuffer.append(this.f52377d);
        stringBuffer.append("\r\nProcessName:");
        stringBuffer.append(this.f52378e);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f52379f);
        stringBuffer.append("\r\nStack:");
        stringBuffer.append(this.f52380g);
        return stringBuffer.toString();
    }
}
