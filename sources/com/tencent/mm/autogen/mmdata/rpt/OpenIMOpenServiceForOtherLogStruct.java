package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class OpenIMOpenServiceForOtherLogStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f56868d;

    /* renamed from: e, reason: collision with root package name */
    public long f56869e;

    /* renamed from: f, reason: collision with root package name */
    public long f56870f;

    /* renamed from: g, reason: collision with root package name */
    public long f56871g;

    @Override // ql3.a
    public int g() {
        return 27840;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56868d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56869e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56870f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56871g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Action:");
        stringBuffer.append(this.f56868d);
        stringBuffer.append("\r\nAllowOrDisallow:");
        stringBuffer.append(this.f56869e);
        stringBuffer.append("\r\nSourceScene:");
        stringBuffer.append(this.f56870f);
        stringBuffer.append("\r\nContactType:");
        stringBuffer.append(this.f56871g);
        return stringBuffer.toString();
    }
}
