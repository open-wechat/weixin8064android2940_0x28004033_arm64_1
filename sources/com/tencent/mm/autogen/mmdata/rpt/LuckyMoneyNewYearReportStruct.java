package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes10.dex */
public final class LuckyMoneyNewYearReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f55870d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f55871e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f55872f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f55873g = 0;

    /* renamed from: h, reason: collision with root package name */
    public String f55874h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f55875i = "";

    /* renamed from: j, reason: collision with root package name */
    public int f55876j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f55877k = 0;

    @Override // ql3.a
    public int g() {
        return 13079;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55870d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55871e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55872f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55873g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55874h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55875i);
        stringBuffer.append(",");
        stringBuffer.append(this.f55876j);
        stringBuffer.append(",");
        stringBuffer.append(this.f55877k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Action:");
        stringBuffer.append(this.f55870d);
        stringBuffer.append("\r\nsceneUI:");
        stringBuffer.append(this.f55871e);
        stringBuffer.append("\r\nplayTime:");
        stringBuffer.append(this.f55872f);
        stringBuffer.append("\r\namount:");
        stringBuffer.append(this.f55873g);
        stringBuffer.append("\r\nsessionid:");
        stringBuffer.append(this.f55874h);
        stringBuffer.append("\r\nflistid:");
        stringBuffer.append(this.f55875i);
        stringBuffer.append("\r\nhbstatus:");
        stringBuffer.append(this.f55876j);
        stringBuffer.append("\r\nbarrageCount:");
        stringBuffer.append(this.f55877k);
        return stringBuffer.toString();
    }
}
