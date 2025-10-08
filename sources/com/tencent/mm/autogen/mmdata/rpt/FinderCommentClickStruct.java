package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class FinderCommentClickStruct extends a {

    /* renamed from: h, reason: collision with root package name */
    public long f53830h;

    /* renamed from: i, reason: collision with root package name */
    public long f53831i;

    /* renamed from: j, reason: collision with root package name */
    public long f53832j;

    /* renamed from: k, reason: collision with root package name */
    public int f53833k;

    /* renamed from: l, reason: collision with root package name */
    public long f53834l;

    /* renamed from: m, reason: collision with root package name */
    public long f53835m;

    /* renamed from: d, reason: collision with root package name */
    public String f53826d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f53827e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f53828f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f53829g = "";

    /* renamed from: n, reason: collision with root package name */
    public String f53836n = "";

    /* renamed from: o, reason: collision with root package name */
    public String f53837o = "";

    @Override // ql3.a
    public int g() {
        return 19017;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53826d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53827e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53828f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53829g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53830h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53831i);
        stringBuffer.append(",");
        stringBuffer.append(this.f53832j);
        stringBuffer.append(",");
        stringBuffer.append(this.f53833k);
        stringBuffer.append(",");
        stringBuffer.append(this.f53834l);
        stringBuffer.append(",");
        stringBuffer.append(this.f53835m);
        stringBuffer.append(",");
        stringBuffer.append(this.f53836n);
        stringBuffer.append(",");
        stringBuffer.append(this.f53837o);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionId:");
        stringBuffer.append(this.f53826d);
        stringBuffer.append("\r\nClickUI:");
        stringBuffer.append(this.f53827e);
        stringBuffer.append("\r\nFeedId:");
        stringBuffer.append(this.f53828f);
        stringBuffer.append("\r\nFeedUsr:");
        stringBuffer.append(this.f53829g);
        stringBuffer.append("\r\nFeedLikeCount:");
        stringBuffer.append(this.f53830h);
        stringBuffer.append("\r\nFeedCommentCount:");
        stringBuffer.append(this.f53831i);
        stringBuffer.append("\r\nFeedFriLikeCount:");
        stringBuffer.append(this.f53832j);
        stringBuffer.append("\r\nclickAll:");
        stringBuffer.append(this.f53833k);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f53834l);
        stringBuffer.append("\r\nFullScreenCommentsArea:");
        stringBuffer.append(this.f53835m);
        stringBuffer.append("\r\nContextId:");
        stringBuffer.append(this.f53836n);
        stringBuffer.append("\r\nClickTabContextId:");
        stringBuffer.append(this.f53837o);
        return stringBuffer.toString();
    }
}
