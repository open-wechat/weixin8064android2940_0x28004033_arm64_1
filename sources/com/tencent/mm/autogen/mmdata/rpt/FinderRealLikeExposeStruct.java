package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes2.dex */
public final class FinderRealLikeExposeStruct extends a {

    /* renamed from: h, reason: collision with root package name */
    public long f54826h;

    /* renamed from: j, reason: collision with root package name */
    public long f54828j;

    /* renamed from: k, reason: collision with root package name */
    public long f54829k;

    /* renamed from: d, reason: collision with root package name */
    public String f54822d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f54823e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f54824f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f54825g = "";

    /* renamed from: i, reason: collision with root package name */
    public String f54827i = "";

    /* renamed from: l, reason: collision with root package name */
    public String f54830l = "";

    @Override // ql3.a
    public int g() {
        return 19955;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54822d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54823e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54824f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54825g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54826h);
        stringBuffer.append(",");
        stringBuffer.append(this.f54827i);
        stringBuffer.append(",");
        stringBuffer.append(this.f54828j);
        stringBuffer.append(",");
        stringBuffer.append(this.f54829k);
        stringBuffer.append(",");
        stringBuffer.append(this.f54830l);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionId:");
        stringBuffer.append(this.f54822d);
        stringBuffer.append("\r\nContextId:");
        stringBuffer.append(this.f54823e);
        stringBuffer.append("\r\nClickTabContextId:");
        stringBuffer.append(this.f54824f);
        stringBuffer.append("\r\nExposeItems:");
        stringBuffer.append(this.f54825g);
        stringBuffer.append("\r\nIsCgiEnd:");
        stringBuffer.append(this.f54826h);
        stringBuffer.append("\r\nFeedId:");
        stringBuffer.append(this.f54827i);
        stringBuffer.append("\r\nCommentScene:");
        stringBuffer.append(this.f54828j);
        stringBuffer.append("\r\nTotalFriendLikeCnt:");
        stringBuffer.append(this.f54829k);
        stringBuffer.append("\r\nEnterContextId:");
        stringBuffer.append(this.f54830l);
        return stringBuffer.toString();
    }
}
