package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class StoryPageExposeStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f57995d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f57996e = "";

    @Override // ql3.a
    public int g() {
        return 16657;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57995d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57996e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("PageType:");
        stringBuffer.append(this.f57995d);
        stringBuffer.append("\r\nStoryId:");
        stringBuffer.append(this.f57996e);
        return stringBuffer.toString();
    }
}
