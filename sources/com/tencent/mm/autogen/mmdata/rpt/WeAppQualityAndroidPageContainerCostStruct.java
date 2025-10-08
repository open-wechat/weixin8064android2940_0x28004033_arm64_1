package com.tencent.mm.autogen.mmdata.rpt;

import fl.p;
import ql3.a;

/* loaded from: classes8.dex */
public final class WeAppQualityAndroidPageContainerCostStruct extends a {

    /* renamed from: g, reason: collision with root package name */
    public p f59472g;

    /* renamed from: d, reason: collision with root package name */
    public String f59469d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f59470e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f59471f = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f59473h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f59474i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f59475j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f59476k = 0;

    /* renamed from: l, reason: collision with root package name */
    public long f59477l = 0;

    /* renamed from: m, reason: collision with root package name */
    public long f59478m = 0;

    @Override // ql3.a
    public int g() {
        return 16895;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59469d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59470e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59471f);
        stringBuffer.append(",");
        p pVar = this.f59472g;
        stringBuffer.append(pVar != null ? pVar.f230905d : -1);
        stringBuffer.append(",");
        stringBuffer.append(this.f59473h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59474i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59475j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59476k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59477l);
        stringBuffer.append(",");
        stringBuffer.append(this.f59478m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("InstanceId:");
        stringBuffer.append(this.f59469d);
        stringBuffer.append("\r\nAppId:");
        stringBuffer.append(this.f59470e);
        stringBuffer.append("\r\nAppVersion:");
        stringBuffer.append(this.f59471f);
        stringBuffer.append("\r\nAppState:");
        stringBuffer.append(this.f59472g);
        stringBuffer.append("\r\nAppType:");
        stringBuffer.append(this.f59473h);
        stringBuffer.append("\r\nCostTimeMs:");
        stringBuffer.append(this.f59474i);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f59475j);
        stringBuffer.append("\r\nStartTimeStampMs:");
        stringBuffer.append(this.f59476k);
        stringBuffer.append("\r\nEndTimeStampMs:");
        stringBuffer.append(this.f59477l);
        stringBuffer.append("\r\ntype:");
        stringBuffer.append(this.f59478m);
        return stringBuffer.toString();
    }
}
