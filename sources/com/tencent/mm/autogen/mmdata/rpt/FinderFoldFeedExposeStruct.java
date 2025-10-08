package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes2.dex */
public final class FinderFoldFeedExposeStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f54064d;

    /* renamed from: j, reason: collision with root package name */
    public long f54070j;

    /* renamed from: l, reason: collision with root package name */
    public long f54072l;

    /* renamed from: m, reason: collision with root package name */
    public long f54073m;

    /* renamed from: e, reason: collision with root package name */
    public String f54065e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f54066f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f54067g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f54068h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f54069i = "";

    /* renamed from: k, reason: collision with root package name */
    public String f54071k = "";

    @Override // ql3.a
    public int g() {
        return 20027;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54064d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54065e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54066f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54067g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54068h);
        stringBuffer.append(",");
        stringBuffer.append(this.f54069i);
        stringBuffer.append(",");
        stringBuffer.append(this.f54070j);
        stringBuffer.append(",");
        stringBuffer.append(this.f54071k);
        stringBuffer.append(",");
        stringBuffer.append(this.f54072l);
        stringBuffer.append(",");
        stringBuffer.append(this.f54073m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("CommentScene:");
        stringBuffer.append(this.f54064d);
        stringBuffer.append("\r\nSessionid:");
        stringBuffer.append(this.f54065e);
        stringBuffer.append("\r\nContextid:");
        stringBuffer.append(this.f54066f);
        stringBuffer.append("\r\nClickTabContextid:");
        stringBuffer.append(this.f54067g);
        stringBuffer.append("\r\nFeedId:");
        stringBuffer.append(this.f54068h);
        stringBuffer.append("\r\nFlodUsername:");
        stringBuffer.append(this.f54069i);
        stringBuffer.append("\r\nFlodFeedCnt:");
        stringBuffer.append(this.f54070j);
        stringBuffer.append("\r\nAllFlodFeedItems:");
        stringBuffer.append(this.f54071k);
        stringBuffer.append("\r\nMoreTabClickTimestamp:");
        stringBuffer.append(this.f54072l);
        stringBuffer.append("\r\nTopTabClickTimestamp:");
        stringBuffer.append(this.f54073m);
        return stringBuffer.toString();
    }
}
