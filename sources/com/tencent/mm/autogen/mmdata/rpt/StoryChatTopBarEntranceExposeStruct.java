package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class StoryChatTopBarEntranceExposeStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f57943d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f57944e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f57945f = 0;

    @Override // ql3.a
    public int g() {
        return 16656;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57943d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57944e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57945f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("UserName:");
        stringBuffer.append(this.f57943d);
        stringBuffer.append("\r\nPreviewEnterScene:");
        stringBuffer.append(this.f57944e);
        stringBuffer.append("\r\nHasUnreadStoryTips:");
        stringBuffer.append(this.f57945f);
        return stringBuffer.toString();
    }
}
