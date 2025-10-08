package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class FinderMsgItemClickStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f54585e;

    /* renamed from: f, reason: collision with root package name */
    public long f54586f;

    /* renamed from: g, reason: collision with root package name */
    public long f54587g;

    /* renamed from: i, reason: collision with root package name */
    public long f54589i;

    /* renamed from: d, reason: collision with root package name */
    public String f54584d = "";

    /* renamed from: h, reason: collision with root package name */
    public String f54588h = "";

    @Override // ql3.a
    public int g() {
        return 19946;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54584d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54585e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54586f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54587g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54588h);
        stringBuffer.append(",");
        stringBuffer.append(this.f54589i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionId:");
        stringBuffer.append(this.f54584d);
        stringBuffer.append("\r\nType:");
        stringBuffer.append(this.f54585e);
        stringBuffer.append("\r\nIsOverlap:");
        stringBuffer.append(this.f54586f);
        stringBuffer.append("\r\nOverlapCount:");
        stringBuffer.append(this.f54587g);
        stringBuffer.append("\r\nfeedid:");
        stringBuffer.append(this.f54588h);
        stringBuffer.append("\r\nTabType:");
        stringBuffer.append(this.f54589i);
        return stringBuffer.toString();
    }
}
