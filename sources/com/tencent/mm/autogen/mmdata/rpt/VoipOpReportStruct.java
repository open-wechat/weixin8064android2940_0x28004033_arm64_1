package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class VoipOpReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f58867d;

    /* renamed from: e, reason: collision with root package name */
    public int f58868e;

    /* renamed from: f, reason: collision with root package name */
    public int f58869f;

    /* renamed from: g, reason: collision with root package name */
    public int f58870g;

    /* renamed from: h, reason: collision with root package name */
    public int f58871h;

    /* renamed from: i, reason: collision with root package name */
    public int f58872i;

    /* renamed from: j, reason: collision with root package name */
    public int f58873j;

    /* renamed from: k, reason: collision with root package name */
    public int f58874k;

    /* renamed from: l, reason: collision with root package name */
    public int f58875l;

    /* renamed from: m, reason: collision with root package name */
    public int f58876m;

    /* renamed from: n, reason: collision with root package name */
    public int f58877n;

    /* renamed from: o, reason: collision with root package name */
    public int f58878o;

    /* renamed from: p, reason: collision with root package name */
    public int f58879p;

    @Override // ql3.a
    public int g() {
        return 25091;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58867d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58868e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58869f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58870g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58871h);
        stringBuffer.append(",");
        stringBuffer.append(this.f58872i);
        stringBuffer.append(",");
        stringBuffer.append(this.f58873j);
        stringBuffer.append(",");
        stringBuffer.append(this.f58874k);
        stringBuffer.append(",");
        stringBuffer.append(this.f58875l);
        stringBuffer.append(",");
        stringBuffer.append(this.f58876m);
        stringBuffer.append(",");
        stringBuffer.append(this.f58877n);
        stringBuffer.append(",");
        stringBuffer.append(this.f58878o);
        stringBuffer.append(",");
        stringBuffer.append(this.f58879p);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("TotalTime:");
        stringBuffer.append(this.f58867d);
        stringBuffer.append("\r\nEnterFullScreenTimes:");
        stringBuffer.append(this.f58868e);
        stringBuffer.append("\r\nEnterFullScreenTotalTime:");
        stringBuffer.append(this.f58869f);
        stringBuffer.append("\r\nEnterMiniScreenTimes:");
        stringBuffer.append(this.f58870g);
        stringBuffer.append("\r\nEnterMiniScreenTotalTime:");
        stringBuffer.append(this.f58871h);
        stringBuffer.append("\r\nRotateDevice0Times:");
        stringBuffer.append(this.f58872i);
        stringBuffer.append("\r\nRotateDevice90TImes:");
        stringBuffer.append(this.f58873j);
        stringBuffer.append("\r\nRotateDevice180Times:");
        stringBuffer.append(this.f58874k);
        stringBuffer.append("\r\nRotateDevice270Times:");
        stringBuffer.append(this.f58875l);
        stringBuffer.append("\r\nRotateDevice0TotalTimes:");
        stringBuffer.append(this.f58876m);
        stringBuffer.append("\r\nRotateDevice90TotalTimes:");
        stringBuffer.append(this.f58877n);
        stringBuffer.append("\r\nRotateDevice180TotalTimes:");
        stringBuffer.append(this.f58878o);
        stringBuffer.append("\r\nRotateDevice270TotalTimes:");
        stringBuffer.append(this.f58879p);
        return stringBuffer.toString();
    }
}
