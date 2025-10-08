package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class SnsAlbumFeedBehaviourStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f57527e;

    /* renamed from: g, reason: collision with root package name */
    public long f57529g;

    /* renamed from: h, reason: collision with root package name */
    public long f57530h;

    /* renamed from: i, reason: collision with root package name */
    public long f57531i;

    /* renamed from: j, reason: collision with root package name */
    public long f57532j;

    /* renamed from: k, reason: collision with root package name */
    public long f57533k;

    /* renamed from: l, reason: collision with root package name */
    public long f57534l;

    /* renamed from: m, reason: collision with root package name */
    public long f57535m;

    /* renamed from: n, reason: collision with root package name */
    public long f57536n;

    /* renamed from: o, reason: collision with root package name */
    public long f57537o;

    /* renamed from: p, reason: collision with root package name */
    public long f57538p;

    /* renamed from: q, reason: collision with root package name */
    public long f57539q;

    /* renamed from: r, reason: collision with root package name */
    public long f57540r;

    /* renamed from: s, reason: collision with root package name */
    public long f57541s;

    /* renamed from: d, reason: collision with root package name */
    public String f57526d = "";

    /* renamed from: f, reason: collision with root package name */
    public String f57528f = "";

    /* renamed from: t, reason: collision with root package name */
    public long f57542t = 0;

    /* renamed from: u, reason: collision with root package name */
    public String f57543u = "";

    @Override // ql3.a
    public int g() {
        return 18849;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57526d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57527e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57528f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57529g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57530h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57531i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57532j);
        stringBuffer.append(",");
        stringBuffer.append(this.f57533k);
        stringBuffer.append(",");
        stringBuffer.append(this.f57534l);
        stringBuffer.append(",");
        stringBuffer.append(this.f57535m);
        stringBuffer.append(",");
        stringBuffer.append(this.f57536n);
        stringBuffer.append(",");
        stringBuffer.append(this.f57537o);
        stringBuffer.append(",");
        stringBuffer.append(this.f57538p);
        stringBuffer.append(",");
        stringBuffer.append(this.f57539q);
        stringBuffer.append(",");
        stringBuffer.append(this.f57540r);
        stringBuffer.append(",");
        stringBuffer.append(this.f57541s);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f57542t);
        stringBuffer.append(",");
        stringBuffer.append(this.f57543u);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ToUsername:");
        stringBuffer.append(this.f57526d);
        stringBuffer.append("\r\nSource:");
        stringBuffer.append(this.f57527e);
        stringBuffer.append("\r\nFeedId:");
        stringBuffer.append(this.f57528f);
        stringBuffer.append("\r\nFeedType:");
        stringBuffer.append(this.f57529g);
        stringBuffer.append("\r\nIfAddText:");
        stringBuffer.append(this.f57530h);
        stringBuffer.append("\r\nFeedMediaCount:");
        stringBuffer.append(this.f57531i);
        stringBuffer.append("\r\nIsClickedFromAlbum:");
        stringBuffer.append(this.f57532j);
        stringBuffer.append("\r\nIsClickIntoDetail:");
        stringBuffer.append(this.f57533k);
        stringBuffer.append("\r\nBrowsedPicCountAtDetail:");
        stringBuffer.append(this.f57534l);
        stringBuffer.append("\r\nBrowsedPicCountAtGallery:");
        stringBuffer.append(this.f57535m);
        stringBuffer.append("\r\nBrowseTimeAtDetail:");
        stringBuffer.append(this.f57536n);
        stringBuffer.append("\r\nBrowseTimeAtGallery:");
        stringBuffer.append(this.f57537o);
        stringBuffer.append("\r\nCanViewCommentCount:");
        stringBuffer.append(this.f57538p);
        stringBuffer.append("\r\nCanViewLikeCount:");
        stringBuffer.append(this.f57539q);
        stringBuffer.append("\r\nCommentFlag:");
        stringBuffer.append(this.f57540r);
        stringBuffer.append("\r\nLikeFlag:");
        stringBuffer.append(this.f57541s);
        stringBuffer.append("\r\nWithFriendOp:0\r\nsceneType:");
        stringBuffer.append(this.f57542t);
        stringBuffer.append("\r\nalbumSessionid:");
        stringBuffer.append(this.f57543u);
        return stringBuffer.toString();
    }

    public SnsAlbumFeedBehaviourStruct p(long j16) {
        this.f57530h = j16;
        return this;
    }
}
