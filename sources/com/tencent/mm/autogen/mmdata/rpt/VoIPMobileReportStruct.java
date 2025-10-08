package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class VoIPMobileReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f58718d;

    /* renamed from: f, reason: collision with root package name */
    public int f58720f;

    /* renamed from: g, reason: collision with root package name */
    public int f58721g;

    /* renamed from: h, reason: collision with root package name */
    public int f58722h;

    /* renamed from: i, reason: collision with root package name */
    public int f58723i;

    /* renamed from: j, reason: collision with root package name */
    public int f58724j;

    /* renamed from: e, reason: collision with root package name */
    public String f58719e = "";

    /* renamed from: k, reason: collision with root package name */
    public final String f58725k = "";

    @Override // ql3.a
    public int g() {
        return 30377;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58718d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58719e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58720f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58721g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58722h);
        stringBuffer.append(",");
        stringBuffer.append(this.f58723i);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f58724j);
        stringBuffer.append(",");
        stringBuffer.append(this.f58725k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SDKMode:");
        stringBuffer.append(this.f58718d);
        stringBuffer.append("\r\nRoomUin:");
        stringBuffer.append(this.f58719e);
        stringBuffer.append("\r\nRoomType:");
        stringBuffer.append(this.f58720f);
        stringBuffer.append("\r\nRoomRole:");
        stringBuffer.append(this.f58721g);
        stringBuffer.append("\r\nRoomState:");
        stringBuffer.append(this.f58722h);
        stringBuffer.append("\r\nState:");
        stringBuffer.append(this.f58723i);
        stringBuffer.append("\r\nError:0\r\nExtension1:");
        stringBuffer.append(this.f58724j);
        stringBuffer.append("\r\nExtension2:");
        stringBuffer.append(this.f58725k);
        return stringBuffer.toString();
    }
}
