package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class FinderProfileFeedClickStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f54808e;

    /* renamed from: i, reason: collision with root package name */
    public long f54812i;

    /* renamed from: d, reason: collision with root package name */
    public String f54807d = "";

    /* renamed from: f, reason: collision with root package name */
    public String f54809f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f54810g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f54811h = "";

    @Override // ql3.a
    public int g() {
        return 19188;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54807d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54808e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54809f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54810g);
        stringBuffer.append(",0,0,");
        stringBuffer.append(this.f54811h);
        stringBuffer.append(",");
        stringBuffer.append(this.f54812i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionId:");
        stringBuffer.append(this.f54807d);
        stringBuffer.append("\r\nscene:");
        stringBuffer.append(this.f54808e);
        stringBuffer.append("\r\nTag:");
        stringBuffer.append(this.f54809f);
        stringBuffer.append("\r\nTagId:");
        stringBuffer.append(this.f54810g);
        stringBuffer.append("\r\nIsPoi:0\r\nTagFeedCnt:0\r\nfeedid:");
        stringBuffer.append(this.f54811h);
        stringBuffer.append("\r\nFeedLikeCount:");
        stringBuffer.append(this.f54812i);
        return stringBuffer.toString();
    }
}
