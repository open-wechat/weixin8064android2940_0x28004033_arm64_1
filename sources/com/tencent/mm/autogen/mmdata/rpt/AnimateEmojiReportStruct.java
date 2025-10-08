package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes10.dex */
public final class AnimateEmojiReportStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public int f52457e;

    /* renamed from: f, reason: collision with root package name */
    public int f52458f;

    /* renamed from: g, reason: collision with root package name */
    public int f52459g;

    /* renamed from: h, reason: collision with root package name */
    public int f52460h;

    /* renamed from: d, reason: collision with root package name */
    public String f52456d = "";

    /* renamed from: i, reason: collision with root package name */
    public String f52461i = "";

    @Override // ql3.a
    public int g() {
        return 22146;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52456d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52457e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52458f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52459g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52460h);
        stringBuffer.append(",");
        stringBuffer.append(this.f52461i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Content:");
        stringBuffer.append(this.f52456d);
        stringBuffer.append("\r\nIfPlay:");
        stringBuffer.append(this.f52457e);
        stringBuffer.append("\r\nIfPlaySuccess:");
        stringBuffer.append(this.f52458f);
        stringBuffer.append("\r\nPlayFailReason:");
        stringBuffer.append(this.f52459g);
        stringBuffer.append("\r\nRecentUse:");
        stringBuffer.append(this.f52460h);
        stringBuffer.append("\r\nChatId:");
        stringBuffer.append(this.f52461i);
        return stringBuffer.toString();
    }
}
