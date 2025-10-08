package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class FinderTagClickStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public long f55062f;

    /* renamed from: h, reason: collision with root package name */
    public long f55064h;

    /* renamed from: k, reason: collision with root package name */
    public long f55067k;

    /* renamed from: l, reason: collision with root package name */
    public long f55068l;

    /* renamed from: m, reason: collision with root package name */
    public long f55069m;

    /* renamed from: d, reason: collision with root package name */
    public String f55060d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f55061e = "";

    /* renamed from: g, reason: collision with root package name */
    public String f55063g = "";

    /* renamed from: i, reason: collision with root package name */
    public String f55065i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f55066j = "";

    @Override // ql3.a
    public int g() {
        return 19186;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55060d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55061e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55062f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55063g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55064h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55065i);
        stringBuffer.append(",");
        stringBuffer.append(this.f55066j);
        stringBuffer.append(",0,0,");
        stringBuffer.append(this.f55067k);
        stringBuffer.append(",");
        stringBuffer.append(this.f55068l);
        stringBuffer.append(",");
        stringBuffer.append(this.f55069m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionId:");
        stringBuffer.append(this.f55060d);
        stringBuffer.append("\r\nCurrentPageName:");
        stringBuffer.append(this.f55061e);
        stringBuffer.append("\r\nscene:");
        stringBuffer.append(this.f55062f);
        stringBuffer.append("\r\nfeedid:");
        stringBuffer.append(this.f55063g);
        stringBuffer.append("\r\nfeedtype:");
        stringBuffer.append(this.f55064h);
        stringBuffer.append("\r\nTag:");
        stringBuffer.append(this.f55065i);
        stringBuffer.append("\r\nTagId:");
        stringBuffer.append(this.f55066j);
        stringBuffer.append("\r\nIsPoi:0\r\nTagFeedCnt:0\r\nFeedLikeCount:");
        stringBuffer.append(this.f55067k);
        stringBuffer.append("\r\nFeedCommentCount:");
        stringBuffer.append(this.f55068l);
        stringBuffer.append("\r\nFeedFriLikeCount:");
        stringBuffer.append(this.f55069m);
        return stringBuffer.toString();
    }
}
