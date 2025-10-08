package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class FinderPostMentionInfoStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f54693d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f54694e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f54695f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f54696g = "";

    @Override // ql3.a
    public int g() {
        return 19792;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54693d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54694e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54695f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54696g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("FeedId:");
        stringBuffer.append(this.f54693d);
        stringBuffer.append("\r\nSessionId:");
        stringBuffer.append(this.f54694e);
        stringBuffer.append("\r\nPostUsername:");
        stringBuffer.append(this.f54695f);
        stringBuffer.append("\r\nmentionedDetailInfo:");
        stringBuffer.append(this.f54696g);
        return stringBuffer.toString();
    }
}
