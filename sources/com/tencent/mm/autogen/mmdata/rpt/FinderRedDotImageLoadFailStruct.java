package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class FinderRedDotImageLoadFailStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f54854d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f54855e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f54856f = "";

    /* renamed from: g, reason: collision with root package name */
    public int f54857g;

    @Override // ql3.a
    public int g() {
        return 35193;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54854d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54855e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54856f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54857g);
        stringBuffer.append(",0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("redDotPath:");
        stringBuffer.append(this.f54854d);
        stringBuffer.append("\r\nredDotTipsUuid:");
        stringBuffer.append(this.f54855e);
        stringBuffer.append("\r\nloadFailUrl:");
        stringBuffer.append(this.f54856f);
        stringBuffer.append("\r\ndownloadTimeConsuming:");
        stringBuffer.append(this.f54857g);
        stringBuffer.append("\r\nerrorCode:0");
        return stringBuffer.toString();
    }
}
