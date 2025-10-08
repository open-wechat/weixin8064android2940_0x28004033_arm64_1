package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes10.dex */
public final class WCPayF2FVoicePushReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f59159d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f59160e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f59161f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f59162g = 0;

    /* renamed from: h, reason: collision with root package name */
    public String f59163h = "";

    /* renamed from: i, reason: collision with root package name */
    public long f59164i = 0;

    /* renamed from: j, reason: collision with root package name */
    public String f59165j = "";

    /* renamed from: k, reason: collision with root package name */
    public long f59166k = 0;

    @Override // ql3.a
    public int g() {
        return 14404;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59159d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59160e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59161f);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f59162g);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f59163h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59164i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59165j);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f59166k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Scene:");
        stringBuffer.append(this.f59159d);
        stringBuffer.append("\r\nBiilNo:");
        stringBuffer.append(this.f59160e);
        stringBuffer.append("\r\nfailReason:");
        stringBuffer.append(this.f59161f);
        stringBuffer.append("\r\nplayerErrCode:0\r\ntype:");
        stringBuffer.append(this.f59162g);
        stringBuffer.append("\r\nretCode:0\r\ncontent:");
        stringBuffer.append(this.f59163h);
        stringBuffer.append("\r\namount:");
        stringBuffer.append(this.f59164i);
        stringBuffer.append("\r\npackId:");
        stringBuffer.append(this.f59165j);
        stringBuffer.append("\r\nversionId:0\r\nsessionType:");
        stringBuffer.append(this.f59166k);
        return stringBuffer.toString();
    }
}
