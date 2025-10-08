package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class LeftSlideOptionStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f55722d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f55723e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f55724f;

    /* renamed from: g, reason: collision with root package name */
    public long f55725g;

    /* renamed from: h, reason: collision with root package name */
    public long f55726h;

    @Override // ql3.a
    public int g() {
        return 11090;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55722d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55723e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55724f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55725g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55726h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ActionType:");
        stringBuffer.append(this.f55722d);
        stringBuffer.append("\r\nSessionName:");
        stringBuffer.append(this.f55723e);
        stringBuffer.append("\r\nUnreadCount:");
        stringBuffer.append(this.f55724f);
        stringBuffer.append("\r\nSessionType:");
        stringBuffer.append(this.f55725g);
        stringBuffer.append("\r\nHasEduWindow:");
        stringBuffer.append(this.f55726h);
        return stringBuffer.toString();
    }
}
