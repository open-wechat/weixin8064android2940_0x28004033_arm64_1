package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class StoryEntranceExposeReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f57989d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f57990e = "";

    /* renamed from: f, reason: collision with root package name */
    public final String f57991f = "";

    @Override // ql3.a
    public int g() {
        return 16887;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57989d);
        stringBuffer.append(",0,0,0,0,");
        stringBuffer.append(this.f57990e);
        stringBuffer.append(",0,0,");
        stringBuffer.append(this.f57991f);
        stringBuffer.append(",0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionId:");
        stringBuffer.append(this.f57989d);
        stringBuffer.append("\r\nExposeViewId:0\r\nExposeOrder:0\r\nExposeNewUinCount:0\r\nExposeNewFavorUinCount:0\r\nExposeNewUinList:");
        stringBuffer.append(this.f57990e);
        stringBuffer.append("\r\nExposeBeforeUinCount:0\r\nExposeBeforeFavorUinCount:0\r\nExposeBeforeUinList:");
        stringBuffer.append(this.f57991f);
        stringBuffer.append("\r\nInteractiveUserCount:0");
        return stringBuffer.toString();
    }
}
