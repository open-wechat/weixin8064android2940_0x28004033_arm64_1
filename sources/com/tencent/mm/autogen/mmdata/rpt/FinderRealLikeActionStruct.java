package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class FinderRealLikeActionStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f54817d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f54818e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f54819f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f54820g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f54821h = "";

    @Override // ql3.a
    public int g() {
        return 19956;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(0L);
        stringBuffer.append(",");
        stringBuffer.append(this.f54817d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54818e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54819f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54820g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54821h);
        stringBuffer.append(",");
        stringBuffer.append(0L);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Action:");
        stringBuffer.append(0L);
        stringBuffer.append("\r\nUsername:");
        stringBuffer.append(this.f54817d);
        stringBuffer.append("\r\nFeedid:");
        stringBuffer.append(this.f54818e);
        stringBuffer.append("\r\nSessionId:");
        stringBuffer.append(this.f54819f);
        stringBuffer.append("\r\nContextId:");
        stringBuffer.append(this.f54820g);
        stringBuffer.append("\r\nClickTabContextId:");
        stringBuffer.append(this.f54821h);
        stringBuffer.append("\r\nCommentScene:");
        stringBuffer.append(0L);
        return stringBuffer.toString();
    }
}
