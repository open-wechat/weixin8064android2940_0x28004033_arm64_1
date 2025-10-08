package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class SwitchTaskStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f58098d;

    /* renamed from: e, reason: collision with root package name */
    public long f58099e;

    /* renamed from: f, reason: collision with root package name */
    public String f58100f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f58101g = "";

    @Override // ql3.a
    public int g() {
        return 24071;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58098d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58099e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58100f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58101g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ActionType:");
        stringBuffer.append(this.f58098d);
        stringBuffer.append("\r\nItemType:");
        stringBuffer.append(this.f58099e);
        stringBuffer.append("\r\nItemId:");
        stringBuffer.append(this.f58100f);
        stringBuffer.append("\r\nItemSessionId:");
        stringBuffer.append(this.f58101g);
        return stringBuffer.toString();
    }
}
