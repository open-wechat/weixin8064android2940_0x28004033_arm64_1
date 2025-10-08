package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class SnsTimelineWeiShangeFoldExposeStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f57818d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f57819e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f57820f = "";

    /* renamed from: g, reason: collision with root package name */
    public long f57821g;

    /* renamed from: h, reason: collision with root package name */
    public int f57822h;

    /* renamed from: i, reason: collision with root package name */
    public int f57823i;

    /* renamed from: j, reason: collision with root package name */
    public long f57824j;

    /* renamed from: k, reason: collision with root package name */
    public long f57825k;

    /* renamed from: l, reason: collision with root package name */
    public long f57826l;

    @Override // ql3.a
    public int g() {
        return 21340;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57818d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57819e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57820f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57821g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57822h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57823i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57824j);
        stringBuffer.append(",");
        stringBuffer.append(this.f57825k);
        stringBuffer.append(",");
        stringBuffer.append(this.f57826l);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionId:");
        stringBuffer.append(this.f57818d);
        stringBuffer.append("\r\nFoldedBlockId:");
        stringBuffer.append(this.f57819e);
        stringBuffer.append("\r\nUserName:");
        stringBuffer.append(this.f57820f);
        stringBuffer.append("\r\nFeedCount:");
        stringBuffer.append(this.f57821g);
        stringBuffer.append("\r\nIsExploded:");
        stringBuffer.append(this.f57822h);
        stringBuffer.append("\r\nIsClicked:");
        stringBuffer.append(this.f57823i);
        stringBuffer.append("\r\nTimelineBrowseFeedCount:");
        stringBuffer.append(this.f57824j);
        stringBuffer.append("\r\nLocationIndex:");
        stringBuffer.append(this.f57825k);
        stringBuffer.append("\r\nFoldType:");
        stringBuffer.append(this.f57826l);
        return stringBuffer.toString();
    }
}
