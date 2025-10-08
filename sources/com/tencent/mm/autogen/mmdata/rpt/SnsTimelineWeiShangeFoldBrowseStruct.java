package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class SnsTimelineWeiShangeFoldBrowseStruct extends a {

    /* renamed from: g, reason: collision with root package name */
    public long f57810g;

    /* renamed from: h, reason: collision with root package name */
    public long f57811h;

    /* renamed from: k, reason: collision with root package name */
    public long f57814k;

    /* renamed from: l, reason: collision with root package name */
    public long f57815l;

    /* renamed from: m, reason: collision with root package name */
    public long f57816m;

    /* renamed from: n, reason: collision with root package name */
    public long f57817n;

    /* renamed from: d, reason: collision with root package name */
    public String f57807d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f57808e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f57809f = "";

    /* renamed from: i, reason: collision with root package name */
    public String f57812i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f57813j = "";

    @Override // ql3.a
    public int g() {
        return 21341;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57807d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57808e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57809f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57810g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57811h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57812i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57813j);
        stringBuffer.append(",");
        stringBuffer.append(this.f57814k);
        stringBuffer.append(",");
        stringBuffer.append(this.f57815l);
        stringBuffer.append(",");
        stringBuffer.append(this.f57816m);
        stringBuffer.append(",");
        stringBuffer.append(this.f57817n);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionId:");
        stringBuffer.append(this.f57807d);
        stringBuffer.append("\r\nFoldedBlockId:");
        stringBuffer.append(this.f57808e);
        stringBuffer.append("\r\nUserName:");
        stringBuffer.append(this.f57809f);
        stringBuffer.append("\r\nFeedCount:");
        stringBuffer.append(this.f57810g);
        stringBuffer.append("\r\nBrowseFeedCount:");
        stringBuffer.append(this.f57811h);
        stringBuffer.append("\r\nFeedList:");
        stringBuffer.append(this.f57812i);
        stringBuffer.append("\r\nBrowseFeedList:");
        stringBuffer.append(this.f57813j);
        stringBuffer.append("\r\nBrowseTime:");
        stringBuffer.append(this.f57814k);
        stringBuffer.append("\r\nUnfoldClickFlag:");
        stringBuffer.append(this.f57815l);
        stringBuffer.append("\r\nUnfoldConfirmFlag:");
        stringBuffer.append(this.f57816m);
        stringBuffer.append("\r\nFoldType:");
        stringBuffer.append(this.f57817n);
        return stringBuffer.toString();
    }
}
