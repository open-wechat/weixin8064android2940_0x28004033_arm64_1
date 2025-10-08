package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes10.dex */
public final class TextStatePublishExtInfoSizeStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f58219d;

    /* renamed from: e, reason: collision with root package name */
    public long f58220e;

    /* renamed from: f, reason: collision with root package name */
    public String f58221f = "";

    /* renamed from: g, reason: collision with root package name */
    public long f58222g;

    /* renamed from: h, reason: collision with root package name */
    public long f58223h;

    @Override // ql3.a
    public int g() {
        return 29359;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58219d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58220e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58221f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58222g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58223h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ExtInfoOriginalSize:");
        stringBuffer.append(this.f58219d);
        stringBuffer.append("\r\nExtInfoFinallSize:");
        stringBuffer.append(this.f58220e);
        stringBuffer.append("\r\nStatusJumpInfoType:");
        stringBuffer.append(this.f58221f);
        stringBuffer.append("\r\nFooterBusiBufSize:");
        stringBuffer.append(this.f58222g);
        stringBuffer.append("\r\nJumpInfoBusiBufSize:");
        stringBuffer.append(this.f58223h);
        return stringBuffer.toString();
    }
}
