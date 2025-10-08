package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class FeedManuClickStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public long f53529f;

    /* renamed from: g, reason: collision with root package name */
    public long f53530g;

    /* renamed from: h, reason: collision with root package name */
    public long f53531h;

    /* renamed from: j, reason: collision with root package name */
    public long f53533j;

    /* renamed from: k, reason: collision with root package name */
    public long f53534k;

    /* renamed from: l, reason: collision with root package name */
    public long f53535l;

    /* renamed from: d, reason: collision with root package name */
    public String f53527d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f53528e = "";

    /* renamed from: i, reason: collision with root package name */
    public String f53532i = "";

    @Override // ql3.a
    public int g() {
        return 19185;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53527d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53528e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53529f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53530g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53531h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53532i);
        stringBuffer.append(",");
        stringBuffer.append(this.f53533j);
        stringBuffer.append(",");
        stringBuffer.append(this.f53534k);
        stringBuffer.append(",");
        stringBuffer.append(this.f53535l);
        stringBuffer.append(",0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionId:");
        stringBuffer.append(this.f53527d);
        stringBuffer.append("\r\nFeedId:");
        stringBuffer.append(this.f53528e);
        stringBuffer.append("\r\nFeedLikeCount:");
        stringBuffer.append(this.f53529f);
        stringBuffer.append("\r\nFeedCommentCount:");
        stringBuffer.append(this.f53530g);
        stringBuffer.append("\r\nFeedFriLikeCount:");
        stringBuffer.append(this.f53531h);
        stringBuffer.append("\r\nCurrentPageName:");
        stringBuffer.append(this.f53532i);
        stringBuffer.append("\r\nscene:");
        stringBuffer.append(this.f53533j);
        stringBuffer.append("\r\nFeedType:");
        stringBuffer.append(this.f53534k);
        stringBuffer.append("\r\nCommentScene:");
        stringBuffer.append(this.f53535l);
        stringBuffer.append("\r\nInnerVersion:0");
        return stringBuffer.toString();
    }
}
