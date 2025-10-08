package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes10.dex */
public final class HbSessionReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f55580d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f55581e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f55582f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f55583g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f55584h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f55585i = 0;

    /* renamed from: j, reason: collision with root package name */
    public String f55586j = "";

    /* renamed from: k, reason: collision with root package name */
    public long f55587k = 0;

    @Override // ql3.a
    public int g() {
        return 16724;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55580d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55581e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55582f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55583g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55584h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55585i);
        stringBuffer.append(",");
        stringBuffer.append(this.f55586j);
        stringBuffer.append(",");
        stringBuffer.append(this.f55587k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ActionType:");
        stringBuffer.append(this.f55580d);
        stringBuffer.append("\r\nContent:");
        stringBuffer.append(this.f55581e);
        stringBuffer.append("\r\nChangeAmountTimes:");
        stringBuffer.append(this.f55582f);
        stringBuffer.append("\r\nAddSelfieEmoticonTimes:");
        stringBuffer.append(this.f55583g);
        stringBuffer.append("\r\nAddCustonEmoticonTimes:");
        stringBuffer.append(this.f55584h);
        stringBuffer.append("\r\nAddSelfieEmoticonFormBoardTimes:");
        stringBuffer.append(this.f55585i);
        stringBuffer.append("\r\nEmoticonMd5:");
        stringBuffer.append(this.f55586j);
        stringBuffer.append("\r\nAddShopEmoticonTimes:");
        stringBuffer.append(this.f55587k);
        return stringBuffer.toString();
    }
}
