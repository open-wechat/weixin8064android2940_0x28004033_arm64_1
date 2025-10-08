package com.tencent.mm.autogen.mmdata.rpt;

import fl.t;
import ql3.a;

/* loaded from: classes8.dex */
public final class WeAppQualityAppServiceUSageStruct extends a {

    /* renamed from: g, reason: collision with root package name */
    public t f59515g;

    /* renamed from: d, reason: collision with root package name */
    public String f59512d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f59513e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f59514f = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f59516h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f59517i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f59518j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f59519k = 0;

    @Override // ql3.a
    public int g() {
        return 16369;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59512d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59513e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59514f);
        stringBuffer.append(",");
        t tVar = this.f59515g;
        stringBuffer.append(tVar != null ? tVar.f230945d : -1);
        stringBuffer.append(",");
        stringBuffer.append(this.f59516h);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f59517i);
        stringBuffer.append(",0,0,");
        stringBuffer.append(this.f59518j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59519k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("InstanceId:");
        stringBuffer.append(this.f59512d);
        stringBuffer.append("\r\nAppId:");
        stringBuffer.append(this.f59513e);
        stringBuffer.append("\r\nAppVersion:");
        stringBuffer.append(this.f59514f);
        stringBuffer.append("\r\nAppState:");
        stringBuffer.append(this.f59515g);
        stringBuffer.append("\r\nAppType:");
        stringBuffer.append(this.f59516h);
        stringBuffer.append("\r\nCostTimeMs:0\r\nScene:");
        stringBuffer.append(this.f59517i);
        stringBuffer.append("\r\nStartTimeStampMs:0\r\nEndTimeStampMs:0\r\nisPreload:");
        stringBuffer.append(this.f59518j);
        stringBuffer.append("\r\ntype:");
        stringBuffer.append(this.f59519k);
        return stringBuffer.toString();
    }
}
