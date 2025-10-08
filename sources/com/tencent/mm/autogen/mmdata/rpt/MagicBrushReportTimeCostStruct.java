package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class MagicBrushReportTimeCostStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public long f56200f;

    /* renamed from: g, reason: collision with root package name */
    public long f56201g;

    /* renamed from: i, reason: collision with root package name */
    public long f56203i;

    /* renamed from: d, reason: collision with root package name */
    public String f56198d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f56199e = "";

    /* renamed from: h, reason: collision with root package name */
    public String f56202h = "";

    @Override // ql3.a
    public int g() {
        return 26777;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56198d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56199e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56200f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56201g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56202h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56203i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionID:");
        stringBuffer.append(this.f56198d);
        stringBuffer.append("\r\nBizName:");
        stringBuffer.append(this.f56199e);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f56200f);
        stringBuffer.append("\r\nCostTime:");
        stringBuffer.append(this.f56201g);
        stringBuffer.append("\r\nExtras:");
        stringBuffer.append(this.f56202h);
        stringBuffer.append("\r\nAppStatus:");
        stringBuffer.append(this.f56203i);
        return stringBuffer.toString();
    }
}
