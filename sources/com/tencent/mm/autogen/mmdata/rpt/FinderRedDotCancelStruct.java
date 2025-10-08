package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class FinderRedDotCancelStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f54848d;

    /* renamed from: f, reason: collision with root package name */
    public long f54850f;

    /* renamed from: g, reason: collision with root package name */
    public long f54851g;

    /* renamed from: i, reason: collision with root package name */
    public long f54853i;

    /* renamed from: e, reason: collision with root package name */
    public String f54849e = "";

    /* renamed from: h, reason: collision with root package name */
    public String f54852h = "";

    @Override // ql3.a
    public int g() {
        return 20223;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54848d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54849e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54850f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54851g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54852h);
        stringBuffer.append(",");
        stringBuffer.append(this.f54853i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("CtrType:");
        stringBuffer.append(this.f54848d);
        stringBuffer.append("\r\nTipsId:");
        stringBuffer.append(this.f54849e);
        stringBuffer.append("\r\nRecallTime:");
        stringBuffer.append(this.f54850f);
        stringBuffer.append("\r\nTabType:");
        stringBuffer.append(this.f54851g);
        stringBuffer.append("\r\nRevokeId:");
        stringBuffer.append(this.f54852h);
        stringBuffer.append("\r\nRevokeStatus:");
        stringBuffer.append(this.f54853i);
        return stringBuffer.toString();
    }
}
