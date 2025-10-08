package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class GroupUpgradeResultStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f55566d;

    /* renamed from: e, reason: collision with root package name */
    public long f55567e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f55568f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f55569g = 0;

    /* renamed from: h, reason: collision with root package name */
    public String f55570h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f55571i = "";

    @Override // ql3.a
    public int g() {
        return 19451;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55566d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55567e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55568f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55569g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55570h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55571i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("RecomdSuccess:");
        stringBuffer.append(this.f55566d);
        stringBuffer.append("\r\nRecomdFail:");
        stringBuffer.append(this.f55567e);
        stringBuffer.append("\r\notherSuccess:");
        stringBuffer.append(this.f55568f);
        stringBuffer.append("\r\notherFail:");
        stringBuffer.append(this.f55569g);
        stringBuffer.append("\r\nsucRoomList:");
        stringBuffer.append(this.f55570h);
        stringBuffer.append("\r\nticketId:");
        stringBuffer.append(this.f55571i);
        return stringBuffer.toString();
    }
}
