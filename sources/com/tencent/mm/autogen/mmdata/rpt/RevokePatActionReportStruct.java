package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class RevokePatActionReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f57088d;

    /* renamed from: e, reason: collision with root package name */
    public long f57089e;

    /* renamed from: f, reason: collision with root package name */
    public long f57090f;

    /* renamed from: g, reason: collision with root package name */
    public String f57091g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f57092h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f57093i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f57094j = "";

    /* renamed from: k, reason: collision with root package name */
    public int f57095k;

    /* renamed from: l, reason: collision with root package name */
    public int f57096l;

    /* renamed from: m, reason: collision with root package name */
    public int f57097m;

    @Override // ql3.a
    public int g() {
        return 20590;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57088d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57089e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57090f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57091g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57092h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57093i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57094j);
        stringBuffer.append(",");
        stringBuffer.append(this.f57095k);
        stringBuffer.append(",");
        stringBuffer.append(this.f57096l);
        stringBuffer.append(",");
        stringBuffer.append(this.f57097m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Scene:");
        stringBuffer.append(this.f57088d);
        stringBuffer.append("\r\nPatTime:");
        stringBuffer.append(this.f57089e);
        stringBuffer.append("\r\nRevokeTime:");
        stringBuffer.append(this.f57090f);
        stringBuffer.append("\r\nUserName:");
        stringBuffer.append(this.f57091g);
        stringBuffer.append("\r\nPattedUserName:");
        stringBuffer.append(this.f57092h);
        stringBuffer.append("\r\nPatSuffix:");
        stringBuffer.append(this.f57093i);
        stringBuffer.append("\r\nChatRoomName:");
        stringBuffer.append(this.f57094j);
        stringBuffer.append("\r\nRevokeMethod:");
        stringBuffer.append(this.f57095k);
        stringBuffer.append("\r\nIsSuccess:");
        stringBuffer.append(this.f57096l);
        stringBuffer.append("\r\nRevokeAction:");
        stringBuffer.append(this.f57097m);
        return stringBuffer.toString();
    }
}
