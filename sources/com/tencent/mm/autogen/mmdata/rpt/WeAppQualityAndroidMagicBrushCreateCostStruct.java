package com.tencent.mm.autogen.mmdata.rpt;

import fl.o;
import ql3.a;

/* loaded from: classes8.dex */
public final class WeAppQualityAndroidMagicBrushCreateCostStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public o f59462f;

    /* renamed from: d, reason: collision with root package name */
    public String f59460d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f59461e = "";

    /* renamed from: g, reason: collision with root package name */
    public long f59463g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f59464h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f59465i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f59466j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f59467k = 0;

    /* renamed from: l, reason: collision with root package name */
    public long f59468l = 0;

    @Override // ql3.a
    public int g() {
        return 17111;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59460d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59461e);
        stringBuffer.append(",");
        o oVar = this.f59462f;
        stringBuffer.append(oVar != null ? oVar.f230896d : -1);
        stringBuffer.append(",");
        stringBuffer.append(this.f59463g);
        stringBuffer.append(",");
        stringBuffer.append(this.f59464h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59465i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59466j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59467k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59468l);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("InstanceId:");
        stringBuffer.append(this.f59460d);
        stringBuffer.append("\r\nAppId:");
        stringBuffer.append(this.f59461e);
        stringBuffer.append("\r\nAppState:");
        stringBuffer.append(this.f59462f);
        stringBuffer.append("\r\nAppType:");
        stringBuffer.append(this.f59463g);
        stringBuffer.append("\r\nCostTimeMs:");
        stringBuffer.append(this.f59464h);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f59465i);
        stringBuffer.append("\r\nStartTimeStampMs:");
        stringBuffer.append(this.f59466j);
        stringBuffer.append("\r\nEndTimeStampMs:");
        stringBuffer.append(this.f59467k);
        stringBuffer.append("\r\nIsPreload:");
        stringBuffer.append(this.f59468l);
        return stringBuffer.toString();
    }
}
