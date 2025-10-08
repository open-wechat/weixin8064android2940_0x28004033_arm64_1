package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class WAAppTaskVersionFallBackActionStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f58969d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f58970e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f58971f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f58972g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f58973h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f58974i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f58975j = 0;

    /* renamed from: k, reason: collision with root package name */
    public String f58976k = "";

    /* renamed from: l, reason: collision with root package name */
    public long f58977l = 0;

    /* renamed from: m, reason: collision with root package name */
    public String f58978m = "";

    @Override // ql3.a
    public int g() {
        return 20572;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58969d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58970e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58971f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58972g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58973h);
        stringBuffer.append(",");
        stringBuffer.append(this.f58974i);
        stringBuffer.append(",");
        stringBuffer.append(this.f58975j);
        stringBuffer.append(",");
        stringBuffer.append(this.f58976k);
        stringBuffer.append(",");
        stringBuffer.append(this.f58977l);
        stringBuffer.append(",");
        stringBuffer.append(this.f58978m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Appid:");
        stringBuffer.append(this.f58969d);
        stringBuffer.append("\r\nUsername:");
        stringBuffer.append(this.f58970e);
        stringBuffer.append("\r\nOpenScene:");
        stringBuffer.append(this.f58971f);
        stringBuffer.append("\r\nTargetAppVersion:");
        stringBuffer.append(this.f58972g);
        stringBuffer.append("\r\nLocalAppVersion:");
        stringBuffer.append(this.f58973h);
        stringBuffer.append("\r\nFallbackScene:");
        stringBuffer.append(this.f58974i);
        stringBuffer.append("\r\nWaitTimeInMs:");
        stringBuffer.append(this.f58975j);
        stringBuffer.append("\r\nNetType:");
        stringBuffer.append(this.f58976k);
        stringBuffer.append("\r\nIsWeakNet:");
        stringBuffer.append(this.f58977l);
        stringBuffer.append("\r\nInstanceId:");
        stringBuffer.append(this.f58978m);
        return stringBuffer.toString();
    }
}
