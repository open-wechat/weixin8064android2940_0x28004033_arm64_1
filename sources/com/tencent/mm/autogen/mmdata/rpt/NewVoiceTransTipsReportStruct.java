package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class NewVoiceTransTipsReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f56808d;

    /* renamed from: e, reason: collision with root package name */
    public String f56809e = "";

    @Override // ql3.a
    public int g() {
        return 20551;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56808d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56809e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Type:");
        stringBuffer.append(this.f56808d);
        stringBuffer.append("\r\nVoiceID:");
        stringBuffer.append(this.f56809e);
        return stringBuffer.toString();
    }
}
