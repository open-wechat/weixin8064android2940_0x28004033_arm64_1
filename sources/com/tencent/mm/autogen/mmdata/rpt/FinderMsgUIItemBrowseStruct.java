package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes2.dex */
public final class FinderMsgUIItemBrowseStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f54590d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f54591e;

    /* renamed from: f, reason: collision with root package name */
    public long f54592f;

    /* renamed from: g, reason: collision with root package name */
    public long f54593g;

    /* renamed from: h, reason: collision with root package name */
    public long f54594h;

    /* renamed from: i, reason: collision with root package name */
    public long f54595i;

    /* renamed from: j, reason: collision with root package name */
    public long f54596j;

    /* renamed from: k, reason: collision with root package name */
    public long f54597k;

    /* renamed from: l, reason: collision with root package name */
    public long f54598l;

    /* renamed from: m, reason: collision with root package name */
    public long f54599m;

    /* renamed from: n, reason: collision with root package name */
    public long f54600n;

    /* renamed from: o, reason: collision with root package name */
    public long f54601o;

    /* renamed from: p, reason: collision with root package name */
    public long f54602p;

    /* renamed from: q, reason: collision with root package name */
    public long f54603q;

    /* renamed from: r, reason: collision with root package name */
    public long f54604r;

    @Override // ql3.a
    public int g() {
        return 19948;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54590d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54591e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54592f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54593g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54594h);
        stringBuffer.append(",");
        stringBuffer.append(this.f54595i);
        stringBuffer.append(",");
        stringBuffer.append(this.f54596j);
        stringBuffer.append(",");
        stringBuffer.append(this.f54597k);
        stringBuffer.append(",");
        stringBuffer.append(this.f54598l);
        stringBuffer.append(",");
        stringBuffer.append(this.f54599m);
        stringBuffer.append(",");
        stringBuffer.append(this.f54600n);
        stringBuffer.append(",");
        stringBuffer.append(this.f54601o);
        stringBuffer.append(",");
        stringBuffer.append(this.f54602p);
        stringBuffer.append(",");
        stringBuffer.append(this.f54603q);
        stringBuffer.append(",");
        stringBuffer.append(this.f54604r);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionId:");
        stringBuffer.append(this.f54590d);
        stringBuffer.append("\r\nFetchNewCount:");
        stringBuffer.append(this.f54591e);
        stringBuffer.append("\r\nBrowseTotalCount:");
        stringBuffer.append(this.f54592f);
        stringBuffer.append("\r\nBrowseNewCount:");
        stringBuffer.append(this.f54593g);
        stringBuffer.append("\r\nBrowseOldCount:");
        stringBuffer.append(this.f54594h);
        stringBuffer.append("\r\nBrowseNewFollowCount:");
        stringBuffer.append(this.f54595i);
        stringBuffer.append("\r\nBrowseNewLikeCount:");
        stringBuffer.append(this.f54596j);
        stringBuffer.append("\r\nBrowseNewCommentCount:");
        stringBuffer.append(this.f54597k);
        stringBuffer.append("\r\nBrowseNewAtCount:");
        stringBuffer.append(this.f54598l);
        stringBuffer.append("\r\nBrowseOldFollowCount:");
        stringBuffer.append(this.f54599m);
        stringBuffer.append("\r\nBrowseOldLikeCount:");
        stringBuffer.append(this.f54600n);
        stringBuffer.append("\r\nBrowseOldCommentCount:");
        stringBuffer.append(this.f54601o);
        stringBuffer.append("\r\nBrowseOldAtCount:");
        stringBuffer.append(this.f54602p);
        stringBuffer.append("\r\nBrowseDuration:");
        stringBuffer.append(this.f54603q);
        stringBuffer.append("\r\nTabType:");
        stringBuffer.append(this.f54604r);
        return stringBuffer.toString();
    }
}
