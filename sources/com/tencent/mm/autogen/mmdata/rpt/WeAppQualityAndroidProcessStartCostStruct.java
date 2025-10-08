package com.tencent.mm.autogen.mmdata.rpt;

import fl.q;
import ql3.a;

/* loaded from: classes8.dex */
public final class WeAppQualityAndroidProcessStartCostStruct extends a {

    /* renamed from: g, reason: collision with root package name */
    public q f59482g;

    /* renamed from: d, reason: collision with root package name */
    public String f59479d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f59480e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f59481f = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f59483h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f59484i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f59485j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f59486k = 0;

    /* renamed from: l, reason: collision with root package name */
    public long f59487l = 0;

    /* renamed from: m, reason: collision with root package name */
    public long f59488m = 0;

    @Override // ql3.a
    public int g() {
        return 16898;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59479d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59480e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59481f);
        stringBuffer.append(",");
        q qVar = this.f59482g;
        stringBuffer.append(qVar != null ? qVar.f230916d : -1);
        stringBuffer.append(",");
        stringBuffer.append(this.f59483h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59484i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59485j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59486k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59487l);
        stringBuffer.append(",");
        stringBuffer.append(this.f59488m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("InstanceId:");
        stringBuffer.append(this.f59479d);
        stringBuffer.append("\r\nAppId:");
        stringBuffer.append(this.f59480e);
        stringBuffer.append("\r\nAppVersion:");
        stringBuffer.append(this.f59481f);
        stringBuffer.append("\r\nAppState:");
        stringBuffer.append(this.f59482g);
        stringBuffer.append("\r\nAppType:");
        stringBuffer.append(this.f59483h);
        stringBuffer.append("\r\nCostTimeMs:");
        stringBuffer.append(this.f59484i);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f59485j);
        stringBuffer.append("\r\nStartTimeStampMs:");
        stringBuffer.append(this.f59486k);
        stringBuffer.append("\r\nEndTimeStampMs:");
        stringBuffer.append(this.f59487l);
        stringBuffer.append("\r\nisFromAndroidRecents:");
        stringBuffer.append(this.f59488m);
        return stringBuffer.toString();
    }
}
