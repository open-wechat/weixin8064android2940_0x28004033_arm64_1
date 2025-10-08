package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class MessageSecurityInterceptStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f56296d;

    /* renamed from: e, reason: collision with root package name */
    public long f56297e;

    /* renamed from: f, reason: collision with root package name */
    public long f56298f;

    /* renamed from: g, reason: collision with root package name */
    public long f56299g;

    /* renamed from: h, reason: collision with root package name */
    public long f56300h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f56301i = 0;

    @Override // ql3.a
    public int g() {
        return 18712;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56296d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56297e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56298f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56299g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56300h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56301i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Scene:");
        stringBuffer.append(this.f56296d);
        stringBuffer.append("\r\nSelfSendMsg:");
        stringBuffer.append(this.f56297e);
        stringBuffer.append("\r\nMsgId:");
        stringBuffer.append(this.f56298f);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f56299g);
        stringBuffer.append("\r\nCopyLen:");
        stringBuffer.append(this.f56300h);
        stringBuffer.append("\r\nType:");
        stringBuffer.append(this.f56301i);
        return stringBuffer.toString();
    }
}
