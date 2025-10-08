package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes3.dex */
public final class FinderLiveEntranceLogStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f54295e;

    /* renamed from: h, reason: collision with root package name */
    public long f54298h;

    /* renamed from: i, reason: collision with root package name */
    public long f54299i;

    /* renamed from: k, reason: collision with root package name */
    public long f54301k;

    /* renamed from: l, reason: collision with root package name */
    public long f54302l;

    /* renamed from: m, reason: collision with root package name */
    public long f54303m;

    /* renamed from: p, reason: collision with root package name */
    public long f54306p;

    /* renamed from: r, reason: collision with root package name */
    public long f54308r;

    /* renamed from: v, reason: collision with root package name */
    public long f54312v;

    /* renamed from: w, reason: collision with root package name */
    public long f54313w;

    /* renamed from: d, reason: collision with root package name */
    public String f54294d = "";

    /* renamed from: f, reason: collision with root package name */
    public String f54296f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f54297g = "";

    /* renamed from: j, reason: collision with root package name */
    public String f54300j = "";

    /* renamed from: n, reason: collision with root package name */
    public String f54304n = "";

    /* renamed from: o, reason: collision with root package name */
    public String f54305o = "";

    /* renamed from: q, reason: collision with root package name */
    public String f54307q = "";

    /* renamed from: s, reason: collision with root package name */
    public String f54309s = "";

    /* renamed from: t, reason: collision with root package name */
    public String f54310t = "";

    /* renamed from: u, reason: collision with root package name */
    public String f54311u = "";

    /* renamed from: x, reason: collision with root package name */
    public String f54314x = "";

    /* renamed from: y, reason: collision with root package name */
    public String f54315y = "";

    /* renamed from: z, reason: collision with root package name */
    public String f54316z = "";
    public String A = "";

    @Override // ql3.a
    public int g() {
        return 21053;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54294d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54295e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54296f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54297g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54298h);
        stringBuffer.append(",");
        stringBuffer.append(this.f54299i);
        stringBuffer.append(",");
        stringBuffer.append(this.f54300j);
        stringBuffer.append(",");
        stringBuffer.append(this.f54301k);
        stringBuffer.append(",");
        stringBuffer.append(this.f54302l);
        stringBuffer.append(",");
        stringBuffer.append(this.f54303m);
        stringBuffer.append(",");
        stringBuffer.append(this.f54304n);
        stringBuffer.append(",");
        stringBuffer.append(this.f54305o);
        stringBuffer.append(",");
        stringBuffer.append(this.f54306p);
        stringBuffer.append(",");
        stringBuffer.append(this.f54307q);
        stringBuffer.append(",");
        stringBuffer.append(this.f54308r);
        stringBuffer.append(",");
        stringBuffer.append(this.f54309s);
        stringBuffer.append(",");
        stringBuffer.append(this.f54310t);
        stringBuffer.append(",");
        stringBuffer.append(this.f54311u);
        stringBuffer.append(",");
        stringBuffer.append(this.f54312v);
        stringBuffer.append(",");
        stringBuffer.append(this.f54313w);
        stringBuffer.append(",");
        stringBuffer.append(this.f54314x);
        stringBuffer.append(",");
        stringBuffer.append(this.f54315y);
        stringBuffer.append(",");
        stringBuffer.append(this.f54316z);
        stringBuffer.append(",");
        stringBuffer.append(this.A);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("UserName:");
        stringBuffer.append(this.f54294d);
        stringBuffer.append("\r\nLiveID:");
        stringBuffer.append(this.f54295e);
        stringBuffer.append("\r\nFeedID:");
        stringBuffer.append(this.f54296f);
        stringBuffer.append("\r\nSessionID:");
        stringBuffer.append(this.f54297g);
        stringBuffer.append("\r\nActionTS:");
        stringBuffer.append(this.f54298h);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f54299i);
        stringBuffer.append("\r\nCommentScene:");
        stringBuffer.append(this.f54300j);
        stringBuffer.append("\r\nIndex:");
        stringBuffer.append(this.f54301k);
        stringBuffer.append("\r\nEnterStatus:");
        stringBuffer.append(this.f54302l);
        stringBuffer.append("\r\nShareType:");
        stringBuffer.append(this.f54303m);
        stringBuffer.append("\r\nShareUserName:");
        stringBuffer.append(this.f54304n);
        stringBuffer.append("\r\nContextId:");
        stringBuffer.append(this.f54305o);
        stringBuffer.append("\r\nOnlineNum:");
        stringBuffer.append(this.f54306p);
        stringBuffer.append("\r\nClickTabContextId:");
        stringBuffer.append(this.f54307q);
        stringBuffer.append("\r\nIsPrivate:");
        stringBuffer.append(this.f54308r);
        stringBuffer.append("\r\nSessionBuffer:");
        stringBuffer.append(this.f54309s);
        stringBuffer.append("\r\nLiveIDStr:");
        stringBuffer.append(this.f54310t);
        stringBuffer.append("\r\nSnsFeedId:");
        stringBuffer.append(this.f54311u);
        stringBuffer.append("\r\nEnterSessionId:");
        stringBuffer.append(this.f54312v);
        stringBuffer.append("\r\nEnterIconType:");
        stringBuffer.append(this.f54313w);
        stringBuffer.append("\r\nSnsSessionID:");
        stringBuffer.append(this.f54314x);
        stringBuffer.append("\r\nchnl_extra:");
        stringBuffer.append(this.f54315y);
        stringBuffer.append("\r\nClickSubTabContextId:");
        stringBuffer.append(this.f54316z);
        stringBuffer.append("\r\nswitch_extra:");
        stringBuffer.append(this.A);
        return stringBuffer.toString();
    }

    public FinderLiveEntranceLogStruct p(String str) {
        this.f54315y = b("chnl_extra", str, true);
        return this;
    }

    public FinderLiveEntranceLogStruct q(String str) {
        this.f54307q = b("ClickTabContextId", str, true);
        return this;
    }

    public FinderLiveEntranceLogStruct r(String str) {
        this.f54300j = b("CommentScene", str, true);
        return this;
    }

    public FinderLiveEntranceLogStruct s(String str) {
        this.f54305o = b("ContextId", str, true);
        return this;
    }

    public FinderLiveEntranceLogStruct t(String str) {
        this.f54296f = b("FeedID", str, true);
        return this;
    }

    public FinderLiveEntranceLogStruct u(String str) {
        this.f54310t = b("LiveIDStr", str, true);
        return this;
    }

    public FinderLiveEntranceLogStruct v(String str) {
        this.f54309s = b("SessionBuffer", str, true);
        return this;
    }

    public FinderLiveEntranceLogStruct w(String str) {
        this.f54304n = b("ShareUserName", str, true);
        return this;
    }
}
