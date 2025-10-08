package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class FinderRealLikeUserModifyStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f54831d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f54832e = "";

    /* renamed from: f, reason: collision with root package name */
    public final String f54833f = "";

    /* renamed from: g, reason: collision with root package name */
    public final String f54834g = "";

    /* renamed from: h, reason: collision with root package name */
    public final String f54835h = "";

    /* renamed from: i, reason: collision with root package name */
    public final String f54836i = "";

    @Override // ql3.a
    public int g() {
        return 19957;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54831d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54832e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54833f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54834g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54835h);
        stringBuffer.append(",");
        stringBuffer.append(this.f54836i);
        stringBuffer.append(",0,0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionId:");
        stringBuffer.append(this.f54831d);
        stringBuffer.append("\r\nContextId:");
        stringBuffer.append(this.f54832e);
        stringBuffer.append("\r\nClickTabContextId:");
        stringBuffer.append(this.f54833f);
        stringBuffer.append("\r\nAddUsername:");
        stringBuffer.append(this.f54834g);
        stringBuffer.append("\r\nDeleteUsername:");
        stringBuffer.append(this.f54835h);
        stringBuffer.append("\r\nFeedId:");
        stringBuffer.append(this.f54836i);
        stringBuffer.append("\r\nCommentScene:0\r\nrefuseLastCount:0");
        return stringBuffer.toString();
    }
}
