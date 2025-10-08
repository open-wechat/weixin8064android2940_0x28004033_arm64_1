package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class FinderFavLikeEduTipsShowStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f53922d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f53923e = "";

    /* renamed from: f, reason: collision with root package name */
    public final String f53924f = "";

    @Override // ql3.a
    public int g() {
        return 21726;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53922d);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f53923e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53924f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("feedID:");
        stringBuffer.append(this.f53922d);
        stringBuffer.append("\r\nCommentScene:0\r\nClickTabContextId:");
        stringBuffer.append(this.f53923e);
        stringBuffer.append("\r\nContextId:");
        stringBuffer.append(this.f53924f);
        return stringBuffer.toString();
    }
}
