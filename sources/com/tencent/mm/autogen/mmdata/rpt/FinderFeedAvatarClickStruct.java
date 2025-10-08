package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class FinderFeedAvatarClickStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public long f53927f;

    /* renamed from: h, reason: collision with root package name */
    public long f53929h;

    /* renamed from: i, reason: collision with root package name */
    public long f53930i;

    /* renamed from: j, reason: collision with root package name */
    public long f53931j;

    /* renamed from: l, reason: collision with root package name */
    public long f53933l;

    /* renamed from: m, reason: collision with root package name */
    public long f53934m;

    /* renamed from: n, reason: collision with root package name */
    public long f53935n;

    /* renamed from: d, reason: collision with root package name */
    public String f53925d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f53926e = "";

    /* renamed from: g, reason: collision with root package name */
    public String f53928g = "";

    /* renamed from: k, reason: collision with root package name */
    public String f53932k = "";

    @Override // ql3.a
    public int g() {
        return 19405;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer("0,");
        stringBuffer.append(this.f53925d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53926e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53927f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53928g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53929h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53930i);
        stringBuffer.append(",");
        stringBuffer.append(this.f53931j);
        stringBuffer.append(",");
        stringBuffer.append(this.f53932k);
        stringBuffer.append(",");
        stringBuffer.append(this.f53933l);
        stringBuffer.append(",");
        stringBuffer.append(this.f53934m);
        stringBuffer.append(",");
        stringBuffer.append(this.f53935n);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ClickAvatarScene:0\r\nSessionId:");
        stringBuffer.append(this.f53925d);
        stringBuffer.append("\r\nFinderUsername:");
        stringBuffer.append(this.f53926e);
        stringBuffer.append("\r\nFinderRole:");
        stringBuffer.append(this.f53927f);
        stringBuffer.append("\r\nUsername:");
        stringBuffer.append(this.f53928g);
        stringBuffer.append("\r\nRole:");
        stringBuffer.append(this.f53929h);
        stringBuffer.append("\r\nFeedLikeCount:");
        stringBuffer.append(this.f53930i);
        stringBuffer.append("\r\nFeedCommentCount:");
        stringBuffer.append(this.f53931j);
        stringBuffer.append("\r\nFeedId:");
        stringBuffer.append(this.f53932k);
        stringBuffer.append("\r\nFeedScene:");
        stringBuffer.append(this.f53933l);
        stringBuffer.append("\r\nNewAvatarClickScene:");
        stringBuffer.append(this.f53934m);
        stringBuffer.append("\r\nInnerVersion:");
        stringBuffer.append(this.f53935n);
        return stringBuffer.toString();
    }
}
