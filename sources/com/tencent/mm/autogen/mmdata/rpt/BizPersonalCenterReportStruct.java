package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class BizPersonalCenterReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f52705d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f52706e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f52707f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f52708g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f52709h;

    /* renamed from: i, reason: collision with root package name */
    public long f52710i;

    /* renamed from: j, reason: collision with root package name */
    public long f52711j;

    /* renamed from: k, reason: collision with root package name */
    public long f52712k;

    @Override // ql3.a
    public int g() {
        return 27213;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52705d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52706e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52707f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52708g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52709h);
        stringBuffer.append(",");
        stringBuffer.append(this.f52710i);
        stringBuffer.append(",");
        stringBuffer.append(this.f52711j);
        stringBuffer.append(",");
        stringBuffer.append(this.f52712k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("actionType:");
        stringBuffer.append(this.f52705d);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f52706e);
        stringBuffer.append("\r\nsessionId:");
        stringBuffer.append(this.f52707f);
        stringBuffer.append("\r\nRedPointNum:");
        stringBuffer.append(this.f52708g);
        stringBuffer.append("\r\nBizuin:");
        stringBuffer.append(this.f52709h);
        stringBuffer.append("\r\nisGuardianMode:");
        stringBuffer.append(this.f52710i);
        stringBuffer.append("\r\nhasSmallPoint:");
        stringBuffer.append(this.f52711j);
        stringBuffer.append("\r\nenterSessionId:");
        stringBuffer.append(this.f52712k);
        return stringBuffer.toString();
    }
}
