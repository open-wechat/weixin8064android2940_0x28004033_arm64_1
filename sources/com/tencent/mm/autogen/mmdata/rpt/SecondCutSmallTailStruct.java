package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class SecondCutSmallTailStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public int f57257e;

    /* renamed from: d, reason: collision with root package name */
    public String f57256d = "";

    /* renamed from: f, reason: collision with root package name */
    public int f57258f = -1;

    /* renamed from: g, reason: collision with root package name */
    public int f57259g = -1;

    /* renamed from: h, reason: collision with root package name */
    public String f57260h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f57261i = "";

    @Override // ql3.a
    public int g() {
        return 22624;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57256d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57257e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57258f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57259g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57260h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57261i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Publishid:");
        stringBuffer.append(this.f57256d);
        stringBuffer.append("\r\nActionType:");
        stringBuffer.append(this.f57257e);
        stringBuffer.append("\r\nInstallMiaoJian:");
        stringBuffer.append(this.f57258f);
        stringBuffer.append("\r\nifEg:");
        stringBuffer.append(this.f57259g);
        stringBuffer.append("\r\nEgID:");
        stringBuffer.append(this.f57260h);
        stringBuffer.append("\r\nMusicID:");
        stringBuffer.append(this.f57261i);
        return stringBuffer.toString();
    }
}
