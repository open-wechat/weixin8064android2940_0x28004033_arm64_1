package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class FinderPageEnterStatStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public long f54622f;

    /* renamed from: h, reason: collision with root package name */
    public long f54624h;

    /* renamed from: d, reason: collision with root package name */
    public String f54620d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f54621e = "";

    /* renamed from: g, reason: collision with root package name */
    public String f54623g = "";

    @Override // ql3.a
    public int g() {
        return 29492;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54620d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54621e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54622f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54623g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54624h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ToPage:");
        stringBuffer.append(this.f54620d);
        stringBuffer.append("\r\nFromUI:");
        stringBuffer.append(this.f54621e);
        stringBuffer.append("\r\nfromCommentScene:");
        stringBuffer.append(this.f54622f);
        stringBuffer.append("\r\nContextId:");
        stringBuffer.append(this.f54623g);
        stringBuffer.append("\r\nInnerVersion:");
        stringBuffer.append(this.f54624h);
        return stringBuffer.toString();
    }
}
