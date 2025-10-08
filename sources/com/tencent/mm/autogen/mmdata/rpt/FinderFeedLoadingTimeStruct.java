package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes15.dex */
public final class FinderFeedLoadingTimeStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public long f53984f;

    /* renamed from: g, reason: collision with root package name */
    public long f53985g;

    /* renamed from: h, reason: collision with root package name */
    public long f53986h;

    /* renamed from: i, reason: collision with root package name */
    public long f53987i;

    /* renamed from: j, reason: collision with root package name */
    public long f53988j;

    /* renamed from: l, reason: collision with root package name */
    public long f53990l;

    /* renamed from: m, reason: collision with root package name */
    public long f53991m;

    /* renamed from: n, reason: collision with root package name */
    public long f53992n;

    /* renamed from: d, reason: collision with root package name */
    public String f53982d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f53983e = "";

    /* renamed from: k, reason: collision with root package name */
    public String f53989k = "";

    @Override // ql3.a
    public int g() {
        return 20672;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53982d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53983e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53984f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53985g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53986h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53987i);
        stringBuffer.append(",");
        stringBuffer.append(this.f53988j);
        stringBuffer.append(",");
        stringBuffer.append(this.f53989k);
        stringBuffer.append(",");
        stringBuffer.append(this.f53990l);
        stringBuffer.append(",");
        stringBuffer.append(this.f53991m);
        stringBuffer.append(",");
        stringBuffer.append(this.f53992n);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Sessionid:");
        stringBuffer.append(this.f53982d);
        stringBuffer.append("\r\nClickTabContextid:");
        stringBuffer.append(this.f53983e);
        stringBuffer.append("\r\nCommentScene:");
        stringBuffer.append(this.f53984f);
        stringBuffer.append("\r\nCgiType:");
        stringBuffer.append(this.f53985g);
        stringBuffer.append("\r\nLoadingTime:");
        stringBuffer.append(this.f53986h);
        stringBuffer.append("\r\nStartCgiTimestamp:");
        stringBuffer.append(this.f53987i);
        stringBuffer.append("\r\nstatus:");
        stringBuffer.append(this.f53988j);
        stringBuffer.append("\r\nExtraInfo:");
        stringBuffer.append(this.f53989k);
        stringBuffer.append("\r\nInnerVersion:");
        stringBuffer.append(this.f53990l);
        stringBuffer.append("\r\npullType:");
        stringBuffer.append(this.f53991m);
        stringBuffer.append("\r\nEndCgiTimestamp:");
        stringBuffer.append(this.f53992n);
        return stringBuffer.toString();
    }
}
